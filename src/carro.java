public class carro extends Vehiculo {

private int numeroPuertas;

public carro(String marca, String modelo, int year, int velocidad, int pasajeros, int numeroPuertas){
    super(marca, year, modelo, velocidad, pasajeros);
this.numeroPuertas = numeroPuertas;

}

public void pique(){
    System.out.println("Picanding y con estas puertas" + numeroPuertas);
}



}
