package punto1;

public class Armadura {

    private String nombre;
    private double porcentajeDefensa;
    private double porcentajeRotura;

    public Armadura(String nombre, double porcentajeDefensa, double porcentajeRotura) {

        this.nombre = nombre;
        this.porcentajeDefensa = porcentajeDefensa;
        this.porcentajeRotura = porcentajeRotura;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPorcentajeDefensa() {

        double reduccion = porcentajeDefensa * (porcentajeRotura / 100);

        return porcentajeDefensa - reduccion;
    }

    public void setPorcentajeDefensa(double porcentajeDefensa) {
        this.porcentajeDefensa = porcentajeDefensa;
    }

    public double getPorcentajeRotura() {
        return porcentajeRotura;
    }

    public void setPorcentajeRotura(double porcentajeRotura) {
        this.porcentajeRotura = porcentajeRotura;
    }

    public void rotura(double cantidad) {

        porcentajeRotura += cantidad;

        if (porcentajeRotura > 100) {
            porcentajeRotura = 100;
        }
    }

	@Override
	public String toString() {
		return "Armadura [nombre=" + nombre + ", porcentajeDefensa=" + porcentajeDefensa + ", porcentajeRotura="
				+ porcentajeRotura + "]";
	}
    
    
}