
package fabricaAliens;

public class Aliens {

    private int tamanio;
    private String color;
    private int numeroDeOjos;
    private int numeroDeBrazos;
    private int numeroDePies;

    private double precioDeOjos;
    private double precioDelCuerpo;
    private double precioDeExtremidad;
    
    public double precioTotal = 0;

    //=================== Constructor ===================

    public Aliens(int tamanio, String color) {

        this.color = color;

        if (tamanio < 5) {
            System.out.println("Tamaño fuera del rango. ¡Ajuste exitoso!");
            this.tamanio = 5;

        } else if (tamanio > 30) {
            System.out.println("Tamaño fuera del rango. ¡Ajuste exitoso!");
            this.tamanio = 30;

        } else {
            this.tamanio = tamanio;
        }

        //=================== Aplicar precios ===================

        this.precioDelCuerpo = this.tamanio * 0.20;
        this.precioDeExtremidad = this.tamanio * 0.10;
        this.precioDeOjos = this.tamanio * 0.05;

    } // FIN DEL CONSTRUCTOR



  //=================== Agregar Brazos ===================

  public boolean agregarBrazos(int cantidad) {

      if (cantidad < 0) {
          return false;
      }else if (this.numeroDeBrazos + this.numeroDePies + cantidad > 10) {
          System.out.println("¡Excede el límite de extremidades!");
          return false;
      }

      this.numeroDeBrazos += cantidad;
      calcularPrecioTotal();

      System.out.println("¡Brazos agregados correctamente!");
      return true;
  }


  //=================== Agregar Piernas ===================

  public boolean agregarPiernas(int cantidad) {

      if (cantidad < 0) {
          return false;
      }else if (this.numeroDeBrazos + this.numeroDePies + cantidad > 10) {
          System.out.println("¡Excede el límite de extremidades!");
          return false;
      }

      this.numeroDePies += cantidad;
      calcularPrecioTotal();

      System.out.println("¡Piernas agregadas correctamente!");
      return true;
  }


//=============== Agregar Ojos =================

public boolean agregarOjos(int cantidad) {

    if (cantidad < 0) {
        return false;

    } else if (this.tamanio >= 5 && this.tamanio <= 10 && cantidad <= 3) {

        this.numeroDeOjos += cantidad;
        calcularPrecioTotal();
        System.out.println("¡Ojos agregados correctamente!");
        return true;

    } else if (this.tamanio > 10 && this.tamanio <= 20 && cantidad <= 5) {

        this.numeroDeOjos += cantidad;
        calcularPrecioTotal();
        System.out.println("¡Ojos agregados correctamente!");
        return true;

    } else if (this.tamanio > 20 && this.tamanio <= 30 && cantidad <= 7) {

        this.numeroDeOjos += cantidad;
        calcularPrecioTotal();
        System.out.println("¡Ojos agregados correctamente!");
        return true;
    }

    System.out.println("¡Excede el límite de ojos!");
    return false;
}




//=============== Calcular Precio Total =================

public void calcularPrecioTotal() {

  this.precioTotal = this.precioDelCuerpo
          + ((this.numeroDeBrazos + this.numeroDePies) * this.precioDeExtremidad)
          + (this.numeroDeOjos * this.precioDeOjos);

}

	

    
    //=================== Métodos GET ===================

    public int getTamanio() {
        return tamanio;
    }

    public String getColor() {
        return color;
    }

    public int getNumeroDeOjos() {
        return numeroDeOjos;
    }

    public int getNumeroDeBrazos() {
        return numeroDeBrazos;
    }

    public int getNumeroDePies() {
        return numeroDePies;
    }

    public double getPrecioDeOjos() {
        return precioDeOjos;
    }

    public double getPrecioDelCuerpo() {
        return precioDelCuerpo;
    }

    public double getPrecioDeExtremidad() {
        return precioDeExtremidad;
    }
    
    public double getprecioTotal() {
    	return precioTotal;
    }


    //=================== Método IMPRIMIR ===================

    public void imprimir() {

        System.out.println("===== INFORMACIÓN DEL ALIEN =====");
        System.out.println("Tamaño: " + tamanio + " cm");
        System.out.println("Color: " + color);
        System.out.println("Número de ojos: " + numeroDeOjos);
        System.out.println("Número de brazos: " + numeroDeBrazos);
        System.out.println("Número de pies: " + numeroDePies);
        System.out.println("Precio del cuerpo: " + precioDelCuerpo);
        System.out.println("Precio de extremidad: " + precioDeExtremidad);
        System.out.println("Precio de ojos: " + precioDeOjos);
        System.out.println("Precio Total del Producto: " + precioTotal);

    }

}
