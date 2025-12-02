public class Principal {
    public static void main(String[] args) {
        
        ItemMenu menu1 = new ItemMenu("1","cristian", 12900);
        PlatoComida menu2 = new PlatoComida("2", "paisa", 12.00, true);
        Bebida menu3 = new Bebida("3", "churrasco", 12000,300);

         System.out.println(menu1.obtenerDetalles());
         System.out.println(menu2.obtenerDetalles());
         System.out.println(menu3.obtenerDetalles());

        
    }
}
