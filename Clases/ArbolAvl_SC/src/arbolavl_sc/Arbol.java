/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package arbolavl_sc;

import java.util.Stack;

/**
 *
 * @author Scastanedad
 */
public class Arbol {
     private Nodo raiz;

    public Arbol() {
        this.raiz = null;
    }

    public Nodo getRaiz() {
        return raiz;
    }
    
    public void eliminar(int valor) {
        raiz = eliminarRec(raiz, valor);
    }
 
    private Nodo encontrarMinimo(Nodo nodo) {
        while (nodo.getIzquierdo() != null) {
            nodo = nodo.getIzquierdo();
        }
        return nodo;
    }
 
 
 
 
    private Nodo eliminarRec(Nodo nodo, int valor) {
        if (nodo == null) {
            return nodo;
        }

        if (valor < nodo.getValor()) {
            nodo.setIzquierdo(eliminarRec(nodo.getIzquierdo(), valor));
        } else if (valor > nodo.getValor()) {
            nodo.setDerecho(eliminarRec(nodo.getDerecho(), valor));
        } else {
            if (nodo.getIzquierdo() == null) {
                return nodo.getDerecho();
            } else if (nodo.getDerecho() == null) {
                return nodo.getIzquierdo();
            }

            Nodo temp = encontrarMinimo(nodo.getDerecho());
            nodo.setValor(temp.getValor());
            nodo.setDerecho(eliminarRec(nodo.getDerecho(), temp.getValor()));
        }

        nodo.setHeight(1 + Math.max(AlturaNodo(nodo.getIzquierdo()), AlturaNodo(nodo.getDerecho())));
        int fe = factor_equilibrio(nodo);

        // Izquierda - Izquierda
        if (fe > 1 && factor_equilibrio(nodo.getIzquierdo()) >= 0) {
            return rotacion_der(nodo);
        }
        // Izquierda - Derecha
        if (fe > 1 && factor_equilibrio(nodo.getIzquierdo()) < 0) {
            nodo.setIzquierdo(rotacion_izq(nodo.getIzquierdo()));
            return rotacion_der(nodo);
        }
        // Derecha - Derecha
        if (fe < -1 && factor_equilibrio(nodo.getDerecho()) <= 0) {
            return rotacion_izq(nodo);
        }
        // Derecha - Izquierda
        if (fe < -1 && factor_equilibrio(nodo.getDerecho()) > 0) {
            nodo.setDerecho(rotacion_der(nodo.getDerecho()));
            return rotacion_izq(nodo);
        }

        return nodo;
    }
    public static int getcol(int h) {
        if (h <= 1) {
            return 1;
        }
        return (int) Math.pow(2, h) - 1;
    }

    public static int alturaArbol(Nodo n1) {
        if (n1 == null) {
            return 0;
        }
        return Math.max(alturaArbol(n1.getIzquierdo()), alturaArbol(n1.getDerecho())) + 1;
    }

    public static void printTree(int[][] M, Nodo root, int col, int row, int height) {
        if (root == null) {
            return;
        }
        M[row][col] = root.getValor();
        if (height > 1) {
            int offset = (int) Math.pow(2, height - 2);
            printTree(M, root.getIzquierdo(), col - offset, row + 1, height - 1);
            printTree(M, root.getDerecho(), col + offset, row + 1, height - 1);
        }
    }

    public int AlturaNodo(Nodo nodo){
        if (nodo == null){
            return 0;
        }
        return nodo.getHeight();
    }
    
    public int factor_equilibrio(Nodo nodo){
        if ( nodo== null){
            return 0;
        }
        return AlturaNodo(nodo.getIzquierdo()) - AlturaNodo(nodo.getDerecho());
    }
    public void TreePrinter() {
        int h = alturaArbol(this.raiz);
        if (h == 0) {
            return;
        }
        int col = getcol(h);
        int[][] M = new int[h][col];


        for (int i = 0; i < h; i++) {
            for (int j = 0; j < col; j++) {
                M[i][j] = -1;
            }
        }

        printTree(M, this.raiz, col / 2, 0, h);

        for (int i = 0; i < h; i++) {
            for (int j = 0; j < col; j++) {
                if (M[i][j] == -1) {
                    System.out.print("   ");
                } else {
                    System.out.printf("%3d", M[i][j]);
                }
            }
            System.out.println();
        }
    }


    public Nodo rotacion_der(Nodo Y) {
        Nodo X = Y.getIzquierdo();
        Nodo temp = X.getDerecho();
        X.setDerecho(Y);
        Y.setIzquierdo(temp);
        Y.setHeight(Math.max(AlturaNodo(Y.getIzquierdo()), AlturaNodo(Y.getDerecho())) + 1);
        X.setHeight(Math.max(AlturaNodo(X.getIzquierdo()), AlturaNodo(X.getDerecho())) + 1);
        return X;
    }

    public Nodo rotacion_izq(Nodo X) {
        Nodo Y = X.getDerecho();
        Nodo temp = Y.getIzquierdo();
        Y.setIzquierdo(X);
        X.setDerecho(temp);
        X.setHeight(Math.max(AlturaNodo(X.getIzquierdo()), AlturaNodo(X.getDerecho())) + 1);
        Y.setHeight(Math.max(AlturaNodo(Y.getIzquierdo()), AlturaNodo(Y.getDerecho())) + 1);
        return Y;
    }

    public void insertar(int valor) {
        this.raiz = insertar(this.raiz, valor);
    }

    public Nodo insertar(Nodo nodo, int valor) {
        if (nodo == null) {
            return new Nodo(valor);
        }
        if (valor < nodo.getValor()) {
            nodo.setIzquierdo(insertar(nodo.getIzquierdo(), valor));
        } else if (valor > nodo.getValor()) {
            nodo.setDerecho(insertar(nodo.getDerecho(), valor));
        } else {
            return nodo;
        }
        nodo.setHeight(1 + Math.max(AlturaNodo(nodo.getIzquierdo()), AlturaNodo(nodo.getDerecho())));
        int fe = factor_equilibrio(nodo);

        // Izquierda - Izquierda
        if (fe > 1 && factor_equilibrio(nodo.getIzquierdo()) >= 0) {
            return rotacion_der(nodo);
        }
        // Izquierda - Derecha
        if (fe > 1 && factor_equilibrio(nodo.getIzquierdo()) < 0) {
            nodo.setIzquierdo(rotacion_izq(nodo.getIzquierdo()));
            return rotacion_der(nodo);
        }
        // Derecha - Derecha
        if (fe < -1 && factor_equilibrio(nodo.getDerecho()) <= 0) {
            return rotacion_izq(nodo);
        }
        // Derecha - Izquierda
        if (fe < -1 && factor_equilibrio(nodo.getDerecho()) > 0) {
            nodo.setDerecho(rotacion_der(nodo.getDerecho()));
            return rotacion_izq(nodo);
        }
        return nodo;
    }


public Nodo delete(Nodo root, int valor) {
        if (root == null) {
            return root;
        }

        if (valor < root.getValor()) {
            root.setIzquierdo(delete(root.getIzquierdo(), valor));
        } else if (valor > root.getValor()) {
            root.setDerecho ( delete(root.getDerecho(), valor));
        } else {
            // Nodo con un solo hijo o sin hijos
            if (root.getIzquierdo() == null) {
                return root.getDerecho();
            } else if (root.getDerecho() == null) {
                return root.getIzquierdo();
            }

            // Nodo con dos hijos: obtener el sucesor en orden
            root.setValor (minValue(root.getDerecho()));

            // Eliminar el sucesor en orden
            root.setDerecho(delete(root.getDerecho(), root.getValor()));
        }

        // Actualizar altura y balance
        root.setHeight ( Math.max(AlturaNodo(root.getIzquierdo()), AlturaNodo(root.getDerecho())) + 1);
        int balance = factor_equilibrio(root);

        // Rebalancear el árbol
        // Izquierda - Izquierda
        if (balance > 1 && factor_equilibrio(root.getIzquierdo()) >= 0) {
            return rotacion_der(root);
        }
        // Izquierda - Derecha
        if (balance > 1 && factor_equilibrio(root.getIzquierdo()) < 0) {
            root.setIzquierdo(rotacion_izq(root.getIzquierdo()));
            return rotacion_der(root);
        }
        // Derecha - Derecha
        if (balance < -1 && factor_equilibrio(root.getDerecho()) <= 0) {
            return rotacion_izq(root);
        }
        // Derecha - Izquierda
        if (balance < -1 && factor_equilibrio(root.getDerecho()) > 0) {
            root.setDerecho(rotacion_der(root.getDerecho()));
            return rotacion_izq(root);
        }
        return root;
    }

    public int minValue(Nodo node) {
        int minValue = node.getValor();
        while (node.getIzquierdo() != null) {
            minValue = node.getIzquierdo().getValor();
            node = node.getIzquierdo();
        }
        return minValue;
    }

    public int peso() {
        if (raiz == null) {
            return 0;
        }

        int total = 0;
        Stack<Nodo> pila = new Stack<>();
        pila.push(raiz);

        while (!pila.isEmpty()) {
            Nodo actual = pila.pop();
            total++;

            if (actual.getIzquierdo() != null) {
                pila.push(actual.getIzquierdo());
            }

            if (actual.getDerecho() != null) {
                pila.push(actual.getDerecho());
            }
        }

        return total;
    }

    public String tioCompleto(int dato) {
        Nodo actual = raiz;
        Nodo padre = null;
        Nodo abuelo = null;

        while (actual != null && actual.getValor() != dato) {
            abuelo = padre;
            padre = actual;

            if (dato < actual.getValor()) {
                actual = actual.getIzquierdo();
            } else {
                actual = actual.getDerecho();
            }
        }

        if (actual == null) {
            return "El nodo no existe";
        }

        if (padre == null || abuelo == null) {
            return "El nodo no tiene tio";
        }

        if (abuelo.getIzquierdo() == padre && abuelo.getDerecho() != null) {
            return "Tio de " + dato + ": " + abuelo.getDerecho().getValor();
        }

        if (abuelo.getDerecho() == padre && abuelo.getIzquierdo() != null) {
            return "Tio de " + dato + ": " + abuelo.getIzquierdo().getValor();
        }

        return "El nodo no tiene tio";
    }

}