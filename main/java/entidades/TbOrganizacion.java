/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entidades;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import java.io.Serializable;
import java.util.Objects;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author dioni
 */
@Entity
@Table(name = "tb_organizacion")
@IdClass(TbOrganizacionPK.class)
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbOrganizacion.findAll", query = "SELECT t FROM TbOrganizacion t"),
    @NamedQuery(name = "TbOrganizacion.findByIdOrganizacion", query = "SELECT t FROM TbOrganizacion t WHERE t.idOrganizacion = :idOrganizacion"),
    @NamedQuery(name = "TbOrganizacion.findByDescOrganizacion", query = "SELECT t FROM TbOrganizacion t WHERE t.descOrganizacion = :descOrganizacion"),
    @NamedQuery(name = "TbOrganizacion.findByLocale", query = "SELECT t FROM TbOrganizacion t WHERE t.locale = :locale")})
public class TbOrganizacion implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_organizacion")
    private Integer idOrganizacion;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 45)
    @Column(name = "desc_organizacion")
    private String descOrganizacion;
    @Id
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 5)
    @Column(name = "locale")
    private String locale;

    public TbOrganizacion() {
    }

    public TbOrganizacion(Integer idOrganizacion) {
        this.idOrganizacion = idOrganizacion;
    }

    public TbOrganizacion(Integer idOrganizacion, String descOrganizacion, String locale) {
        this.idOrganizacion = idOrganizacion;
        this.descOrganizacion = descOrganizacion;
        this.locale = locale;
    }

    public Integer getIdOrganizacion() {
        return idOrganizacion;
    }

    public void setIdOrganizacion(Integer idOrganizacion) {
        this.idOrganizacion = idOrganizacion;
    }

    public String getDescOrganizacion() {
        return descOrganizacion;
    }

    public void setDescOrganizacion(String descOrganizacion) {
        this.descOrganizacion = descOrganizacion;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    @Override
    public int hashCode() {
        return Objects.hash(idOrganizacion, locale);
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof TbOrganizacion other)) {
            return false;
        }
        return Objects.equals(this.idOrganizacion, other.idOrganizacion)
                && Objects.equals(this.locale, other.locale);
    }

    @Override
    public String toString() {
        return "entidades.TbOrganizacion[ idOrganizacion=" + idOrganizacion + ", locale=" + locale + " ]";
    }
    
}
