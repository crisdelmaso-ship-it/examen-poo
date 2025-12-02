public class PlatoComida extends ItemMenu {
    
    private boolean esVegetariano;

    public PlatoComida (String id, String nombre, Double precio, boolean esVegetariano){
        super(id,nombre,precio);
        this.esVegetariano = esVegetariano;
    }

    @Override
     public String obtenerDetalles() {
       String mensajeF = " El ID es : "  +  getid() + " El plato es : " + getNombre() + " el precio es : " + getPrecio() + " es vegetariano: " + esVegetariano ;
       return mensajeF; 

 }   
}
