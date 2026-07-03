package punto1;

public class Arma {

    private String nombre;
    private double nivelDanio;
    private double porcentajeRotura;

    public Arma(String nombre, double nivelDanio, double porcentajeRotura) {

        this.nombre = nombre;
        this.nivelDanio = nivelDanio;
        this.porcentajeRotura = porcentajeRotura;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getNivelDanio() {

        double reduccion = nivelDanio * (porcentajeRotura / 100);

        return nivelDanio - reduccion;
    }

    public void setNivelDanio(double nivelDanio) {
        this.nivelDanio = nivelDanio;
    }

    public double getPorcentajeRotura() {
        return porcentajeRotura;
    }

    public void setPorcentajeRotura(double porcentajeRotura) {
        this.porcentajeRotura = porcentajeRotura;
    }

    public void romper(double cantidad) {

        porcentajeRotura += cantidad;

        if (porcentajeRotura > 100) {
            porcentajeRotura = 100;
        }
    }

	@Override
	public String toString() {
		return "Arma [nombre=" + nombre + ", nivelDanio=" + nivelDanio + ", porcentajeRotura=" + porcentajeRotura + "]";
	}
    
}
