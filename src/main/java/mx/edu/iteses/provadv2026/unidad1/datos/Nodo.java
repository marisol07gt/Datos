/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package mx.edu.iteses.provadv2026.unidad1.datos;

/**
 *
 * @author M. Tovar
 */
public class Nodo {
    int dato;        // aqui almacenamos el valor del nodo
    Nodo siguiente;  // Referencia al siguiente nodo (puntero)
    
    // Constructor: O(1) se asigna en simple
    public Nodo(int dato) {
        this.dato = dato;
        this.siguiente = null;  // inicialmente no apunta a ningun nodo
    }
}

class ListaEnlazadaSimple {
    private Nodo cabeza;  // Referencia al primer nodo (puntero inicial)
    private Nodo cola;    // Referencia al ultimo nodo para insercion eficiente O(1)
    
    // Constructor: O(1) - inicializa referencias
    public ListaEnlazadaSimple() {
        this.cabeza = null;  // Lista vacia inicialmente
        this.cola = null;
    }
    
    //Insercion al inicio: O(1)  tiempo constante
    //Logica: Crear nuevo nodo y hacer que apunte a la cabeza actual
    public void insertarInicio(int dato) {
        Nodo nuevoNodo = new Nodo(dato);
        
        if (cabeza == null) {  // Lista vacia
            cabeza = nuevoNodo;
            cola = nuevoNodo;   // unico nodo es cabeza y cola
        } else {
            nuevoNodo.siguiente = cabeza;  // Nuevo nodo apunta a antigua cabeza
            cabeza = nuevoNodo;            // Actualizar referencia cabeza
        }
    }
    
    //Insercion al final: O(1)tiempo constante con referencia cola
    //Logica: Agregar despues del ultimo nodo actual
    public void insertarFinal(int dato) {
        Nodo nuevoNodo = new Nodo(dato);
        
        if (cabeza == null) {  // Lista vacia
            cabeza = nuevoNodo;
            cola = nuevoNodo;
        } else {
            cola.siguiente = nuevoNodo;  // ultimo nodo apunta al nuevo
            cola = nuevoNodo;            // Actualizar referencia cola
        }
    }
    
    //Eliminacion por valor: O(n) - busqueda lineal
    //Logica: Buscar nodo y ajustar referencias del nodo anterior
    public boolean eliminar(int dato) {
        if (cabeza == null) return false;  // Lista vacia
        
        // Caso especial: eliminar cabeza
        if (cabeza.dato == dato) {
            cabeza = cabeza.siguiente;
            if (cabeza == null) cola = null;  // Lista quedo vacia
            return true;
        }
        
        // Buscar nodo a eliminar
        Nodo actual = cabeza;
        while (actual.siguiente != null && actual.siguiente.dato != dato) {
            actual = actual.siguiente;
        }
        
        if (actual.siguiente != null) {
            // Nodo encontrado, ajustar referencias
            actual.siguiente = actual.siguiente.siguiente;
            
            // Actualizar cola si se elimino el ultimo
            if (actual.siguiente == null) {
                cola = actual;
            }
            return true;
        }
        return false;  // No encontrado
    }
    
    //Recorrido/Impresion: O(n) - visita cada nodo una vez
    //Logica: Iterar desde cabeza hasta encontrar null
    public void recorrer() {
        Nodo actual = cabeza;
        System.out.print("Lista: ");
        while (actual != null) {
            System.out.print(actual.dato + " -> ");
            actual = actual.siguiente;  // avanza al siguiente nodo
        }
        System.out.println("null");
    }
}

//Implementacion de Pila usando Lista Enlazada
//LIFO (Last In, First Out)
class Pila {
    private Nodo cima;  // Referencia al nodo superior (puntero de cima)
    
    // Constructor: O(1)
    public Pila() {
        this.cima = null;  // Pila vacia inicialmente
    }
    
    //Push: O(1) - insertar en cima
    //Logica: Similar a insercion al inicio en lista enlazada
    public void push(int dato) {
        Nodo nuevoNodo = new Nodo(dato);
        nuevoNodo.siguiente = cima;  // Nuevo nodo apunta a antigua cima
        cima = nuevoNodo;            // Actualizar cima
    }
    
    // Pop: O(1) - eliminar y retornar cima
    //Logica: Retirar nodo superior y actualizar referencia cima
    public Integer pop() {
        if (cima == null) {
            System.out.println("Pila vacia");
            return null;  // Indicador de pila vacia
        }
        
        int valor = cima.dato;      // Guardar valor a retornar
        cima = cima.siguiente;      // Mover cima al siguiente nodo
        return valor;
    }
    
    //Peek: O(1) - observar cima sin modificar
    //Logica: Retornar valor sin cambiar referencias
    public Integer peek() {
        if (cima == null) {
            System.out.println("Pila vacia");
            return null;
        }
        return cima.dato;  // Retornar valor sin modificar pila
    }
    
    // Mostrar estado de la pila: O(n)
    public void mostrar() {
        Nodo actual = cima;
        System.out.print("Pila (cima -> base): ");
        while (actual != null) {
            System.out.print(actual.dato + " ");
            actual = actual.siguiente;
        }
        System.out.println();
    }
}

//Implementacion de Cola usando Lista Enlazada
//FIFO (First In, First Out)
class Cola {
    private Nodo frente;  // Referencia al primer nodo (para dequeue)
    private Nodo finalCola;  // Referencia al ultimo nodo (para enqueue)
    
    // Constructor: O(1)
    public Cola() {
        this.frente = null;
        this.finalCola = null;
    }
    
    //Enqueue: O(1) - insertar al final
    //Logica: Similar a insercion al final en lista enlazada
    public void enqueue(int dato) {
        Nodo nuevoNodo = new Nodo(dato);
        
        if (frente == null) {  // Cola vacia
            frente = nuevoNodo;
            finalCola = nuevoNodo;
        } else {
            finalCola.siguiente = nuevoNodo;  // ultimo nodo apunta al nuevo
            finalCola = nuevoNodo;            // Actualizar final
        }
    }
    
    //Dequeue: O(1) - eliminar y retornar frente
    //Logica: Retirar primer nodo y actualizar referencia frente
    public Integer dequeue() {
        if (frente == null) {
            System.out.println("Cola vacia");
            return null;
        }
        
        int valor = frente.dato;      // Guardar valor a retornar
        frente = frente.siguiente;    // Mover frente al siguiente nodo
        
        // Si cola quedo vacia, actualizar finalCola
        if (frente == null) {
            finalCola = null;
        }
        
        return valor;
    }
    
    //Front: O(1) - observar frente sin modificar
    //Logica: Retornar valor sin cambiar referencias
    public Integer front() {
        if (frente == null) {
            System.out.println("Cola vacia");
            return null;
        }
        return frente.dato;  // Retornar valor sin modificar cola
    }
    
    // Mostrar estado de la cola: O(n)
    public void mostrar() {
        Nodo actual = frente;
        System.out.print("Cola (frente -> final): ");
        while (actual != null) {
            System.out.print(actual.dato + " ");
            actual = actual.siguiente;
        }
        System.out.println();
    }
}

// Clase principal para pruebas
// CAMBIO AQUI: Quitar 'public' de la clase Main
class Main {
    public static void main(String[] args) {
        System.out.println("PRUEBA LISTA ENLAZADA SIMPLE");
        ListaEnlazadaSimple lista = new ListaEnlazadaSimple();
        lista.insertarInicio(10);
        lista.insertarFinal(20);
        lista.insertarInicio(5);
        lista.recorrer();
        lista.eliminar(10);
        lista.recorrer();
        
        System.out.println("\nPRUEBA PILA ");
        Pila pila = new Pila();
        pila.push(1);
        pila.push(2);
        pila.push(3);
        pila.mostrar();
        System.out.println("Peek: " + pila.peek());
        System.out.println("Pop: " + pila.pop());
        pila.mostrar();
        
        System.out.println("\nPRUEBA COLA");
        Cola cola = new Cola();
        cola.enqueue(10);
        cola.enqueue(20);
        cola.enqueue(30);
        cola.mostrar();
        System.out.println("Front: " + cola.front());
        System.out.println("Dequeue: " + cola.dequeue());
        cola.mostrar();
    }
}