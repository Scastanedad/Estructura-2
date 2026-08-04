# Estructura 2

## Estructura basica nodo

En los arboles binarios, los nodos tienen su valor correspondiente, su hijo derecho y su hijo izquierdo, por lo que en java declararemos esos tres atributos, y los tres seran privados.

```java
public class Nodo {
    //Atributo
    private char dato;
    private Nodo izquierdo;
    private Nodo derecho;
}
```

Aparte de esto, debe tener siempre el metodo constructor, y sus respectivos getters y setters:

```java
    //Metodo constructor
    public Nodo(char dato) {
        this.dato = dato;
        this.izquierdo = null;
        this.derecho = null;
    }
```
## Estructura basica arbol

Los arboles solo deben tener conocimiento de su nodo raiz, a partir de eso son los nodos que saben los unos de los otros, es decir, el unico atributo que tendra el arbol sera de tipo nodo, y le denominaremos **raiz**. Aparte el constructor siempre inalizara la raiz en null. 

```java
public class Arbol {    
    // Atributos
    private Nodo raiz;
    // Metodo constructor
    public Arbol (){
        this.raiz = raiz;
    }
    public void setRaiz(Nodo raiz) {
        this.raiz = raiz;
    }
```

Como el arbol solo tiene conocimiento de su raiz, para agregar, leer, eliminar y distintas operaciones debemos hacer llamada de funciones recursivas.


## Funciones recursivas

### Agregar (ABB)

Este metodo sigue las reglas de los arboles binarios de busqueda (ABB), es decir, a la izquierda menores que el valor, a la derecha mayores. Teniendo esto en cuenta, tendremos dos funciones, la que asigna la raiz y llama la funcion recursiva, y la funcion recursiva como tal: 

```java
    //Funcion agregar
    public void agregar (char valor){
        Nodo newnodo = new Nodo(valor);
        //Si el arbol esta vacio, inserta la raiz
        if(this.raiz == null){
            this.raiz = newnodo;
        }
        else{
            //En caso de tener algun nodo, accede a la funcion recursiva
            agregar_recursivo(this.raiz, newnodo);
        }
        
    }

    // Funcion Recursiva
    public void agregar_recursivo(Nodo nodo, Nodo new_nodo){
        //Se verifica si es menor o mayor
        if (newnodo.getDato()<nodo.getDato()){
            //Es menor y no hay nada a la izquierda, se asigna ahi
            if (nodo.getIzquierdo()== null){
                nodo.setIzquierdo(new_nodo);
            }
            else{
                // Es menor pero ya habia algo a la izquierda, se repite el proceso
                agregar_recursivo(nodo.getIzquierdo(), new_nodo);
            }
        }else{
            if (nodo.getDerecho()== null){
                //Es mayor y no hay nada a la derecha, se asigna ahi
                nodo.setDerecho(new_nodo);
            }
            else{
                // Es mayor pero ya habia algo a la derecha, se repite el proceso
                agregar_recursivo(nodo.getDerecho(), newnodo);
            }
        }
    }
```
### Recorrido Preorden (RID)
```java
    // El nodo que va en este metodo siempre sera la Raiz
    public void preorden ( Nodo nodo){
    if (nodo == null){
    return;
    }
        //Obtenemos la raiz
        System.out.print(nodo.getDato()+"-");
        //Seguimos a la izquierda repitiendo el proceso
        preorden(nodo.getIzquierdo());
        //Tras recorrer la izquierda, repetimos el proceso en la derecha.
        preorden(nodo.getDerecho());
    }
 ```

### Recorrido Inorden (IRD)
```java
    public void inorden ( Nodo nodo){
        // Recorremos hasta llegar al ultimo nodo a la izquierda
        if (nodo == null){
        return;}
        inorden(nodo.getIzquierdo());
        System.out.print(nodo.getDato() + "-");
        
        inorden(nodo.getDerecho());
        }
```

### Recorrido Posorden (IDR)

```java
    public void posorden ( Nodo nodo){
        //Recorremos hasta el ultimo a la izquierda, luego derecha, ultimo raiz.
        if (nodo == null){return;}
        posorden(nodo.getIzquierdo());
        posorden(nodo.getDerecho());
        System.out.print(nodo.getDato() + "-");
}
```

### Obtener Peso

```java
    public int pesar(Nodo nodo) {
            //Caso base para cuando ya no siga nada
            if (nodo == null) {
                return 0;
            }
            return 1 + pesar(nodo.getIzquierdo()) + pesar(nodo.getDerecho());
        }
}
```