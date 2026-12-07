package entidades;

import java.io.Serializable;
import java.util.Objects;

public class TbModalidadEstanciaPK implements Serializable {

    private Integer idModalidadEstancia;
    private String locale;

    public TbModalidadEstanciaPK() {
    }

    public TbModalidadEstanciaPK(Integer idModalidadEstancia, String locale) {
        this.idModalidadEstancia = idModalidadEstancia;
        this.locale = locale;
    }

    public Integer getIdModalidadEstancia() {
        return idModalidadEstancia;
    }

    public void setIdModalidadEstancia(Integer idModalidadEstancia) {
        this.idModalidadEstancia = idModalidadEstancia;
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
    public boolean equals(Object obj) {
        if (!(obj instanceof TbModalidadEstanciaPK other)) {
            return false;
        }
        return Objects.equals(this.idModalidadEstancia, other.idModalidadEstancia)
                && Objects.equals(this.locale, other.locale);
    }
}
