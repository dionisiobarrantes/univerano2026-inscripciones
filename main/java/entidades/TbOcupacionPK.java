package entidades;

import java.io.Serializable;
import java.util.Objects;

public class TbOcupacionPK implements Serializable {

    private Integer idOcupacion;
    private String locale;

    public TbOcupacionPK() {
    }

    public TbOcupacionPK(Integer idOcupacion, String locale) {
        this.idOcupacion = idOcupacion;
        this.locale = locale;
    }

    public Integer getIdOcupacion() {
        return idOcupacion;
    }

    public void setIdOcupacion(Integer idOcupacion) {
        this.idOcupacion = idOcupacion;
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
    public boolean equals(Object obj) {
        if (!(obj instanceof TbOcupacionPK other)) {
            return false;
        }
        return Objects.equals(this.idOcupacion, other.idOcupacion)
                && Objects.equals(this.locale, other.locale);
    }
}
