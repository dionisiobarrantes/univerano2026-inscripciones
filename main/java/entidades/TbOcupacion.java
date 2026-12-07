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
@Table(name = "tb_ocupacion")
@IdClass(TbOcupacionPK.class)
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbOcupacion.findAll", query = "SELECT t FROM TbOcupacion t"),
    @NamedQuery(name = "TbOcupacion.findByIdOcupacion", query = "SELECT t FROM TbOcupacion t WHERE t.idOcupacion = :idOcupacion"),
    @NamedQuery(name = "TbOcupacion.findByDescOcupacion", query = "SELECT t FROM TbOcupacion t WHERE t.descOcupacion = :descOcupacion"),
    @NamedQuery(name = "TbOcupacion.findByLocale", query = "SELECT t FROM TbOcupacion t WHERE t.locale = :locale")})
public class TbOcupacion implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_ocupacion")
    private Integer idOcupacion;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 40)
    @Column(name = "desc_ocupacion")
    private String descOcupacion;
    @Id
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 5)
    @Column(name = "locale")
    private String locale;

    public TbOcupacion() {
    }

    public TbOcupacion(Integer idOcupacion) {
        this.idOcupacion = idOcupacion;
    }

    public TbOcupacion(Integer idOcupacion, String descOcupacion) {
        this.idOcupacion = idOcupacion;
        this.descOcupacion = descOcupacion;
    }

    public TbOcupacion(Integer idOcupacion, String descOcupacion, String locale) {
        this.idOcupacion = idOcupacion;
        this.descOcupacion = descOcupacion;
        this.locale = locale;
    }

    public Integer getIdOcupacion() {
        return idOcupacion;
    }

    public void setIdOcupacion(Integer idOcupacion) {
        this.idOcupacion = idOcupacion;
    }

    public String getDescOcupacion() {
        return descOcupacion;
    }

    public void setDescOcupacion(String descOcupacion) {
        this.descOcupacion = descOcupacion;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    @Override
    public int hashCode() {
        return Objects.hash(idOcupacion, locale);
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof TbOcupacion other)) {
            return false;
        }
        return Objects.equals(this.idOcupacion, other.idOcupacion)
                && Objects.equals(this.locale, other.locale);
    }

    @Override
    public String toString() {
        return "entidades.TbOcupacion[ idOcupacion=" + idOcupacion + ", locale=" + locale + " ]";
    }
    
}
