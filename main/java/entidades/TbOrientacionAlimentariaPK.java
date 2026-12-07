package entidades;

import java.io.Serializable;
import java.util.Objects;

public class TbOrientacionAlimentariaPK implements Serializable {

    private Integer idOrientacionAlimentaria;
    private String locale;

    public TbOrientacionAlimentariaPK() {
    }

    public TbOrientacionAlimentariaPK(Integer idOrientacionAlimentaria, String locale) {
        this.idOrientacionAlimentaria = idOrientacionAlimentaria;
        this.locale = locale;
    }

    public Integer getIdOrientacionAlimentaria() {
        return idOrientacionAlimentaria;
    }

    public void setIdOrientacionAlimentaria(Integer idOrientacionAlimentaria) {
        this.idOrientacionAlimentaria = idOrientacionAlimentaria;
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
    public boolean equals(Object obj) {
        if (!(obj instanceof TbOrientacionAlimentariaPK other)) {
            return false;
        }
        return Objects.equals(this.idOrientacionAlimentaria, other.idOrientacionAlimentaria)
                && Objects.equals(this.locale, other.locale);
    }
}
