public class Bebida extends ItemMenu {

    private int volumenEnML;

    public Bebida(String id, String nombre, double precio, int volumenEnML){
        super(id, nombre, precio);
        this.volumenEnML = volumenEnML;
     }

         public String obtenerDetalles(){
       String mensajeF = "El ID es "  +  getid() + " El Plato es " + getNombre() + " El precio es : " + getPrecio() + " Y su bebida es de : " +  volumenEnML + "ML";
       return mensajeF; 
        

    }
    
    
}
