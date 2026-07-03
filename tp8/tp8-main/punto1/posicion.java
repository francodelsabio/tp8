package punto1;

public class posicion {
	private double X;
	private double Y;
	
	public posicion(double x, double y) {
		
		this.X = x;
		this.Y = y;
	}

	public double getX() {
		return X;
	}

	public double getY() {
		return Y;
	}

	public void setX(double x) {
		this.X = x;
	}

	public void setY(double y) {
		this.Y = y;
	}
	  public void mueve(double incrementoX, double incrementoY) {
	        this.X += incrementoX;
	        this.Y += incrementoY;
	    }

	
	  public String toString() {
		return "posicion [X=" + X + ", Y=" + Y + "]";
	  }
	  

}
