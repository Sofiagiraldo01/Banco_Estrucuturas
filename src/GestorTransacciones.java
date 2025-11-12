import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentSkipListSet;

class GestorTransacciones<T extends Transaccion<?>> {
    private final Set<T> transacciones = new ConcurrentSkipListSet<>();

    public void agregarTransaccion(T transaccion) {
        if (transacciones.add(transaccion)) {
            transaccion.procesar();
        } else {
            System.out.println("⚠️ Transacción duplicada: " + transaccion.getId());
        }
    }

    public void eliminarTransaccion(T transaccion) {
        transacciones.remove(transaccion);
    }

    public void mostrarTransacciones() {
        transacciones.forEach(t -> System.out.println(t.getTipo() + " | " + t.getMonto() + " | " + t.getFecha()));
    }

    public int contar() {
        return transacciones.size();
    }

    public void limpiar() {
        transacciones.clear();
    }

    public Set<T> obtenerTransacciones() {
        return new HashSet<>(transacciones);
    }

}