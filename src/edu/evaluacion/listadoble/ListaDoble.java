package edu.evaluacion.listadoble;

/**
 * Doubly linked list implementation using a unified Nodo class.
 * Stores Object values; ID-based operations work with objects implementing Identificable.
 */
public class ListaDoble {
    private Nodo cabeza;
    private Nodo cola;
    private int tamanio;

    public boolean estaVacia() {
        return tamanio == 0;
    }

    public int getTamanio() {
        return tamanio;
    }

    public void insertarInicio(Object dato) {
        Nodo nuevo = new Nodo(dato);
        if (estaVacia()) {
            cabeza = cola = nuevo;
        } else {
            nuevo.setSiguiente(cabeza);
            cabeza.setAnterior(nuevo);
            cabeza = nuevo;
        }
        tamanio++;
    }

    public void insertarFinal(Object dato) {
        Nodo nuevo = new Nodo(dato);
        if (estaVacia()) {
            cabeza = cola = nuevo;
        } else {
            cola.setSiguiente(nuevo);
            nuevo.setAnterior(cola);
            cola = nuevo;
        }
        tamanio++;
    }

    public Object eliminarInicio() {
        if (estaVacia()) return null;
        Object valor = cabeza.getDato();
        if (cabeza == cola) {
            cabeza = cola = null;
        } else {
            cabeza = cabeza.getSiguiente();
            if (cabeza != null) cabeza.setAnterior(null);
        }
        tamanio--;
        return valor;
    }

    public Object eliminarFinal() {
        if (estaVacia()) return null;
        Object valor = cola.getDato();
        if (cabeza == cola) {
            cabeza = cola = null;
        } else {
            cola = cola.getAnterior();
            if (cola != null) cola.setSiguiente(null);
        }
        tamanio--;
        return valor;
    }

    public boolean eliminarPorId(int id) {
        Nodo objetivo = buscarNodoPorId(id);
        if (objetivo == null) return false;

        if (objetivo == cabeza) {
            eliminarInicio();
            return true;
        }
        if (objetivo == cola) {
            eliminarFinal();
            return true;
        }
        Nodo prev = objetivo.getAnterior();
        Nodo next = objetivo.getSiguiente();
        if (prev != null) prev.setSiguiente(next);
        if (next != null) next.setAnterior(prev);
        tamanio--;
        return true;
    }

    public Nodo buscarNodoPorId(int id) {
        Nodo actual = cabeza;
        while (actual != null) {
            Integer valorId = extraerId(actual.getDato());
            if (valorId != null && valorId == id) {
                return actual;
            }
            actual = actual.getSiguiente();
        }
        return null;
    }

    public Object buscarPorId(int id) {
        Nodo n = buscarNodoPorId(id);
        return n == null ? null : n.getDato();
    }

    public boolean insertarDespuesDe(int idReferencia, Object nuevoDato) {
        Nodo ref = buscarNodoPorId(idReferencia);
        if (ref == null) return false;
        if (ref == cola) {
            insertarFinal(nuevoDato);
            return true;
        }
        Nodo nuevo = new Nodo(nuevoDato);
        Nodo siguiente = ref.getSiguiente();
        ref.setSiguiente(nuevo);
        nuevo.setAnterior(ref);
        nuevo.setSiguiente(siguiente);
        if (siguiente != null) siguiente.setAnterior(nuevo);
        tamanio++;
        return true;
    }

    public boolean insertarAntesDe(int idReferencia, Object nuevoDato) {
        Nodo ref = buscarNodoPorId(idReferencia);
        if (ref == null) return false;
        if (ref == cabeza) {
            insertarInicio(nuevoDato);
            return true;
        }
        Nodo nuevo = new Nodo(nuevoDato);
        Nodo anterior = ref.getAnterior();
        if (anterior != null) {
            anterior.setSiguiente(nuevo);
        }
        nuevo.setAnterior(anterior);
        nuevo.setSiguiente(ref);
        ref.setAnterior(nuevo);
        tamanio++;
        return true;
    }

    public void liberar() {
        // Help GC by breaking links
        Nodo actual = cabeza;
        while (actual != null) {
            Nodo siguiente = actual.getSiguiente();
            actual.setAnterior(null);
            actual.setSiguiente(null);
            actual = siguiente;
        }
        cabeza = cola = null;
        tamanio = 0;
    }

    public String imprimirDesdeCabeza() {
        if (estaVacia()) return "[lista vac?a]";
        StringBuilder sb = new StringBuilder();
        Nodo actual = cabeza;
        while (actual != null) {
            sb.append(formatearElemento(actual.getDato()));
            actual = actual.getSiguiente();
            if (actual != null) sb.append(" -> ");
        }
        return sb.toString();
    }

    public String imprimirDesdeCola() {
        if (estaVacia()) return "[lista vac?a]";
        StringBuilder sb = new StringBuilder();
        Nodo actual = cola;
        while (actual != null) {
            sb.append(formatearElemento(actual.getDato()));
            actual = actual.getAnterior();
            if (actual != null) sb.append(" <- ");
        }
        return sb.toString();
    }

    private Integer extraerId(Object dato) {
        if (dato instanceof Identificable) {
            return ((Identificable) dato).getId();
        }
        try {
            // Reflective fallback if an object has a getId() method
            java.lang.reflect.Method m = dato.getClass().getMethod("getId");
            Object r = m.invoke(dato);
            if (r instanceof Integer) return (Integer) r;
            if (r instanceof Number) return ((Number) r).intValue();
        } catch (Exception ignored) {
        }
        return null;
    }

    private String formatearElemento(Object dato) {
        Integer id = extraerId(dato);
        if (id != null) {
            return "[id=" + id + ", valor=" + dato + "]";
        }
        return String.valueOf(dato);
    }
}
