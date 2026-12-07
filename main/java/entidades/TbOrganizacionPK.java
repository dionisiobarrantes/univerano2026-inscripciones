package entidades;

import java.io.Serializable;
import java.util.Objects;

public class TbOrganizacionPK implements Serializable {

    private Integer idOrganizacion;
    private String locale;

    public TbOrganizacionPK() {
    }

    public TbOrganizacionPK(Integer idOrganizacion, String locale) {
        this.idOrganizacion = idOrganizacion;
        this.locale = locale;
    }

    public Integer getIdOrganizacion() {
        return idOrganizacion;
    }

    public void setIdOrganizacion(Integer idOrganizacion) {
        this.idOrganizacion = idOrganizacion;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    @Override
    public int hashCode() {
        return Objects.hash(idOrganizacion, locale);
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof TbOrganizacionPK other)) {
            return false;
        }
        return Objects.equals(this.idOrganizacion, other.idOrganizacion)
                && Objects.equals(this.locale, other.locale);
    }
}
