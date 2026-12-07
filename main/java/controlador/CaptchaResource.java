package controlador;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import javax.imageio.ImageIO;

/**
 * Recurso REST para gestionar operaciones de CAPTCHA.
 * Expone métodos para ser utilizados por el proyecto univerano-chatbot.
 */
@Path("/captcha")
public class CaptchaResource {

    @Context
    private HttpServletRequest request;

    private static final SecureRandom SECURE_RANDOM = new SecureRandom();
    private static final String CAPTCHA_CHARS = "ABCDEFGHJKLMNPQRSTUVWXYZ23456789";
    private static final int CAPTCHA_LENGTH = 6;
    private static final int width = 120;
    private static final int height = 30;

    /**
     * Valida el texto del CAPTCHA introducido por el usuario.
     * 
     * @param requestData Mapa que contiene la clave "value" con el texto del captcha.
     * @return Respuesta JSON indicando el resultado de la validación.
     */
    @POST
    @Path("/validate")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response validateCaptcha(Map<String, String> requestData) {
        String userInput = requestData.get("value");
        
        if (userInput == null) {
            Map<String, Object> error = new HashMap<>();
            error.put("success", false);
            error.put("message", "Falta el valor del captcha");
            return Response.status(Response.Status.BAD_REQUEST).entity(error).build();
        }

        MyCaptcha.ValidationResult result = MyCaptcha.validate(request.getSession(), userInput);
        
        Map<String, Object> response = new HashMap<>();
        response.put("success", result == MyCaptcha.ValidationResult.SUCCESS);
        response.put("message", result.getMessage());
        response.put("code", result.name());

        return Response.ok(response).build();
    }

    @GET
    @Path("/image")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getCaptchaImage(@Context HttpServletRequest request) {
        try {
            HttpSession session = request.getSession();
            String captchaText = generateCaptchaText();
            BufferedImage captchaImage = generateCaptchaImage(captchaText);

            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            ImageIO.write(captchaImage, "png", baos);
            String base64Image = Base64.getEncoder().encodeToString(baos.toByteArray());

            String captchaId = UUID.randomUUID().toString();
            session.setAttribute("captcha_" + captchaId, captchaText);
            
            // También guardar en almacenamiento estático para redundancia (CORS/Sessions issues)
            MyCaptcha.saveDynamicCaptcha(captchaId, captchaText);
            
            System.out.println("[DEBUG_LOG] CAPTCHA generado - Sesión ID: " + session.getId());
            System.out.println("[DEBUG_LOG] CAPTCHA generado - ID dinámico 'captcha_" + captchaId + "': " + captchaText);

            Map<String, String> response = new HashMap<>();
            response.put("id", captchaId);
            response.put("image", "data:image/png;base64," + base64Image);

            return Response.ok(response).build();
        } catch (Exception e) {
            return Response.serverError().build();
        }
    }

    private String generateCaptchaText() {
        StringBuilder captcha = new StringBuilder(CAPTCHA_LENGTH);
        for (int i = 0; i < CAPTCHA_LENGTH; i++) {
            int index = SECURE_RANDOM.nextInt(CAPTCHA_CHARS.length());
            captcha.append(CAPTCHA_CHARS.charAt(index));
        }
        return captcha.toString();
    }

    private BufferedImage generateCaptchaImage(String text) {
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        Graphics2D g2d = image.createGraphics();

        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        GradientPaint gp = new GradientPaint(
                0, 0, new Color(240, 240, 240),
                width, height, new Color(200, 200, 200)
        );
        g2d.setPaint(gp);
        g2d.fillRect(0, 0, width, height);

        addNoise(g2d);

        int charWidth = width / (CAPTCHA_LENGTH + 1);
        for (int i = 0; i < text.length(); i++) {
            drawDistortedChar(g2d, text.charAt(i), charWidth * (i + 1));
        }

        g2d.dispose();
        return image;
    }

    private void addNoise(Graphics2D g2d) {
        g2d.setColor(new Color(180, 180, 180));
        for (int i = 0; i < 3; i++) {
            int x1 = SECURE_RANDOM.nextInt(width);
            int y1 = SECURE_RANDOM.nextInt(height);
            int x2 = SECURE_RANDOM.nextInt(width);
            int y2 = SECURE_RANDOM.nextInt(height);
            g2d.drawLine(x1, y1, x2, y2);
        }
        for (int i = 0; i < 40; i++) {
            int x = SECURE_RANDOM.nextInt(width);
            int y = SECURE_RANDOM.nextInt(height);
            g2d.fillOval(x, y, 2, 2);
        }
    }

    private void drawDistortedChar(Graphics2D g2d, char c, int x) {
        Graphics2D g = (Graphics2D) g2d.create();
        String[] fonts = {"Arial", "Verdana", "Tahoma"};
        String fontName = fonts[SECURE_RANDOM.nextInt(fonts.length)];
        int fontSize = 18 + SECURE_RANDOM.nextInt(6);
        Font font = new Font(fontName, Font.BOLD, fontSize);
        g.setFont(font);

        int colorValue = 30 + SECURE_RANDOM.nextInt(80);
        g.setColor(new Color(colorValue, colorValue, colorValue));

        int y = height / 2 + 5 + SECURE_RANDOM.nextInt(5);

        double angle = (SECURE_RANDOM.nextDouble() - 0.5) * Math.PI / 4;
        AffineTransform transform = new AffineTransform();
        transform.rotate(angle, x, y);
        g.setTransform(transform);

        g.drawString(String.valueOf(c), x, y);
        g.dispose();
    }

    /**
     * Proporciona información sobre el estado del captcha en la sesión actual.
     * Útil para depuración y para que el chatbot sepa si debe solicitar un nuevo captcha.
     */
    @GET
    @Path("/status")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getStatus() {
        HttpSession session = request.getSession(false);
        Map<String, Object> status = new HashMap<>();
        
        if (session == null || session.getAttribute(MyCaptcha.CAPTCHA_KEY) == null) {
            status.put("active", false);
        } else {
            status.put("active", true);
            Long timestamp = (Long) session.getAttribute(MyCaptcha.CAPTCHA_TIMESTAMP);
            if (timestamp != null) {
                long elapsed = System.currentTimeMillis() - timestamp;
                status.put("elapsedSeconds", elapsed / 1000);
            }
            status.put("attempts", session.getAttribute(MyCaptcha.CAPTCHA_ATTEMPTS));
        }
        
        return Response.ok(status).build();
    }
}
