package controlador;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSF/JSFManagedBean.java to edit this template
 */

import dao.InscripcionesJpaController;
import dao.TbCcaaJpaController;
import dao.TbModalidadEstanciaJpaController;
import dao.TbOcupacionJpaController;
import dao.TbOrganizacionJpaController;
import dao.TbOrientacionAlimentariaJpaController;
import dao.TbPreciosJpaController;
import dao.TbTarifaJpaController;
import entidades.Inscripciones;
import entidades.TbCcaa;
import entidades.TbModalidadEstancia;
import entidades.TbOcupacion;
import entidades.TbOrganizacion;
import entidades.TbOrientacionAlimentaria;
import entidades.TbPrecios;
import entidades.TbTarifa;
import entidades.VistaPrecios;
import jakarta.ejb.EJB;
import jakarta.inject.Named;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;

import jakarta.mail.AuthenticationFailedException;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;

import java.io.IOException;
import java.io.Serializable;
import java.util.*;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;

import jakarta.mail.MessagingException;
//import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletRequest;


/**
 *
 * @author dioni
 */
@Named(value = "newJSFManagedBean")
@SessionScoped
public class NewJSFManagedBean implements Serializable
       {

    /**
     * Creates a new instance of NewJSFManagedBean
     */
  
@PersistenceContext(unitName = "my_persistence_unit")   

@EJB TbCcaaJpaController ccaaDAO;
@EJB
TbOrientacionAlimentariaJpaController orientacionAlimentariaDAO;
    @EJB InscripcionesJpaController inscripcionDAO;
    public InscripcionesJpaController getInscripcionDAO() {
        return inscripcionDAO;
    }
@EJB TbOcupacionJpaController ocupacionDAO;
@EJB TbOrganizacionJpaController organizacionDAO;      
@EJB TbModalidadEstanciaJpaController modalidadEstanciaDAO;     
@EJB TbTarifaJpaController tarifaDAO;    
@EJB TbPreciosJpaController preciosDAO;  
    
    @jakarta.inject.Inject
    SendMailTLS correoConfirmacion; // El servidor lo crea por ti

TbCcaa ccaa;
TbOrientacionAlimentaria orientacionAlimentaria;
TbOcupacion ocupacion;
TbOrganizacion organizacion;
TbTarifa tarifa;
TbModalidadEstancia modalidadEstancia;
TbPrecios precios;

List<TbCcaa> listaCCAA;    
List<TbOrientacionAlimentaria> listaOrientacionAlimentaria;
List<TbOcupacion> listaOcupaciones;
List<TbOrganizacion> listaOrganizacion;
 
Short tipo_cama;
String cadenaBusqueda;
Short idBusqueda;
List<String> listaDias;
Short importe_calculado = 0;
Integer antes_despues;
String correoElectronico2;
Boolean pillado = Boolean.FALSE;
String mensaje = ".";
String deshabilitador = "False";
Boolean valorBooleano = Boolean.FALSE;
String validate;
    
    Integer codCCAA;
    Inscripciones inscripcionActual;
     private final EntityManagerFactory emf = null;
     private EntityManager em;
     
    private List<TbPrecios> listaSalida ;
    List<TbModalidadEstancia> listaModalidadEstancia;
    List<TbPrecios> listaPrecios;
    List<TbTarifa> listaTarifa;

List<VistaPrecios>  listaVistaPrecios;


    private TbPrecios salida;
  

    public NewJSFManagedBean () {
         
        Boolean isResponseCorrect = Boolean.FALSE;
         inscripcionActual = new Inscripciones();
    String[] array = new String[]{"T"};
        listaDias = Arrays.asList(array);
        
         
    }
    
     public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }
    public List<TbCcaa> getListaCCAA() {
        return listaCCAA;
    }

    public void setListaCCAA(List<TbCcaa> listaCCAA) {
        this.listaCCAA = listaCCAA;
    }

    public List<TbOcupacion> getListaOcupaciones() {
        String locale = FacesContext.getCurrentInstance()
                .getViewRoot()
                .getLocale()
                .getLanguage();
        listaOcupaciones = ocupacionDAO.findTbOcupacionEntities(locale);
        return listaOcupaciones;
    }

    public void setListaOcupaciones(List<TbOcupacion> listaOcupaciones) {
        this.listaOcupaciones = listaOcupaciones;
    }

    public List<TbOrganizacion> getListaOrganizacion() {
        String locale = FacesContext.getCurrentInstance()
                .getViewRoot()
                .getLocale()
                .getLanguage();

         listaOrganizacion = organizacionDAO.findTbOrganizacionEntitiesByLocale(locale);
        return listaOrganizacion;
    }

    public void setListaOrganizacion(List<TbOrganizacion> listaOrganizacion) {
        this.listaOrganizacion = listaOrganizacion;
    }

   
    
    public Integer getCodCCAA() {
        return codCCAA;
    }

    public void setCodCCAA(Integer codCCAA) {
        this.codCCAA = codCCAA;
    }

    public List<TbCcaa> muestraCCAA() {

        String locale = FacesContext.getCurrentInstance()
                .getViewRoot()
                .getLocale()
                .getLanguage();

        listaCCAA = ccaaDAO.findTbCcaaEntitiesByLocale(locale);

        return listaCCAA;
    }

    public List<TbOrientacionAlimentaria> getListaOrientacionAlimentaria() {
        return listaOrientacionAlimentaria;
    }

    public void setListaOrientacionAlimentaria(List<TbOrientacionAlimentaria> listaOrientacionAlimentaria) {
        this.listaOrientacionAlimentaria = listaOrientacionAlimentaria;
    }
 
    public List<TbOrientacionAlimentaria> muestraOrientacionAlimentaria() {

        String locale = FacesContext.getCurrentInstance()
                .getViewRoot()
                .getLocale()
                .getLanguage();
        listaOrientacionAlimentaria = orientacionAlimentariaDAO.findTbOrientacionAlimentariaEntitiesByLocale(locale);

        return listaOrientacionAlimentaria;
    }

    public TbModalidadEstancia getModalidadEstancia() {
        return modalidadEstancia;
    }

    public void setModalidadEstancia(TbModalidadEstancia modalidadEstancia) {
        this.modalidadEstancia = modalidadEstancia;
    }
    
    public Inscripciones getInscripcionActual() {
        return inscripcionActual;
    }

    public void setInscripcionActual(Inscripciones inscripcionActual) {
        this.inscripcionActual = inscripcionActual;
    }

    public String getCorreoElectronico2() {
        return correoElectronico2;
    }

    public void setCorreoElectronico2(String correoElectronico2) {
        this.correoElectronico2 = correoElectronico2;
    }

    public String getValidate() {
        return validate;
    }

    public void setValidate(String validate) {
        this.validate = validate;
    }

    public List<TbModalidadEstancia> getListaModalidadEstancia() {
        return listaModalidadEstancia;
    }

    public void setListaModalidadEstancia(List<TbModalidadEstancia> listaModalidadEstancia) {
        this.listaModalidadEstancia = listaModalidadEstancia;
    }

    public List<String> getListaDias() {
        return listaDias;
    }

    public void setListaDias(List<String> listaDias) {
        this.listaDias = listaDias;
    }

  public Short calculaImporte() throws IOException, MessagingException {
      return calculaImporte(this.inscripcionActual);
  }
           public Short calculaImporte(Inscripciones inscripcionActual) throws IOException, MessagingException {
               return calculaImporte(inscripcionActual, this.listaDias);
           }

  public Short calculaImporte(Inscripciones inscripcionActual, List<String> listaDiasParam) throws IOException, MessagingException {

        ResourceBundle bundle;
        try {
            bundle = ResourceBundle.getBundle("resources.mensajes", FacesContext.getCurrentInstance().getViewRoot().getLocale());
        } catch (Exception e) {
            bundle = ResourceBundle.getBundle("resources.mensajes");
        }
        String valuekeyFechaLimite = bundle.getString("fecha_limite");
      List<String> listaDiasCalcular = listaDiasParam;
        if ((inscripcionActual.getModalidadEstancia() != 3 )
              && (inscripcionActual.getModalidadEstancia() != 4 )
              && (inscripcionActual.getModalidadEstancia() != 5 )
              && (inscripcionActual.getModalidadEstancia() != 7 )
              && (inscripcionActual.getModalidadEstancia() != 8 )
              && (inscripcionActual.getModalidadEstancia() != 11 ))
       {
       
       String[] array = new String[]{"T"};
           listaDiasCalcular = Arrays.asList(array);
       }
       if (listaDiasCalcular == null || listaDiasCalcular.isEmpty())
       {     
       inscripcionActual.setDuracionEstancia("[1..5]");   
       }
       else
       { 
        inscripcionActual.setDuracionEstancia(listaDiasCalcular.toString());
             
       }    
       List<Predicate> predicates = new ArrayList<Predicate>();        
       Date d = new Date();
       Date fecha_limite = new Date();
       inscripcionActual.setFechaInscripcion(d);
         DateFormat df = new SimpleDateFormat("dd/MM/yyyy");
         try {

             fecha_limite = df.parse(valuekeyFechaLimite);

         } catch (ParseException e) {
             e.printStackTrace();
         }
       if (inscripcionActual.getModalidadEstancia() != null && inscripcionActual.getModalidadEstancia().shortValue()> 0)
        {
       if (fecha_limite.compareTo(inscripcionActual.getFechaInscripcion())== -1) antes_despues = 1 ;
        else antes_despues=0 ;
        }
       listaSalida = muestraPrecios(inscripcionActual.getModalidadEstancia(),inscripcionActual.getTarifa(),antes_despues);
       
      if (listaSalida == null || listaSalida.isEmpty())
             importe_calculado = 0;
        else
        {    
        salida = listaSalida.get(0);
        if (inscripcionActual.getDuracionEstancia() != null && inscripcionActual.getDuracionEstancia().equals("[T]"))
           inscripcionActual.setImporteTotal((short)salida.getPrecio());
        else{ 
           int numDias = (listaDiasCalcular != null) ? listaDiasCalcular.size() : 0;
           inscripcionActual.setImporteTotal((short)(salida.getPrecio()*(short) numDias));
           
//          if (inscripcionActual.getModalidadEstancia().equals(5))
//          {   
//          if (inscripcionActual.getMediapension().equals(Boolean.TRUE))  
//          {short mp;
//               mp = (short)2;
//                inscripcionActual.setImporteTotal((short)(inscripcionActual.getImporteTotal()/mp));
//           }
//       }
        
        }  
        importe_calculado = inscripcionActual.getImporteTotal();
        }
      return importe_calculado;
     }
    public List<TbModalidadEstancia> muestraModalidadEstancia() {
        String locale = FacesContext.getCurrentInstance().getViewRoot().getLocale().getLanguage();
        listaModalidadEstancia = modalidadEstanciaDAO.findAllVisibles(locale); 
        this.listaModalidadEstancia = listaModalidadEstancia;
        return listaModalidadEstancia;
    }

    public List<TbPrecios> getListaPrecios() {
        return listaPrecios;
    }

    public void setListaPrecios(List<TbPrecios> listaPrecios) {
        this.listaPrecios = listaPrecios;
    }
    
    public List<TbPrecios> muestraPrecios(Integer modalidadEstancia, Integer tarifa,Integer antes_despues) {
        this.listaPrecios = preciosDAO.findPreciosCalculadora(modalidadEstancia, tarifa, antes_despues); 
        return listaPrecios;
    }
    public List<TbTarifa> getListaTarifa() {
        if (listaTarifa == null) {
            String locale = FacesContext.getCurrentInstance()
                    .getViewRoot()
                    .getLocale()
                    .getLanguage();
            listaTarifa = tarifaDAO.findTbTarifaByLocale(locale);
        }
        return listaTarifa;
    }

    public Short getImporte_calculado() {
        return importe_calculado;
    }

    public void setImporte_calculado(Short importe_calculado) {
        this.importe_calculado = importe_calculado;
    }


    public String execute() throws Exception {
        // Obtener sesión HTTP (necesaria para validar CAPTCHA)
        HttpServletRequest request = (HttpServletRequest) FacesContext.getCurrentInstance()
                .getExternalContext().getRequest();
        jakarta.servlet.http.HttpSession session = request.getSession();
        
        // Validar CAPTCHA con el nuevo método mejorado
        MyCaptcha.ValidationResult result = MyCaptcha.validate(session, validate);
        
        if (result != MyCaptcha.ValidationResult.SUCCESS) {
            // CAPTCHA inválido: mostrar mensaje de error
            FacesContext facesContext = FacesContext.getCurrentInstance();
            FacesMessage captchaMessage = new FacesMessage(
                FacesMessage.SEVERITY_ERROR,
                "Error de CAPTCHA",
                result.getMessage()
            );
            facesContext.addMessage(null, captchaMessage);
            return null;
        }
        
        // CAPTCHA válido: calcular importe
        inscripcionActual.setImporteTotal(this.calculaImporte());
        
        // Verificar inscripciones duplicadas
        Boolean noHayDuplicados = inscripcionDAO.doInscripcionesDuplicadosCount(
            inscripcionActual.getDniNie(), 
            inscripcionActual.getDuracionEstancia(), 
            inscripcionActual.getModalidadEstancia()
        );
        
        if (noHayDuplicados) {
            // No hay duplicados: guardar inscripción
            this.doGuardarInscripcion();
            return "confirmacion";
        } else {
            // Hay duplicados: mostrar mensaje de error
            FacesContext facesContext = FacesContext.getCurrentInstance();
            FacesMessage hayDuplicados = new FacesMessage(
                "Ya existe una inscripción con el mismo DNI, modalidad de estancia y duración"
            );
            facesContext.addMessage("ficha_inscripcion:dniNie", hayDuplicados);
            return null;
        }
    }
    public String doGuardarInscripcion() throws IOException, MessagingException, jakarta.mail.MessagingException, Exception {
        return doGuardarInscripcion(this.inscripcionActual);
    }

    public String doGuardarInscripcion(Inscripciones inscripcion) throws IOException, MessagingException, jakarta.mail.MessagingException, Exception {
        Locale locale;
        FacesContext facesContext = FacesContext.getCurrentInstance();
        if (facesContext != null) {
            locale = facesContext.getExternalContext().getRequestLocale();
        } else {
            locale = new Locale("es");
        }
        return doGuardarInscripcion(inscripcion, locale);
    }

    public String doGuardarInscripcion(Inscripciones inscripcion, Locale locale) throws IOException, MessagingException, jakarta.mail.MessagingException, Exception {

        inscripcion.setEstado(1);
        inscripcion.setImportePagado("0");
        inscripcionDAO.create(inscripcion);

        // El envío de correo se ha movido/duplicado en DatosResource para el API REST.
        // Para JSF se mantiene aquí si es necesario, pero evitamos duplicar si detectamos que viene de REST
        // O mejor, delegamos el envío a un método que DatosResource también pueda usar si no quiere duplicar lógica.
        
        // Si FacesContext es null, asumimos que viene de REST y DatosResource se encarga del correo
        if (FacesContext.getCurrentInstance() != null) {
            try {
                System.out.println("Enviando correo desde ManagedBean (JSF Context)");
                correoConfirmacion.enviaCorreo(inscripcion.getIdInscripcion().toString(), inscripcion.getCorreoElectronico(), inscripcion.getImporteTotal().toString(), locale);
                setCorreoElectronico2("");
            } catch (IOException e) {
                System.out.println("Error en envio de correo");
                throw new AuthenticationFailedException("Connect failed", e);
            }
        } else {
            System.out.println("ManagedBean: Detectado contexto no-JSF. El llamador debe gestionar el envío de correo si es necesario.");
        }
        
        return "confirmacion";
    }

           public TbTarifa getTarifa() {
               return tarifa;
           }

           public void setTarifa(TbTarifa tarifa) {
               this.tarifa = tarifa;
           }

       }
