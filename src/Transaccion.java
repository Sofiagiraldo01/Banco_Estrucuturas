import java.util.*;
import java.util.concurrent.ConcurrentSkipListSet;

// Clase base genérica para transacciones
abstract class Transaccion<T> implements Comparable<Transaccion<T>> {
    private final String id;
    private final Date fecha;
    private final double monto;
    private final String tipo;

    public Transaccion(String id, double monto, String tipo) {
        this.id = id;
        this.fecha = new Date();
        this.monto = monto;
        this.tipo = tipo;
    }

    public String getId() {
        return id;
    }

    public Date getFecha() {
        return fecha;
    }

    public double getMonto() {
        return monto;
    }

    public String getTipo() {
        return tipo;
    }

    @Override
    public int compareTo(Transaccion<T> o) {
        int result = this.fecha.compareTo(o.fecha);
        if (result == 0) {
            return this.id.compareTo(o.id);
        }
        return result;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Transaccion<?> that)) return false;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    public abstract void procesar();
}

