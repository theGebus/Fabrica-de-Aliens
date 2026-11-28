package fabricaAliens.Test;

import fabricaAliens.Aliens;

public class TestAgregarOjos {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Aliens alien = new Aliens(15, "Verde");

		alien.agregarOjos(3);

		alien.imprimir();
		
		Aliens alien2 = new Aliens(30, "Verde");

		alien2.agregarOjos(12);

		alien2.imprimir();
		
		Aliens alien3 = new Aliens(15, "Verde");

		alien3.agregarOjos(9);

		alien3.imprimir();
		
	}

}
