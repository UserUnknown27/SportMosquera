package sportmosquera;

// datos de una reserva de plazas
public class Reserva {

    private Socio socio;
    private Actividad actividad;
    private String dia;
    private int plazas;

    public Reserva(Socio socio, Actividad actividad, String dia, int plazas) {
        this.socio = socio;
        this.actividad = actividad;
        this.dia = dia;
        this.plazas = plazas;
    }

    public Socio getSocio() {
        return socio;
    }

    public void setSocio(Socio socio) {
        this.socio = socio;
    }

    public Actividad getActividad() {
        return actividad;
    }

    public void setActividad(Actividad actividad) {
        this.actividad = actividad;
    }

    public String getDia() {
        return dia;
    }

    public void setDia(String dia) {
        this.dia = dia;
    }

    public int getPlazas() {
        return plazas;
    }

    public void setPlazas(int plazas) {
        this.plazas = plazas;
    }
}
