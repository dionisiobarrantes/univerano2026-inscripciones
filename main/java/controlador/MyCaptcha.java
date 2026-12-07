package controlador;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.OutputStream;
import java.security.SecureRandom;
import java.util.concurrent.TimeUnit;

/**
 * CAPTCHA mejorado con seguridad reforzada
 * - Usa SecureRandom en lugar de Random
 * - Implementa expiración temporal
 * - Limita intentos de validación
 * - Añade distorsiones visuales
 *
 * @author dionisio.barrantes (modernizado 2026)
 */
public class MyCaptcha extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private static final SecureRandom SECURE_RANDOM = new SecureRandom();
    private static final String CAPTCHA_CHARS = "ABCDEFGHJKLMNPQRSTUVWXYZ23456789"; // Sin caracteres ambiguos

    public static final String CAPTCHA_KEY = "captcha_key_name";
    public static final String CAPTCHA_TIMESTAMP = "captcha_timestamp";
    public static final String CAPTCHA_ATTEMPTS = "captcha_attempts";

    // Almacenamiento estático para captchas dinámicos (solución a problemas de sesión/CORS)
    private static final java.util.Map<String, CaptchaEntry> DYNAMIC_CAPTCHA_STORE = new java.util.concurrent.ConcurrentHashMap<>();

    private static class CaptchaEntry {
        String text;
        long timestamp;

        CaptchaEntry(String text) {
            this.text = text;
            this.timestamp = System.currentTimeMillis();
        }
    }

    public static void saveDynamicCaptcha(String id, String text) {
        if (id != null && text != null) {
            // Limpieza ocasional (cada 100 inserciones aproximadamente)
            if (SECURE_RANDOM.nextInt(100) == 0) {
                cleanOldCaptchas();
            }
            DYNAMIC_CAPTCHA_STORE.put(id, new CaptchaEntry(text));
        }
    }

    public static String getDynamicCaptcha(String id) {
        if (id == null) return null;
        CaptchaEntry entry = DYNAMIC_CAPTCHA_STORE.get(id);
        if (entry == null) return null;
        
        // Verificar expiración (10 minutos para dinámicos)
        if (System.currentTimeMillis() - entry.timestamp > TimeUnit.MINUTES.toMillis(10)) {
            DYNAMIC_CAPTCHA_STORE.remove(id);
            return null;
        }
        return entry.text;
    }

    public static void removeDynamicCaptcha(String id) {
        if (id != null) {
            DYNAMIC_CAPTCHA_STORE.remove(id);
        }
    }

    private static void cleanOldCaptchas() {
        long now = System.currentTimeMillis();
        long expiry = TimeUnit.MINUTES.toMillis(10);
        DYNAMIC_CAPTCHA_STORE.entrySet().removeIf(entry -> (now - entry.getValue().timestamp) > expiry);
    }

    private static final int CAPTCHA_LENGTH = 6;
    private static final long CAPTCHA_EXPIRY_MS = TimeUnit.MINUTES.toMillis(5); // Expira en 5 minutos
    private static final int MAX_ATTEMPTS = 5; // Máximo 5 intentos

    private int width = 120;
    private int height = 30;

    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        String heightParam = getServletConfig().getInitParameter("height");
        String widthParam = getServletConfig().getInitParameter("width");

        if (heightParam != null) height = Integer.parseInt(heightParam);
        if (widthParam != null) width = Integer.parseInt(widthParam);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse response)
            throws IOException, ServletException {

        // Headers de seguridad mejorados
        response.setHeader("Cache-Control", "no-store, no-cache, must-revalidate, max-age=0");
        response.setHeader("Pragma", "no-cache");
        response.setDateHeader("Expires", 0);
        response.setContentType("image/png");

        // Generar texto del CAPTCHA con SecureRandom
        String captchaText = generateCaptchaText();

        // Guardar en sesión con timestamp
        HttpSession session = req.getSession(true);
        session.setAttribute(CAPTCHA_KEY, captchaText);
        session.setAttribute(CAPTCHA_TIMESTAMP, System.currentTimeMillis());
        session.setAttribute(CAPTCHA_ATTEMPTS, 0);

        // Generar imagen con distorsiones
        BufferedImage image = createCaptchaImage(captchaText);

        // Enviar imagen como PNG (mejor calidad que JPEG)
        try (OutputStream outputStream = response.getOutputStream()) {
            ImageIO.write(image, "png", outputStream);
        }
    }

    /**
     * Genera texto aleatorio usando SecureRandom (criptográficamente seguro)
     */
    private String generateCaptchaText() {
        StringBuilder captcha = new StringBuilder(CAPTCHA_LENGTH);
        for (int i = 0; i < CAPTCHA_LENGTH; i++) {
            int index = SECURE_RANDOM.nextInt(CAPTCHA_CHARS.length());
            captcha.append(CAPTCHA_CHARS.charAt(index));
        }
        return captcha.toString();
    }

    /**
     * Crea imagen con distorsiones para dificultar OCR
     */
    private BufferedImage createCaptchaImage(String text) {
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        Graphics2D g2d = image.createGraphics();

        // Anti-aliasing para mejor calidad
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        // Fondo con gradiente
        GradientPaint gp = new GradientPaint(
                0, 0, new Color(240, 240, 240),
                width, height, new Color(200, 200, 200)
        );
        g2d.setPaint(gp);
        g2d.fillRect(0, 0, width, height);

        // Añadir ruido de fondo
        addNoise(g2d);

        // Dibujar cada carácter con rotación y posición variable
        int charWidth = width / (CAPTCHA_LENGTH + 1);
        for (int i = 0; i < text.length(); i++) {
            drawDistortedChar(g2d, text.charAt(i), charWidth * (i + 1));
        }

        g2d.dispose();
        return image;
    }

    /**
     * Añade ruido visual para dificultar OCR
     */
    private void addNoise(Graphics2D g2d) {
        g2d.setColor(new Color(180, 180, 180));

        // Líneas aleatorias
        for (int i = 0; i < 3; i++) {
            int x1 = SECURE_RANDOM.nextInt(width);
            int y1 = SECURE_RANDOM.nextInt(height);
            int x2 = SECURE_RANDOM.nextInt(width);
            int y2 = SECURE_RANDOM.nextInt(height);
            g2d.drawLine(x1, y1, x2, y2);
        }

        // Puntos aleatorios
        for (int i = 0; i < 40; i++) {
            int x = SECURE_RANDOM.nextInt(width);
            int y = SECURE_RANDOM.nextInt(height);
            g2d.fillOval(x, y, 2, 2);
        }
    }

    /**
     * Dibuja carácter individual con rotación y color aleatorio
     */
    private void drawDistortedChar(Graphics2D g2d, char c, int x) {
        Graphics2D g = (Graphics2D) g2d.create();

        // Fuente variable
        String[] fonts = {"Arial", "Verdana", "Tahoma"};
        String fontName = fonts[SECURE_RANDOM.nextInt(fonts.length)];
        int fontSize = 18 + SECURE_RANDOM.nextInt(6);
        Font font = new Font(fontName, Font.BOLD, fontSize);
        g.setFont(font);

        // Color aleatorio oscuro
        int colorValue = 30 + SECURE_RANDOM.nextInt(80);
        g.setColor(new Color(colorValue, colorValue, colorValue));

        // Posición Y aleatoria
        int y = height / 2 + 5 + SECURE_RANDOM.nextInt(5);

        // Rotación aleatoria (-25 a +25 grados)
        double angle = (SECURE_RANDOM.nextDouble() - 0.5) * Math.PI / 4;
        AffineTransform transform = new AffineTransform();
        transform.rotate(angle, x, y);
        g.setTransform(transform);

        // Dibujar carácter
        g.drawString(String.valueOf(c), x, y);
        g.dispose();
    }

    /**
     * Valida el CAPTCHA introducido por el usuario
     * @param session Sesión HTTP
     * @param userInput Texto introducido por el usuario
     * @return Resultado de la validación
     */
    public static ValidationResult validate(HttpSession session, String userInput) {
        if (userInput == null || userInput.trim().isEmpty()) {
            return ValidationResult.EMPTY_INPUT;
        }

        String storedCaptcha = (String) session.getAttribute(CAPTCHA_KEY);
        Long timestamp = (Long) session.getAttribute(CAPTCHA_TIMESTAMP);
        Integer attempts = (Integer) session.getAttribute(CAPTCHA_ATTEMPTS);

        if (storedCaptcha == null || timestamp == null) {
            return ValidationResult.NO_CAPTCHA;
        }

        // Verificar expiración
        long elapsed = System.currentTimeMillis() - timestamp;
        if (elapsed > CAPTCHA_EXPIRY_MS) {
            clearCaptcha(session);
            return ValidationResult.EXPIRED;
        }

        // Verificar intentos máximos
        attempts = (attempts == null) ? 0 : attempts;
        if (attempts >= MAX_ATTEMPTS) {
            clearCaptcha(session);
            return ValidationResult.TOO_MANY_ATTEMPTS;
        }

        // Incrementar intentos
        session.setAttribute(CAPTCHA_ATTEMPTS, attempts + 1);

        // Comparación case-insensitive
        if (userInput.trim().equalsIgnoreCase(storedCaptcha.trim())) {
            clearCaptcha(session);
            return ValidationResult.SUCCESS;
        }

        return ValidationResult.INVALID;
    }

    /**
     * Limpia los datos del CAPTCHA de la sesión
     */
    private static void clearCaptcha(HttpSession session) {
        session.removeAttribute(CAPTCHA_KEY);
        session.removeAttribute(CAPTCHA_TIMESTAMP);
        session.removeAttribute(CAPTCHA_ATTEMPTS);
    }

    /**
     * Enum para resultados de validación
     */
    public enum ValidationResult {
        SUCCESS("Validación correcta"),
        INVALID("CAPTCHA incorrecto"),
        EXPIRED("El CAPTCHA ha expirado. Recarga la página."),
        TOO_MANY_ATTEMPTS("Demasiados intentos fallidos. Recarga la página."),
        EMPTY_INPUT("Debes introducir el CAPTCHA"),
        NO_CAPTCHA("No hay CAPTCHA en la sesión");

        private final String message;

        ValidationResult(String message) {
            this.message = message;
        }

        public String getMessage() {
            return message;
        }
    }
}