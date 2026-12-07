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
@Table(name = "tb_modalidad_estancia")
@IdClass(TbModalidadEstanciaPK.class)
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbModalidadEstancia.findAll", query = "SELECT t FROM TbModalidadEstancia t"),
    @NamedQuery(name = "TbModalidadEstancia.findByDescModalidadEstancia", query = "SELECT t FROM TbModalidadEstancia t WHERE t.descModalidadEstancia = :descModalidadEstancia"),
    @NamedQuery(name = "TbModalidadEstancia.findByIdModalidadEstancia", query = "SELECT t FROM TbModalidadEstancia t WHERE t.idModalidadEstancia = :idModalidadEstancia"),
    @NamedQuery(name = "TbModalidadEstancia.findByVisible", query = "SELECT t FROM TbModalidadEstancia t WHERE t.visible = :visible"),
    @NamedQuery(name = "TbModalidadEstancia.findByAgrupacion", query = "SELECT t FROM TbModalidadEstancia t WHERE t.agrupacion = :agrupacion"),
    @NamedQuery(name = "TbModalidadEstancia.findByLocale", query = "SELECT t FROM TbModalidadEstancia t WHERE t.locale = :locale")})
public class TbModalidadEstancia implements Serializable {

    private static final long serialVersionUID = 1L;
    @Basic(optional = false)
    @Column(name = "desc_modalidad_estancia")
    private String descModalidadEstancia;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_modalidad_estancia")
    private Integer idModalidadEstancia;
    @Column(name = "visible")
    private Integer visible;
    @Column(name = "agrupacion")
    private Integer agrupacion;
    @Id
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 2)
    @Column(name = "locale")
    private String locale;

    public TbModalidadEstancia() {
    }

    public TbModalidadEstancia(Integer idModalidadEstancia, String locale) {
        this.idModalidadEstancia = idModalidadEstancia;
        this.locale = locale;
    }

    public TbModalidadEstancia(Integer idModalidadEstancia, String descModalidadEstancia, String locale) {
        this.idModalidadEstancia = idModalidadEstancia;
        this.descModalidadEstancia = descModalidadEstancia;
        this.locale = locale;
    }

    public String getDescModalidadEstancia() {
        return descModalidadEstancia;
    }

    public void setDescModalidadEstancia(String descModalidadEstancia) {
        this.descModalidadEstancia = descModalidadEstancia;
    }

    public Integer getIdModalidadEstancia() {
        return idModalidadEstancia;
    }

    public void setIdModalidadEstancia(Integer idModalidadEstancia) {
        this.idModalidadEstancia = idModalidadEstancia;
    }

    public Integer getVisible() {
        return visible;
    }

    public void setVisible(Integer visible) {
        this.visible = visible;
    }

    public Integer getAgrupacion() {
        return agrupacion;
    }

    public void setAgrupacion(Integer agrupacion) {
        this.agrupacion = agrupacion;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    @Override
    public int hashCode() {
        return Objects.hash(idModalidadEstancia, locale);
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof TbModalidadEstancia other)) {
            return false;
        }
        return Objects.equals(this.idModalidadEstancia, other.idModalidadEstancia)
                && Objects.equals(this.locale, other.locale);
    }

    @Override
    public String toString() {
        return "entidades.TbModalidadEstancia[ idModalidadEstancia=" + idModalidadEstancia + ", locale=" + locale + " ]";
    }

}
