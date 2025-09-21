package ec.uea.tareasemana14;

import java.util.Scanner;

// Clase para los nodos del árbol
// estructura básica del árbol binario 
class Nodo {
    int dato;                 // almacena el valor del nodo
    Nodo izquierdo, derecho;  // son los hijos del nodo

    Nodo(int valor) {        // constructor inicia el nodo con el valor dado de los hijos 
        dato = valor;
        izquierdo = derecho = null;
    }
}

// Clase del árbol binario , si este está vacío el árbol no tiene nodos 
class ArbolBinario {
    Nodo raiz;

    // Inserción de nodo
    void insertar(int valor) {
        raiz = insertarRec(raiz, valor);
    }
// función recursiva recorre el arbol y coloca el nodo de la forma correcta 
    private Nodo insertarRec(Nodo nodo, int valor) {
        if (nodo == null) return new Nodo(valor);
        if (valor < nodo.dato) nodo.izquierdo = insertarRec(nodo.izquierdo, valor);
        else if (valor > nodo.dato) nodo.derecho = insertarRec(nodo.derecho, valor);
        return nodo; // asegura que el enlace se mantenga correctamente 
    }

    // Recorridos permite que los nodos se los pueda ver en distintos órdenes
    void inOrden(Nodo nodo) {
        if (nodo != null) {
            inOrden(nodo.izquierdo);
            System.out.print(nodo.dato + " ");
            inOrden(nodo.derecho);
        }
    }
//primero recorre el hijo izquierdo, imprime el nodo luego recorre el hijo derecho 
    //los valores se imprimen de mayor a menor
    
    
    void preOrden(Nodo nodo) {
        if (nodo != null) {
            System.out.print(nodo.dato + " ");
            preOrden(nodo.izquierdo);
            preOrden(nodo.derecho);
        }
    }
// imprime el nodo, luego recorre de izquierda a derecha
    //copia el árbol y guarda la estructura
    
    void postOrden(Nodo nodo) {
        if (nodo != null) {
            postOrden(nodo.izquierdo);
            postOrden(nodo.derecho);
            System.out.print(nodo.dato + " ");
        }
    }
//Recorre primeo los hijos luego imprime el nodo,util para eliminar arboles 
    
    
    
    // Búsqueda
    boolean buscar(int valor) {    //funcion para buscar un valor 
        return buscarRec(raiz, valor);
    }

    private boolean buscarRec(Nodo nodo, int valor) { //recirsiva compara el valor del nodo decide sis ir derecha o izquierda
        if (nodo == null) return false;
        if (valor == nodo.dato) return true;
        return valor < nodo.dato ? buscarRec(nodo.izquierdo, valor) : buscarRec(nodo.derecho, valor);
    }
}

// Clase principal
public class TareaSemana14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);  //lee la opcion del ususario y los valores de los nodos 
        ArbolBinario arbol = new ArbolBinario(); // crea un arbol vacio 
        int opcion, valor;
// mustra las opciones al usuaario 
        do {
            System.out.println("\n--- Menu Arbol Binario ---");
            System.out.println("1. Insertar nodo");
            System.out.println("2. Recorrido Inorden");
            System.out.println("3. Recorrido Preorden");
            System.out.println("4. Recorrido Postorden");
            System.out.println("5. Buscar elemento");
            System.out.println("6. Salir");
            System.out.print("Ingrese opcion: ");
            opcion = sc.nextInt();
            
            
//luego de la opcion del usuario, inserta muestra un recorrido o busca un valor
            switch (opcion) {
                case 1:
                    System.out.print("Ingrese valor a insertar: ");
                    valor = sc.nextInt();
                    arbol.insertar(valor);
                    System.out.println("Nodo insertado.");
                    break;
                case 2:
                    System.out.print("Inorden: ");
                    arbol.inOrden(arbol.raiz);
                    System.out.println();
                    break;
                case 3:
                    System.out.print("Preorden: ");
                    arbol.preOrden(arbol.raiz);
                    System.out.println();
                    break;
                case 4:
                    System.out.print("Postorden: ");
                    arbol.postOrden(arbol.raiz);
                    System.out.println();
                    break;
                case 5:
                    System.out.print("Ingrese valor a buscar: ");
                    valor = sc.nextInt();
                    System.out.println(arbol.buscar(valor) ? "Elemento encontrado." : "Elemento no encontrado.");
                    break;
                case 6:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opcion invalida.");
            }
        } while (opcion != 6);//hasta que el usuario decida salir mantiene el menu activo
        sc.close();// cierra el scanner y libera recurso 
    }
}
