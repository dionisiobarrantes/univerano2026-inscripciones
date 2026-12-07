package entidades;

import java.io.Serializable;
import java.util.Objects;

public class TbTarifaPK implements Serializable {

    private Integer idTarifa;
    private String locale;

    public TbTarifaPK() {
    }

    public TbTarifaPK(Integer idTarifa, String locale) {
        this.idTarifa = idTarifa;
        this.locale = locale;
    }

    public Integer getIdTarifa() {
        return idTarifa;
    }

    public void setIdTarifa(Integer idTarifa) {
        this.idTarifa = idTarifa;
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
    public boolean equals(Object obj) {
        if (!(obj instanceof TbTarifaPK other)) {
            return false;
        }
        return Objects.equals(this.idTarifa, other.idTarifa)
                && Objects.equals(this.locale, other.locale);
    }
}
