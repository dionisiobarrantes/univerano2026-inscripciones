package controlador;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebFilter(urlPatterns = {"/api/*", "/captcha.jpg"})
public class CorsFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;

        System.out.println("[DEBUG_LOG] CorsFilter: Recibida petición " + httpRequest.getMethod() + " en " + httpRequest.getRequestURI());

        // Permite solicitudes desde el origen del chatbot (http://localhost:5173)
        httpResponse.setHeader("Access-Control-Allow-Origin", "http://localhost:5173");

        // Métodos HTTP permitidos
        httpResponse.setHeader("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");

        // Headers permitidos
        httpResponse.setHeader("Access-Control-Allow-Headers", "Content-Type, Authorization, X-Requested-With");

        // Permite credenciales
        httpResponse.setHeader("Access-Control-Allow-Credentials", "true");

        // Tiempo de cache para preflight
        httpResponse.setHeader("Access-Control-Max-Age", "3600");

        // Si es una petición OPTIONS (preflight), responde con 200 OK
        if ("OPTIONS".equalsIgnoreCase(httpRequest.getMethod())) {
            httpResponse.setStatus(HttpServletResponse.SC_OK);
            return;
        }

        chain.doFilter(request, response);
    }

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        // Inicialización si es necesaria
    }

    @Override
    public void destroy() {
        // Limpieza si es necesaria
    }
}