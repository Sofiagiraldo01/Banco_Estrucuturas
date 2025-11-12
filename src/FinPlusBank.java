import java.util.*;
import java.util.concurrent.ConcurrentSkipListSet;

// Clase principal
public class FinPlusBank {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GestorTransacciones<Transaccion<?>> gestor = new GestorTransacciones<>();

        System.out.println("🏦 Bienvenido al Sistema FinPlus Bank 🏦");
        System.out.println("-------------------------------------------------");

        boolean salir = false;
        while (!salir) {
            System.out.println("\nSeleccione una opción:");
            System.out.println("1  Insertar 100 transacciones automáticas");
            System.out.println("2  Insertar 5000 transacciones y medir tiempo");
            System.out.println("3️  Eliminar 500 transacciones aleatorias");
            System.out.println("4️  Simular flujo en tiempo real");
            System.out.println("5️  Insertar transacción manual");
            System.out.println("6️  Mostrar todas las transacciones");
            System.out.println("7️  Limpiar todas las transacciones");
            System.out.println("8️  Salir");

            int opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1 -> simularTransacciones(gestor);
                case 2 -> medirInsercionYBusqueda(gestor);
                case 3 -> eliminarTransaccionesAleatorias(gestor);
                case 4 -> simularFlujoTiempoReal(gestor);
                case 5 -> insertarManual(gestor, scanner);
                case 6 -> gestor.mostrarTransacciones();
                case 7 -> gestor.limpiar();
                case 8 -> salir = true;
                default -> System.out.println("❌ Opción inválida, intente de nuevo.");
            }
        }

        System.out.println("👋 Gracias por usar FinPlus Bank. ¡Hasta pronto!");
    }

    // Simulación de 100 transacciones
    public static void simularTransacciones(GestorTransacciones<Transaccion<?>> gestor) {
        Random random = new Random();
        long inicio = System.currentTimeMillis();
        String[] tipos = {"Depósito", "Retiro", "Transferencia"};
        for (int i = 0; i < 100; i++) {
            double monto = 100 + random.nextDouble() * 1000;
            String id = "T" + i;
            String tipo = tipos[random.nextInt(tipos.length)];
            switch (tipo) {
                case "Depósito" -> gestor.agregarTransaccion(new TransaccionDeposito(id, monto));
                case "Retiro" -> gestor.agregarTransaccion(new TransaccionRetiro(id, monto));
                case "Transferencia" -> gestor.agregarTransaccion(new TransaccionTransferencia(id, monto, "C" + random.nextInt(1000)));
            }
        }
        long fin = System.currentTimeMillis();
        System.out.println("Tiempo de inserción de 100 transacciones: " + (fin - inicio) + "ms");
        System.out.println(" 100 transacciones generadas correctamente.");
    }

    // Inserta 5000 transacciones y mide tiempo
    public static void medirInsercionYBusqueda(GestorTransacciones<Transaccion<?>> gestor) {
        Random random = new Random();
        long inicio = System.currentTimeMillis();
        for (int i = 0; i < 5000; i++) {
            gestor.agregarTransaccion(new TransaccionDeposito("TX" + i, random.nextDouble() * 1000));
        }
        long fin = System.currentTimeMillis();
        System.out.println(" Tiempo de inserción de 5000 transacciones: " + (fin - inicio) + " ms");
    }

    // Elimina 500 transacciones aleatorias
    public static void eliminarTransaccionesAleatorias(GestorTransacciones<Transaccion<?>> gestor) {
        List<Transaccion<?>> lista = new ArrayList<>(gestor.obtenerTransacciones());
        Random random = new Random();
        long inicio = System.currentTimeMillis();
        int eliminar = Math.min(500, lista.size());
        for (int i = 0; i < eliminar; i++) {
            gestor.eliminarTransaccion(lista.get(random.nextInt(lista.size())));
        }
        long fin = System.currentTimeMillis();
        System.out.println(" Tiempo de Eliminación de 500 transacciones aleatorias: " + (fin - inicio) + " ms");
        System.out.println(" Se eliminaron " + eliminar + " transacciones aleatorias.");
    }


    // Simula procesamiento cronológico
    public static void simularFlujoTiempoReal(GestorTransacciones<Transaccion<?>> gestor) {
        System.out.println(" Procesando transacciones en orden cronológico:");
        gestor.mostrarTransacciones();
    }

    // Inserta una transacción manual
    public static void insertarManual(GestorTransacciones<Transaccion<?>> gestor, Scanner scanner) {
        System.out.println("Ingrese tipo de transacción (1: Depósito, 2: Retiro, 3: Transferencia): ");
        int tipo = scanner.nextInt();
        System.out.println("Ingrese el monto: ");
        double monto = scanner.nextDouble();
        scanner.nextLine();
        String id = UUID.randomUUID().toString();

        switch (tipo) {
            case 1 -> gestor.agregarTransaccion(new TransaccionDeposito(id, monto));
            case 2 -> gestor.agregarTransaccion(new TransaccionRetiro(id, monto));
            case 3 -> {
                System.out.print("Ingrese número de cuenta destino: ");
                String cuentaDestino = scanner.nextLine();
                gestor.agregarTransaccion(new TransaccionTransferencia(id, monto, cuentaDestino));
            }
            default -> System.out.println("Tipo inválido.");
        }
    }
}
