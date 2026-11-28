package fabricaAliens.Test;

import fabricaAliens.Aliens;

public class TestPrecioFinalAliens {

	public static void main(String[] args) {
		

		Aliens alien = new Aliens(15, "Verde");

		alien.agregarOjos(3);
		alien.agregarBrazos(2);
		alien.agregarPiernas(5);

		alien.imprimir();
	}

}
