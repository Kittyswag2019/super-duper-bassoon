public class moto extends Vehiculo {

    private boolean gatolateral;

    public moto(String marca, int year, String modelo, int pasajeros, int velocidad, boolean gatolateral){
        super(marca, year, modelo, pasajeros, velocidad);
        this.gatolateral = gatolateral;
    }

    public void endo(){
        System.out.println("Se encuentra haciendo un endo y tiene gato lateral" + gatolateral);
    }




    
}
