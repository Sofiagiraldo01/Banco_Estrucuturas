class TransaccionRetiro extends Transaccion<Double> {
    public TransaccionRetiro(String id, double monto) {
        super(id, monto, "Retiro");
    }

    @Override
    public void procesar() {
        System.out.println("Procesando retiro de $" + getMonto());
    }
}
