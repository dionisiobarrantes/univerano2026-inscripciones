package controlador;

import dao.TbCcaaJpaController;
import dao.TbModalidadEstanciaJpaController;
import dao.TbOcupacionJpaController;
import dao.TbOrganizacionJpaController;
import dao.TbOrientacionAlimentariaJpaController;
import dao.TbTarifaJpaController;
import entidades.TbCcaa;
import entidades.TbModalidadEstancia;
import entidades.TbOcupacion;
import entidades.TbOrganizacion;
import entidades.TbOrientacionAlimentaria;
import entidades.Inscripciones;
import entidades.TbTarifa;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import jakarta.ws.rs.core.Context;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import java.util.stream.Collectors;
import java.util.Locale;
import java.util.Date;

@Path("/datos")
public class DatosResource {

    @Context
    private HttpServletRequest request;

    @Inject
    private NewJSFManagedBean managedBean;

    @Inject
    private SendMailTLS correoConfirmacion;

    @Inject
    private TbCcaaJpaController ccaaDAO;

    @Inject
    private TbModalidadEstanciaJpaController modalidadDAO;

    @Inject
    private TbOcupacionJpaController ocupacionDAO;

    @Inject
    private TbOrganizacionJpaController organizacionDAO;

    @Inject
    private TbOrientacionAlimentariaJpaController orientacionDAO;

    @Inject
    private TbTarifaJpaController tarifaDAO;

    private String checkLocale(String locale) {
        return (locale == null || locale.isEmpty()) ? "es" : locale;
    }

    @GET
    @Path("/ccaa")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getCCAA(@QueryParam("locale") String locale) {
        locale = checkLocale(locale);
        try {
            List<TbCcaa> lista = ccaaDAO.findTbCcaaEntitiesByLocale(locale);
            return Response.ok(lista).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Error al obtener las CCAA: " + e.getMessage())
                    .build();
        }
    }

    @GET
    @Path("/modalidades")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getModalidades(@QueryParam("locale") String locale) {
        locale = checkLocale(locale);
        try {
            List<TbModalidadEstancia> lista = modalidadDAO.findAllVisibles(locale);
            return Response.ok(lista).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Error al obtener las modalidades: " + e.getMessage())
                    .build();
        }
    }

    @GET
    @Path("/ocupaciones")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getOcupaciones(@QueryParam("locale") String locale) {
        locale = checkLocale(locale);
        try {
            List<TbOcupacion> lista = ocupacionDAO.findTbOcupacionEntities(locale);
            return Response.ok(lista).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Error al obtener las ocupaciones: " + e.getMessage())
                    .build();
        }
    }

    @GET
    @Path("/organizaciones")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getOrganizaciones(@QueryParam("locale") String locale) {
        locale = checkLocale(locale);
        try {
            List<TbOrganizacion> lista = organizacionDAO.findTbOrganizacionEntitiesByLocale(locale);
            return Response.ok(lista).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Error al obtener las organizaciones: " + e.getMessage())
                    .build();
        }
    }

    @GET
    @Path("/orientaciones")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getOrientaciones(@QueryParam("locale") String locale) {
        locale = checkLocale(locale);
        try {
            List<TbOrientacionAlimentaria> lista = orientacionDAO.findTbOrientacionAlimentariaEntitiesByLocale(locale);
            return Response.ok(lista).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Error al obtener las orientaciones: " + e.getMessage())
                    .build();
        }
    }

    @GET
    @Path("/tarifas")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getTarifas(@QueryParam("locale") String locale) {
        locale = checkLocale(locale);
        try {
            List<TbTarifa> lista = tarifaDAO.findTbTarifaEntitiesByLocale(locale);
            return Response.ok(lista).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Error al obtener las tarifas: " + e.getMessage())
                    .build();
        }
    }

    @POST
    @Path("/calculaImporte{slash: /?}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response calculaImporte(Map<String, Object> requestData) {
        System.out.println("[DEBUG_LOG] Entrando en calculaImporte");
        try {
            if (requestData == null) {
                System.err.println("[DEBUG_LOG] requestData es null en calculaImporte");
            } else {
                System.out.println("[DEBUG_LOG] requestData en calculaImporte: " + requestData);
            }
            Inscripciones inscripcion = mapToInscripcion(requestData);
            List<String> listaDias = extractListaDias(requestData);

            Short importe = managedBean.calculaImporte(inscripcion, listaDias);
            return Response.ok(importe).build();
        } catch (Exception e) {
            e.printStackTrace();
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Error al calcular el importe: " + e.getMessage())
                    .build();
        }
    }

    @POST
    @Path("/guardarInscripcion{slash: /?}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response doGuardarInscripcion(Map<String, Object> requestData) {
        System.out.println("=== INICIO doGuardarInscripcion ===");
        System.out.println("[DEBUG_LOG] Request Method: POST");
        System.out.println("[DEBUG_LOG] Content-Type esperado: application/json");
        
        try {
            if (requestData == null || requestData.isEmpty()) {
                System.err.println("[DEBUG_LOG] requestData es null o está vacío");
                return Response.status(Response.Status.BAD_REQUEST)
                        .entity(Map.of("error", "El cuerpo de la solicitud no puede estar vacío"))
                        .build();
            }
        
            System.out.println("[DEBUG_LOG] requestData recibido: " + requestData);
            System.out.println("[DEBUG_LOG] Número de campos: " + requestData.size());
            
            // Verificar campos críticos
            System.out.println("[DEBUG_LOG] nombreApellidos: " + requestData.get("nombreApellidos"));
            System.out.println("[DEBUG_LOG] correoElectronico: " + requestData.get("correoElectronico"));
        
            Inscripciones inscripcion = mapToInscripcion(requestData);
            System.out.println("[DEBUG_LOG] Inscripción mapeada correctamente");
    
            // Validación de CAPTCHA si se proporcionan datos
            if (inscripcion.getCaptchaInput() != null) {
                HttpSession session = request.getSession();
                String captchaId = inscripcion.getCaptchaId();
                String captchaInput = inscripcion.getCaptchaInput();
                
                System.out.println("[DEBUG_LOG] Validando CAPTCHA - Sesión ID: " + session.getId());
                System.out.println("[DEBUG_LOG] Validando CAPTCHA - Entrada: captchaId=" + captchaId + ", captchaInput=" + captchaInput);
                
                MyCaptcha.ValidationResult result;
                String storedCaptcha;
                
                if (captchaId != null && !captchaId.isEmpty()) {
                    storedCaptcha = (String) session.getAttribute("captcha_" + captchaId);
                    
                    // Fallback al almacenamiento estático si no está en sesión
                    if (storedCaptcha == null) {
                        storedCaptcha = MyCaptcha.getDynamicCaptcha(captchaId);
                    }
                    
                    System.out.println("[DEBUG_LOG] CAPTCHA recuperado para validación (ID " + captchaId + "): " + (storedCaptcha != null ? "ENCONTRADO" : "NO ENCONTRADO"));
                    
                    if (storedCaptcha == null) {
                        result = MyCaptcha.ValidationResult.NO_CAPTCHA;
                    } else if (captchaInput.trim().equalsIgnoreCase(storedCaptcha.trim())) {
                        session.removeAttribute("captcha_" + captchaId);
                        MyCaptcha.removeDynamicCaptcha(captchaId);
                        result = MyCaptcha.ValidationResult.SUCCESS;
                    } else {
                        result = MyCaptcha.ValidationResult.INVALID;
                    }
                } else {
                    storedCaptcha = (String) session.getAttribute(MyCaptcha.CAPTCHA_KEY);
                    System.out.println("[DEBUG_LOG] CAPTCHA almacenado en sesión (ID fijo '" + MyCaptcha.CAPTCHA_KEY + "'): " + storedCaptcha);
                    result = MyCaptcha.validate(session, captchaInput);
                }

                System.out.println("[DEBUG_LOG] Resultado de validación CAPTCHA: " + result + " (" + result.getMessage() + ")");

                if (result != MyCaptcha.ValidationResult.SUCCESS) {
                    System.err.println("[DEBUG_LOG] Fallo de validación de captcha: " + result.getMessage());
                    return Response.status(Response.Status.BAD_REQUEST)
                            .entity(Map.of("error", result.getMessage(), "code", result.name()))
                            .build();
                }
            }

            // Validaciones básicas de campos obligatorios antes de intentar guardar
            if (inscripcion.getNombreApellidos() == null || inscripcion.getNombreApellidos().trim().isEmpty()) {
                throw new IllegalArgumentException("El nombre y apellidos son obligatorios.");
            }
            if (inscripcion.getCorreoElectronico() == null || inscripcion.getCorreoElectronico().trim().isEmpty()) {
                throw new IllegalArgumentException("El correo electrónico es obligatorio.");
            }

            // Determinar locale
            String localeStr = (String) requestData.get("locale");
            Locale locale = (localeStr != null) ? new Locale(localeStr) : new Locale("es");

            // Verificar inscripciones duplicadas (DNI/NIE puede ser nulo en algunos casos, pero si viene se comprueba)
            if (inscripcion.getDniNie() != null && !inscripcion.getDniNie().trim().isEmpty()) {
                System.out.println("[DEBUG_LOG] Comprobando duplicados para DNI: " + inscripcion.getDniNie());
                Boolean noHayDuplicados = managedBean.getInscripcionDAO().doInscripcionesDuplicadosCount(
                    inscripcion.getDniNie(), 
                    inscripcion.getDuracionEstancia(), 
                    inscripcion.getModalidadEstancia()
                );
                
                if (!noHayDuplicados) {
                    System.err.println("[DEBUG_LOG] Intento de inscripción duplicada detectado: " + inscripcion.getDniNie());
                    return Response.status(Response.Status.BAD_REQUEST)
                            .entity(Map.of("error", "Ya existe una inscripción con el mismo DNI, modalidad de estancia y duración", "code", "DUPLICATE_INSCRIPTION"))
                            .build();
                }
            }

            // Si el importe no viene dado, calcularlo
            if (inscripcion.getImporteTotal() == null || inscripcion.getImporteTotal() == 0) {
                List<String> listaDias = extractListaDias(requestData);
                Short importe = managedBean.calculaImporte(inscripcion, listaDias);
                inscripcion.setImporteTotal(importe);
            }

            managedBean.doGuardarInscripcion(inscripcion, locale);
            
            // Refrescar la entidad o asegurar que el ID está disponible (managedBean.doGuardarInscripcion llama a create)
            // Si el ID sigue siendo nulo, intentamos recuperarlo si es crítico, pero create() debería haberlo poblado.
            
            // Envío de correo de confirmación (según petición de issue)
            try {
                System.out.println("[DEBUG_LOG] DatosResource: Iniciando proceso de envío de correo para ID: " + inscripcion.getIdInscripcion());
                System.out.println("[DEBUG_LOG] DatosResource: Destinatario: " + inscripcion.getCorreoElectronico());
                
                if (inscripcion.getIdInscripcion() == null) {
                    System.err.println("[DEBUG_LOG] DatosResource: ADVERTENCIA - ID de inscripción es NULO.");
                }
                
                String idStr = (inscripcion.getIdInscripcion() != null) ? inscripcion.getIdInscripcion().toString() : "N/A";
                String importeStr = (inscripcion.getImporteTotal() != null) ? inscripcion.getImporteTotal().toString() : "0";
                
                correoConfirmacion.enviaCorreo(idStr, inscripcion.getCorreoElectronico(), importeStr, locale);
                
                System.out.println("[DEBUG_LOG] DatosResource: Llamada a enviaCorreo finalizada.");
            } catch (Exception e) {
                System.err.println("[DEBUG_LOG] DatosResource: ERROR CRÍTICO al enviar correo: " + e.getMessage());
                e.printStackTrace();
            }
            
            return Response.ok(Map.of("status", "success", "idInscripcion", inscripcion.getIdInscripcion())).build();
        } catch (IllegalArgumentException e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(e.getMessage())
                    .build();
        } catch (ConstraintViolationException e) {
            String violations = e.getConstraintViolations().stream()
                    .map(v -> v.getPropertyPath() + ": " + v.getMessage())
                    .collect(Collectors.joining(", "));
            System.err.println("Violaciones de validación: " + violations);
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("Error de validación: " + violations)
                    .build();
        } catch (Exception e) {
            e.printStackTrace();
            Throwable cause = e.getCause();
            while (cause != null) {
                if (cause instanceof ConstraintViolationException) {
                    ConstraintViolationException cve = (ConstraintViolationException) cause;
                    String violations = cve.getConstraintViolations().stream()
                            .map(v -> v.getPropertyPath() + ": " + v.getMessage())
                            .collect(Collectors.joining(", "));
                    System.err.println("Violaciones de validación (causa): " + violations);
                    return Response.status(Response.Status.BAD_REQUEST)
                            .entity("Error de validación: " + violations)
                            .build();
                }
                cause = cause.getCause();
            }
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Error al guardar la inscripción: " + e.getMessage())
                    .build();
        }
    }

    private Inscripciones mapToInscripcion(Map<String, Object> data) {

            for (Map.Entry<String, Object> e : data.entrySet()) {
                System.out.println(e.getKey() + " -> "
                        + (e.getValue() == null ? "null" : e.getValue().getClass().getSimpleName())
                        + " = " + e.getValue());
            }
        Inscripciones ins = new Inscripciones();
        if (data.get("nombreApellidos") != null) ins.setNombreApellidos((String) data.get("nombreApellidos"));
        if (data.get("correoElectronico") != null) ins.setCorreoElectronico((String) data.get("correoElectronico"));
        if (data.get("dniNie") != null) ins.setDniNie((String) data.get("dniNie"));
        if (data.get("telefono") != null) ins.setTelefono((String) data.get("telefono"));
        if (data.get("ciudadResidencia") != null) ins.setCiudadResidencia((String) data.get("ciudadResidencia"));
        if (data.get("modalidadEstancia") != null) ins.setModalidadEstancia(((Number) data.get("modalidadEstancia")).intValue());
        if (data.get("tarifa") != null) ins.setTarifa(((Number) data.get("tarifa")).intValue());
        if (data.get("ocupacion") != null) ins.setOcupacion(((Number) data.get("ocupacion")).intValue());
        if (data.get("organizacion") != null) ins.setOrganizacion(((Number) data.get("organizacion")).intValue());
        if (data.get("orientacionAlimentaria") != null) ins.setOrientacionAlimentaria(((Number) data.get("orientacionAlimentaria")).intValue());
        if (data.get("ccaa") != null) ins.setCcaa(((Number) data.get("ccaa")).intValue());
        if (data.get("edad") != null) ins.setEdad(((Number) data.get("edad")).intValue());
        if (data.get("importeTotal") != null) ins.setImporteTotal(((Number) data.get("importeTotal")).shortValue());
        
        if (data.get("duracionEstancia") != null) ins.setDuracionEstancia((String) data.get("duracionEstancia"));
        
        // Añadir otros campos según sea necesario
        if (data.get("afiliacionSindical") != null) ins.setAfiliacionSindical((Boolean) data.get("afiliacionSindical"));

        if (data.get("sindicato") != null) ins.setSindicato(data.get("sindicato").toString());
        if (data.get("observaciones") != null) ins.setObservaciones((String) data.get("observaciones"));
        
        // Mapeo de campos adicionales según issue
        if (data.get("otraOcupacion") != null) ins.setOtraOcupacion((String) data.get("otraOcupacion"));
        if (data.get("otraOrganizacion") != null) ins.setOtraOrganizacion((String) data.get("otraOrganizacion"));
        if (data.get("guarderia") != null) ins.setGuarderia((Boolean) data.get("guarderia"));
        if (data.get("dniTutor") != null) ins.setDniTutor((String) data.get("dniTutor"));
        if (data.get("colabora") != null) ins.setColabora((Boolean) data.get("colabora"));
        if (data.get("colaboraLudoteca") != null) ins.setColaboraLudoteca(((Number) data.get("colaboraLudoteca")).shortValue());
        if (data.get("alergias") != null) ins.setAlergias((String) data.get("alergias"));
        if (data.get("alergiasBoolean") != null) ins.setAlergiasBoolean((Boolean) data.get("alergiasBoolean"));
        if (data.get("lanzadera") != null) ins.setLanzadera((Boolean) data.get("lanzadera"));
        
        // Mapeo de campos de captcha para validación
        if (data.get("captchaId") != null) ins.setCaptchaId(String.valueOf(data.get("captchaId")));
        String captchaInput = null;
        if (data.get("captchaInput") != null) captchaInput = String.valueOf(data.get("captchaInput"));
        else if (data.get("captcha") != null) captchaInput = String.valueOf(data.get("captcha"));
        else if (data.get("answer") != null) captchaInput = String.valueOf(data.get("answer"));
        
        if (captchaInput != null) ins.setCaptchaInput(captchaInput);
        
        ins.setFechaInscripcion(new Date());

        return ins;
    }

    private List<String> extractListaDias(Map<String, Object> data) {
        List<String> listaDias = new ArrayList<>();
        if (data.containsKey("listaDias") && data.get("listaDias") != null) {
            Object obj = data.get("listaDias");
            if (obj instanceof List) {
                for (Object item : (List<?>) obj) {
                    listaDias.add(String.valueOf(item));
                }
            }
        }
        return listaDias;
    }
}
