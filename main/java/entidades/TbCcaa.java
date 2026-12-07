// ... existing code ...
package entidades;

import jakarta.persistence.*;

import java.io.Serializable;
import java.util.Objects ;

/**
 *
 * @author dioni
 */
@Entity(name = "TbCcaa")
@Table(name = "tb_ccaa")
@IdClass(TbCcaaPK.class)
@NamedQueries({
        @NamedQuery(name = "TbCcaa.findAll", query = "SELECT t FROM TbCcaa t"),
        @NamedQuery(name = "TbCcaa.findByIdCcaa", query = "SELECT t FROM TbCcaa t WHERE t.idCcaa = :idCcaa"),
        @NamedQuery(name = "TbCcaa.findByDescCcaa", query = "SELECT t FROM TbCcaa t WHERE t.descCcaa = :descCcaa"),
        @NamedQuery(name = "TbCcaa.findByLocale", query = "SELECT t FROM TbCcaa t WHERE t.locale = :locale")
})
public class TbCcaa implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @Basic(optional = false)
    @Column(name = "id_ccaa")
    private Integer idCcaa;

    @Basic(optional = false)
    @Column(name = "desc_ccaa")
    private String descCcaa;

    @Id
    @Basic(optional = false)
    @Column(name = "locale")
    private String locale;

    public TbCcaa() {
    }



    public TbCcaa( Integer idCcaa, String descCcaa, String locale) {

        this.idCcaa = idCcaa;
        this.descCcaa = descCcaa;
        this.locale = locale;
    }



    public Integer getIdCcaa() {
        return idCcaa;
    }

    public void setIdCcaa(Integer idCcaa) {
        this.idCcaa = idCcaa;
    }

    public String getDescCcaa() {
        return descCcaa;
    }

    public void setDescCcaa(String descCcaa) {
        this.descCcaa = descCcaa;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }


    @Override
    public int hashCode() {
        return Objects.hash(idCcaa, locale);
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof TbCcaa other)) {
            return false;
        }
        return Objects.equals(this.idCcaa, other.idCcaa)
                && Objects.equals(this.locale, other.locale);
    }

    @Override
    public String toString() {
        return "TbCcaa[ idCcaa=" + idCcaa + ", locale=" + locale + " ]";
    }
}