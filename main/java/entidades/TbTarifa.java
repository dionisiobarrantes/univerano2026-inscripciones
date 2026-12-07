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
@Table(name = "tb_tarifa")
@IdClass(TbTarifaPK.class)
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbTarifa.findAll", query = "SELECT t FROM TbTarifa t"),
    @NamedQuery(name = "TbTarifa.findByIdTarifa", query = "SELECT t FROM TbTarifa t WHERE t.idTarifa = :idTarifa"),
    @NamedQuery(name = "TbTarifa.findByDescTarifa", query = "SELECT t FROM TbTarifa t WHERE t.descTarifa = :descTarifa"),
    @NamedQuery(name = "TbTarifa.findByVisible", query = "SELECT t FROM TbTarifa t WHERE t.visible = :visible"),
    @NamedQuery(name = "TbTarifa.findByLocale", query = "SELECT t FROM TbTarifa t WHERE t.locale = :locale")})
public class TbTarifa implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_tarifa")
    private Integer idTarifa;
    @Size(max = 40)
    @Column(name = "desc_tarifa")
    private String descTarifa;
    @Column(name = "visible")
    private Short visible;
    @Id
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 5)
    @Column(name = "locale")
    private String locale;

    public TbTarifa() {
    }

    public TbTarifa(TbTarifaPK tbTarifaPK) {
        this.idTarifa = tbTarifaPK.getIdTarifa();
        this.locale = tbTarifaPK.getLocale();
    }

    public TbTarifa(Integer idTarifa, String locale) {
        this.idTarifa = idTarifa;
        this.locale = locale;
    }

    public TbTarifa(Integer idTarifa, String descTarifa, Short visible, String locale) {
        this.idTarifa = idTarifa;
        this.descTarifa = descTarifa;
        this.visible = visible;
        this.locale = locale;
    }

    public Integer getIdTarifa() {
        return idTarifa;
    }

    public void setIdTarifa(Integer idTarifa) {
        this.idTarifa = idTarifa;
    }

    public String getDescTarifa() {
        return descTarifa;
    }

    public void setDescTarifa(String descTarifa) {
        this.descTarifa = descTarifa;
    }

    public Short getVisible() {
        return visible;
    }

    public void setVisible(Short visible) {
        this.visible = visible;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    @Override
    public int hashCode() {
        return Objects.hash(idTarifa, locale);
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof TbTarifa other)) {
            return false;
        }
        return Objects.equals(this.idTarifa, other.idTarifa)
                && Objects.equals(this.locale, other.locale);
    }

    @Override
    public String toString() {
        return "entidades.TbTarifa[ idTarifa=" + idTarifa + ", locale=" + locale + " ]";
    }
    
}
