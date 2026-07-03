package punto1;

public class prueba {

	

		    public static void main(String[] args) {

		        posicion p = new posicion(10, 5);

		        Guerrero g = new Guerrero("julian", p, 0);

		        Arma a = new Arma("revolver", 100, 20);

		        Armadura ar = new Armadura("Arma lvl 4", 80, 10);

		        g.setArma(a);

		        g.setArmadura(ar);

		        System.out.println(g);
		    }
		

	}


