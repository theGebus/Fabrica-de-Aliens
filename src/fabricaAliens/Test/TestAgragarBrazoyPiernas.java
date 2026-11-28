package fabricaAliens.Test;

import fabricaAliens.Aliens;

public class TestAgragarBrazoyPiernas {

	public static void main(String[] args) {
		
Aliens muñecoN1 = new Aliens(25,"Azul");
		muñecoN1.agregarBrazos(6);
		muñecoN1.agregarPiernas(2);
		muñecoN1.imprimir();
		
 Aliens muñecoN2 = new Aliens(60,"Rojo");
		
        muñecoN2.agregarBrazos(3);
	    muñecoN2.agregarPiernas(5);
		muñecoN2.imprimir();
	
 Aliens muñecoN3 = new Aliens(60,"Rojo");
			
	        muñecoN3.agregarBrazos(-3);
		    muñecoN3.agregarPiernas(-5);
			muñecoN3.imprimir();

	}

}
