package punto1;

public class Guerrero {

    private String nombre;
    private posicion posicion;
    private Arma arma;
    private Armadura armadura;
    private double vitalidad = 500;
    private double nivelDanio;

    public Guerrero(String nombre, posicion posicion, double nivelDanio) {

        this.nombre = nombre;
        this.posicion = posicion;
        this.nivelDanio = nivelDanio;
    }

    public String getNombre() {
        return nombre;
    }

    public double getX() {
        return posicion.getX();
    }

    public double getY() {
        return posicion.getY();
    }

    public void setX(double x) {
        posicion.setX(x);
    }

    public void setY(double y) {
        posicion.setY(y);
    }

    public void mueve(double incrementoX, double incrementoY) {
        posicion.mueve(incrementoX, incrementoY);
    }

    public double getNivelDanio() {

        if (arma != null) {
            return arma.getNivelDanio();
        }

        return nivelDanio;
    }

    public double getNivelDefensa() {

        if (armadura != null) {
            return armadura.getPorcentajeDefensa();
        }

        return 0;
    }

    public double getVitalidad() {
        return vitalidad;
    }

    public void setArma(Arma arma) {
        this.arma = arma;
    }

    public void setArmadura(Armadura armadura) {
        this.armadura = armadura;
    }

    public void recibirDanio(double cantidad) {

        if (armadura != null) {

            double defensa = armadura.getPorcentajeDefensa();

            double danioReducido = cantidad - (cantidad * defensa / 100);

            vitalidad -= danioReducido;
        }

        else {
            vitalidad -= cantidad;
        }

        if (vitalidad < 0) {
            vitalidad = 0;
        }
    }

	@Override
	public String toString() {
		return "Guerrero [nombre=" + nombre + ", posicion=" + posicion + ", arma=" + arma + ", armadura=" + armadura
				+ ", vitalidad=" + vitalidad + ", nivelDanio=" + nivelDanio + "]";
	}
    
    
    
    
}
