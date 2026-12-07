package controlador;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.HashMap;
import java.util.Map;

@Path("/chatbot")
public class ChatbotResource {

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response processMessage(Map<String, String> request) {
        String userMessage = request.get("message");
        String reply;

        if (userMessage == null || userMessage.isEmpty()) {
            reply = "No he recibido ningún mensaje.";
        } else {
            String msg = userMessage.toLowerCase();
            if (msg.contains("hola")) {
                reply = "¡Hola! ¿En qué puedo ayudarte con Univerano 2026?";
            } else if (msg.contains("inscripcion") || msg.contains("apuntar")) {
                reply = "Para realizar la inscripción, puedes ir a la sección de inscripciones en nuestra página principal.";
            } else if (msg.contains("precio") || msg.contains("coste")) {
                reply = "Los precios varían según la modalidad. ¿Te gustaría saber más sobre alguna en particular?";
            } else {
                reply = "Entiendo. He recibido tu mensaje: '" + userMessage + "'. ¿Hay algo específico que quieras saber sobre el evento?";
            }
        }

        Map<String, String> response = new HashMap<>();
        response.put("reply", reply);

        return Response.ok(response).build();
    }
}
