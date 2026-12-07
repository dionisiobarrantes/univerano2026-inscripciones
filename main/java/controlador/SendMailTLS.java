/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package controlador;


import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.net.ConnectException;
import java.util.Locale;
import java.util.Properties;
import jakarta.activation.DataHandler;
import jakarta.activation.DataSource;
import jakarta.activation.FileDataSource;
import jakarta.annotation.Resource;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;
import jakarta.mail.Authenticator;
import jakarta.mail.Message;
import jakarta.mail.MessagingException;
import jakarta.mail.Multipart;
import jakarta.mail.PasswordAuthentication;
import jakarta.mail.Session;
import jakarta.mail.Transport;
import jakarta.mail.internet.AddressException;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeBodyPart;
import jakarta.mail.internet.MimeMessage;
import jakarta.mail.internet.MimeMultipart;
import jakarta.faces.context.FacesContext;
import jakarta.servlet.ServletContext;
import jakarta.servlet.http.HttpServletRequest;
import java.util.ResourceBundle;

@Named
@RequestScoped
/**
 *
 * @author dionisio.barrantes
 */
public class SendMailTLS {

    @Resource(lookup = "java:app/mail/universidadSession")
    private Session session;

    @jakarta.inject.Inject
    private ServletContext servletContext;

//String username = "universidadverano.anticapitalistas.org";
//String password = "Democrito";

    String filename;
    String path = "/home/ec2-user/glassfish4/glassfish/domains/domain1/applications/WebUniVerano/ficheros/";
    final String path2 = "C:\\Users\\dioni\\Documents\\NetBeansProjects13\\exportnetbeans\\";
    Properties props = new Properties();
    Properties fich_props = new Properties();
    Properties fich_propiedades = new Properties();
    InputStream input = null;


    public SendMailTLS() throws IOException, AddressException, MessagingException, ConnectException {


        InputStream in;

        path = "/home/ec2-user/payara5/glassfish/domains/domain1/applications/2024-formulario/ficheros/";
        //    path = "C:\\Users\\dioni\\Documents\\payara-5.2022.2\\payara5\\glassfish\\domains\\domain1\\applications\\univerano2022-1.0-SNAPSHOT\\ficheros\\";


        ;

    }

    public void enviaCorreo(String texto, String correo_electronico, String importe, Locale lang) throws IOException, AddressException, MessagingException {
        System.out.println("[DEBUG_LOG] SendMailTLS: Entrando en enviaCorreo");
        ResourceBundle bundle;
        FacesContext facesContext = FacesContext.getCurrentInstance();
        System.out.println("[DEBUG_LOG] SendMailTLS: FacesContext es " + (facesContext == null ? "NULL" : "NOT NULL"));
        
        try {
            if (facesContext != null && facesContext.getViewRoot() != null) {
                bundle = ResourceBundle.getBundle("resources.mensajes", facesContext.getViewRoot().getLocale());
            } else {
                // Forzar locale español si lang es null o problemático, 
                // asegurando que ResourceBundle.getBundle no falle.
                Locale targetLocale = (lang != null) ? lang : new Locale("es");
                bundle = ResourceBundle.getBundle("resources.mensajes", targetLocale);
            }
            System.out.println("[DEBUG_LOG] SendMailTLS: ResourceBundle cargado para locale: " + bundle.getLocale());
        } catch (Exception e) {
            System.err.println("[DEBUG_LOG] SendMailTLS: Error cargando ResourceBundle: " + e.getMessage());
            throw e;
        }

        String valuekeyMensconfirmacion1 = bundle.getString("mens_confirmacion1");
        String valuekeyMensconfirmacion2 = bundle.getString("mens_confirmacion2");
        String valuekeyMensconfirmacion3 = bundle.getString("mens_confirmacion3");
        String valuekeyMensconfirmacion4 = bundle.getString("mens_confirmacion4");
        String valuekeyMensconfirmacion5 = bundle.getString("mens_confirmacion5");
        String valuekeyIBAN = bundle.getString("IBAN");
        String valuekeyConvocatoria = bundle.getString("convocatoria");

        System.out.println("[DEBUG_LOG] SendMailTLS: Propiedades de correo configuradas");
        props.put("mail.smtp.host", "panel.anticapitalistas.org");
        props.put("mail.smtp.ssl.protocols", "TLSv1.2");
        props.setProperty("mail.smtp.port", "465");
        props.setProperty("mail.smtp.auth", "true");
        props.put("mail.smtp.socketFactory.port", "465");
        props.put("mail.smtp.socketFactory.class", "javax.net.ssl.SSLSocketFactory");
        props.setProperty("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.ssl.trust", "*");
        props.setProperty("mail.smtp.ssl.enable", "true");
        props.put("mail.smtp.starttls.enable", "true");

        String lenguaje = (lang != null) ? lang.toString() : "es";
        System.out.println("[DEBUG_LOG] SendMailTLS: Lenguaje (string representation) = " + lenguaje);
        System.out.println("[DEBUG_LOG] SendMailTLS: Comprobando inyección de session...");
        
        if (session == null) {
            System.err.println("[DEBUG_LOG] SendMailTLS: ERROR - La variable 'session' es NULL. La inyección @Resource falló.");
            throw new MessagingException("JavaMail Session no inyectada");
        }
        System.out.println("[DEBUG_LOG] SendMailTLS: Session disponible");

        try {
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress("universidadverano@anticapitalistas.org"));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(correo_electronico));
            message.addRecipient(Message.RecipientType.CC, new InternetAddress("universidadverano@anticapitalistas.org"));
            message.setSubject("Confirmacion " + valuekeyConvocatoria);

            MimeBodyPart messageBodyPart = new MimeBodyPart();
            String bodyText = valuekeyMensconfirmacion1 + texto + valuekeyMensconfirmacion5 + importe + " €." + valuekeyMensconfirmacion3 + valuekeyIBAN + valuekeyMensconfirmacion4;
            messageBodyPart.setText(bodyText);
            System.out.println("[DEBUG_LOG] SendMailTLS: Cuerpo del mensaje preparado");

            Multipart multipart = new MimeMultipart();
            multipart.addBodyPart(messageBodyPart);

            messageBodyPart = new MimeBodyPart();
            String path3 = null;
            if (facesContext != null) {
                ServletContext servletContexto = (ServletContext) facesContext.getExternalContext().getContext();
                path3 = servletContexto.getRealPath("") + "/ficheros/";
                System.out.println("[DEBUG_LOG] SendMailTLS: Path desde FacesContext/ServletContext: " + path3);
            } 
            
            if (path3 == null && servletContext != null) {
                path3 = servletContext.getRealPath("") + "/ficheros/";
                System.out.println("[DEBUG_LOG] SendMailTLS: Path desde inyección ServletContext: " + path3);
            }

            if (path3 == null || path3.contains("null")) {
                path3 = path; 
                System.out.println("[DEBUG_LOG] SendMailTLS: Path desde fallback (variable path): " + path3);
            }

            // Normalizar separadores para Linux/Windows
            path3 = path3.replace("\\", "/");
            if (!path3.endsWith("/")) {
                path3 += "/";
            }
            System.out.println("[DEBUG_LOG] SendMailTLS: Path final normalizado: " + path3);

            String filename;
            String nombreVisual;

            String langCode = (lang != null) ? lang.getLanguage() : "es";

            if (langCode.equals("eu")) {
                filename = path3 + "confirmacion_inscripcion_eu.pdf";
                nombreVisual = "confirmacion_inscripcion_eu.pdf";
            } else if (langCode.equals("ca")) {
                filename = path3 + "confirmacion_inscripcion_ca.pdf";
                nombreVisual = "confirmacion_inscripcion_ca.pdf";
            } else if (langCode.equals("gl")) {
                filename = path3 + "confirmacion_inscripcion_gl.pdf";
                nombreVisual = "confirmacion_inscripcion_gl.pdf";
            } else {
                filename = path3 + "confirmacion_inscripcion.pdf";
                nombreVisual = "confirmacion_inscripcion.pdf";
            }
            
            System.out.println("[DEBUG_LOG] SendMailTLS: Intentando adjuntar: " + filename);
            java.io.File file = new java.io.File(filename);
            if (!file.exists()) {
                System.err.println("[DEBUG_LOG] SendMailTLS: ERROR - El archivo no existe: " + filename);
            } else {
                System.out.println("[DEBUG_LOG] SendMailTLS: Archivo encontrado (" + file.length() + " bytes)");
            }

            DataSource source = new FileDataSource(filename);
            messageBodyPart.setDataHandler(new DataHandler(source));
            messageBodyPart.setFileName(nombreVisual);
            multipart.addBodyPart(messageBodyPart);

            message.setContent(multipart);
            System.out.println("[DEBUG_LOG] SendMailTLS: Iniciando Transport.send...");
            Transport.send(message);
            System.out.println("[DEBUG_LOG] SendMailTLS: Transport.send completado con éxito");

        } catch (Exception ex) {
            System.err.println("[DEBUG_LOG] SendMailTLS: EXCEPCIÓN durante el proceso de envío:");
            System.err.println("[DEBUG_LOG] Mensaje: " + ex.getMessage());
            ex.printStackTrace();
            if (ex instanceof MessagingException) throw (MessagingException)ex;
            if (ex instanceof IOException) throw (IOException)ex;
            throw new MessagingException("Error interno en SendMailTLS", ex);
        }
    }

    public void enviaComunicacion(String texto, String correo_electronico, String importe, String observaciones, Locale lang)
            throws AddressException, MessagingException {

        // No creamos una nueva sesión, usamos 'this.session' que ya está inyectada
        try {
            Message message = new MimeMessage(session);

            message.setFrom(new InternetAddress("universidadverano@anticapitalistas.org"));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(correo_electronico));
            message.setSubject("Mensaje XIV Universidad de Verano de Anticapitalistas");

            message.setText("Te confirmamos la recepción de tu transferencia por un importe de "
                    + importe + " euros. " + observaciones);

            Transport.send(message);
            System.out.println("Comunicación enviada correctamente");

        } catch (MessagingException ex) {
            System.out.println("Error en enviaComunicacion: " + ex.getMessage());
            throw ex;
        }
    }
}
