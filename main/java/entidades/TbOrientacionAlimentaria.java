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
@Table(name = "tb_orientacion_alimentaria")
@IdClass(TbOrientacionAlimentariaPK.class)
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbOrientacionAlimentaria.findAll", query = "SELECT t FROM TbOrientacionAlimentaria t"),
    @NamedQuery(name = "TbOrientacionAlimentaria.findByIdOrientacionAlimentaria", query = "SELECT t FROM TbOrientacionAlimentaria t WHERE t.idOrientacionAlimentaria = :idOrientacionAlimentaria"),
    @NamedQuery(name = "TbOrientacionAlimentaria.findByDescOrientacionAlimentaria", query = "SELECT t FROM TbOrientacionAlimentaria t WHERE t.descOrientacionAlimentaria = :descOrientacionAlimentaria"),
    @NamedQuery(name = "TbOrientacionAlimentaria.findByLocale", query = "SELECT t FROM TbOrientacionAlimentaria t WHERE t.locale = :locale")
})
public class TbOrientacionAlimentaria implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_orientacion_alimentaria")
    private Integer idOrientacionAlimentaria;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 30)
    @Column(name = "desc_orientacion_alimentaria")
    private String descOrientacionAlimentaria;
    @Id
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 5)
    @Column(name = "locale")
    private String locale;

    public TbOrientacionAlimentaria() {
    }

    public TbOrientacionAlimentaria(TbOrientacionAlimentariaPK tbOrientacionAlimentariaPK) {
        this.idOrientacionAlimentaria = tbOrientacionAlimentariaPK.getIdOrientacionAlimentaria();
        this.locale = tbOrientacionAlimentariaPK.getLocale();
    }

    public TbOrientacionAlimentaria(Integer idOrientacionAlimentaria, String descOrientacionAlimentaria, String locale) {
        this.idOrientacionAlimentaria = idOrientacionAlimentaria;
        this.descOrientacionAlimentaria = descOrientacionAlimentaria;
        this.locale = locale;
    }

    public Integer getIdOrientacionAlimentaria() {
        return idOrientacionAlimentaria;
    }

    public void setIdOrientacionAlimentaria(Integer idOrientacionAlimentaria) {
        this.idOrientacionAlimentaria = idOrientacionAlimentaria;
    }

    public String getDescOrientacionAlimentaria() {
        return descOrientacionAlimentaria;
    }

    public void setDescOrientacionAlimentaria(String descOrientacionAlimentaria) {
        this.descOrientacionAlimentaria = descOrientacionAlimentaria;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    @Override
    public int hashCode() {
        return Objects.hash(idOrientacionAlimentaria, locale);
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof TbOrientacionAlimentaria other)) {
            return false;
        }
        return Objects.equals(this.idOrientacionAlimentaria, other.idOrientacionAlimentaria)
                && Objects.equals(this.locale, other.locale);
    }

    @Override
    public String toString() {
        return "entidades.TbOrientacionAlimentaria[ idOrientacionAlimentaria=" + idOrientacionAlimentaria + ", locale=" + locale + " ]";
    }
    
}
