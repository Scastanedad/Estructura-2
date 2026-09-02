/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package clasesalaarbol;

public class ClaseSalaArbol {

    public static void main(String[] args) {

        Arbol arbolito = new Arbol();

        // Agregar nodos
        arbolito.agregar(8);
        arbolito.agregar(3);
        arbolito.agregar(1);
        arbolito.agregar(20);
        arbolito.agregar(10);
        arbolito.agregar(5);
        arbolito.agregar(4);

        // Mostrar árbol
        System.out.println("ARBOL:");
        arbolito.TreePrinter();

        // Recorrido Preorden
        System.out.print("Preorden: ");
        arbolito.preorden(arbolito.getRaiz());
        System.out.println();

        // Recorrido Inorden
        System.out.print("Inorden: ");
        arbolito.inorden(arbolito.getRaiz());
        System.out.println();

        // Recorrido Posorden
        System.out.print("Posorden: ");
        arbolito.posorden(arbolito.getRaiz());
        System.out.println();

        // Peso
        System.out.println("Peso del arbol: "
                + arbolito.pesar(arbolito.getRaiz()));

        // Altura
        System.out.println("Altura del arbol: "
                + Arbol.alturaArbol(arbolito.getRaiz()));

        // Hojas
        System.out.print("Hojas: ");
        arbolito.mostrarHojas(arbolito.getRaiz());
        System.out.println();

        // Recorridos iterativos
        System.out.print("Preorden iterativo: ");
        arbolito.preordenIT(arbolito.getRaiz());

        System.out.print("Inorden iterativo: ");
        arbolito.inordenIT(arbolito.getRaiz());

        System.out.print("Posorden iterativo: ");
        arbolito.posordenIT(arbolito.getRaiz());
        
        System.out.println("Obtener tio de 4");
        System.out.println(arbolito.obtenerTio(arbolito.getRaiz(), 4));
    }
}
