package entidades;

import java.io.Serializable;
import java.util.Objects;

public class TbCcaaPK implements Serializable {

    private Integer idCcaa;
    private String locale;

    public TbCcaaPK() {
    }

    public TbCcaaPK(Integer idCcaa, String locale) {
        this.idCcaa = idCcaa;
        this.locale = locale;
    }

    public Integer getIdCcaa() {
        return idCcaa;
    }

    public void setIdCcaa(Integer idCcaa) {
        this.idCcaa = idCcaa;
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
    public boolean equals(Object obj) {
        if (!(obj instanceof TbCcaaPK other)) {
            return false;
        }
        return Objects.equals(this.idCcaa, other.idCcaa)
                && Objects.equals(this.locale, other.locale);
    }
}