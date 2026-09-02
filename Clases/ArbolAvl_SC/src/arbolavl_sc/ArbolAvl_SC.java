package arbolavl_sc;

/**
 *
 * @author Scastanedad
 */
public class ArbolAvl_SC {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Arbol arbolito = new Arbol();
        int []V={100,29,71,82,48,39,101,22,46,17,3,20,25,10};
        
        System.out.println("=== INSERTANDO ELEMENTOS ===");
        for (int i : V){
            arbolito.insertar(i);
        }
        
        System.out.println("\n=== IMPRESION DEL ARBOL INICIAL ===");
        arbolito.TreePrinter();
        
        System.out.println("\n=== ELIMINANDO EL ELEMENTO 100 ===");
        arbolito.delete(arbolito.getRaiz(), 100);
        
        System.out.println("\n=== IMPRESION DEL ARBOL TRAS LA ELIMINACION ===");
        arbolito.TreePrinter();
    }
}