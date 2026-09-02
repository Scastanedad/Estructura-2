/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package arbolavl_sc;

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
        while (nodo.izquierdo != null) {
            nodo = nodo.izquierdo;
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
        X.setHeight(Math.max(AlturaNodo(Y.getIzquierdo()), AlturaNodo(Y.getDerecho()) + 1));
        Y.setHeight(Math.max(AlturaNodo(X.getIzquierdo()), AlturaNodo(X.getDerecho()) + 1));
        return X;
    }

    public Nodo rotacion_izq(Nodo X) {
        Nodo Y = X.getDerecho();
        Nodo temp = Y.getIzquierdo();
        Y.setIzquierdo(X);
        X.setDerecho(temp);
        X.setHeight(Math.max(AlturaNodo(X.getDerecho()), AlturaNodo(X.getIzquierdo()) + 1));
        Y.setHeight(Math.max(AlturaNodo(Y.getDerecho()), AlturaNodo(Y.getIzquierdo()) + 1));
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
        if (fe > 1 & factor_equilibrio(nodo.getDerecho()) >= 0) {
            System.out.println("rotacion derecha");
            return rotacion_der(nodo);
        }
        if (fe < -1 && factor_equilibrio(nodo.getIzquierdo()) <= 0) {
            System.out.println("Rotacion izquierda");
            return rotacion_izq(nodo);
        }
        if (fe > 1 && factor_equilibrio(nodo.getIzquierdo()) < 0) {
            nodo.setIzquierdo(rotacion_izq(nodo.getIzquierdo()));
            return rotacion_der(nodo);
        }
        if (fe < -1 && factor_equilibrio(nodo.getIzquierdo()) > 0) {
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
        // (código para realizar las rotaciones necesarias según el balance)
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

}