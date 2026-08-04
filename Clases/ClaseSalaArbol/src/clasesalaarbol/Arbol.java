/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clasesalaarbol;

/**
 * @author Leryl💜
 */
public class Arbol {
    
    private Nodo raiz;

    public Nodo getRaiz() {
        return raiz;
        
    }

    public void setRaiz(Nodo raiz) {
        this.raiz = raiz;
    }

    public Arbol() {
        this.raiz = null;
    }
    public void agregar (char valor){
        Nodo newnodo = new Nodo(valor);
        if(this.raiz == null){
            this.raiz = newnodo;
        }
        else{
            agregar_recursivo(this.raiz, newnodo);
        }
        
    }
    public void agregar_recursivo(Nodo nodo, Nodo newnodo){
        if (newnodo.getDato()<nodo.getDato()){
            if (nodo.getIzquierdo()== null){
                nodo.setIzquierdo(newnodo);
            }
            else{
                agregar_recursivo(nodo.getIzquierdo(), newnodo);
            }
        }else{
            if (nodo.getDerecho()== null){
                nodo.setDerecho(newnodo);
            }
            else{
                agregar_recursivo(nodo.getDerecho(), newnodo);
            }
        }
    }
    public void imprimir ( Nodo n1 ,int nivel ){
        if ( n1 != null ){
            imprimir ( n1.getDerecho() , nivel+1 );
            for (int i = 0; i < nivel; i++){
                System.out.print ("      ");
            }
            System.out.println(n1.getDato() );
            imprimir (n1.getIzquierdo() , nivel+1 );
           
        }
    }
    
    public void preorden ( Nodo nodo){
        if (nodo == null){
        return;
        }
        System.out.print(nodo.getDato()+"-");
        preorden(nodo.getIzquierdo());
        preorden(nodo.getDerecho());
    }
    
    public void inorden ( Nodo nodo){
        if (nodo == null){
        return;}
        inorden(nodo.getIzquierdo());
        System.out.print(nodo.getDato() + "-");
        
        inorden(nodo.getDerecho());
        }
    
    public void posorden ( Nodo nodo){
        if (nodo == null){return;}
        posorden(nodo.getIzquierdo());
        posorden(nodo.getDerecho());
        System.out.print(nodo.getDato() + "-");
        
}
    public int pesar(Nodo nodo) {
            if (nodo == null) {
                return 0;
            }
            return 1 + pesar(nodo.getIzquierdo()) + pesar(nodo.getDerecho());
        }
}
