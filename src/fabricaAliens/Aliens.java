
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

      System.out.println("¡Piernas agregadas correctamente!");
      return true;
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

    }

}
