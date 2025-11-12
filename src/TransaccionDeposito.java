class TransaccionDeposito extends Transaccion<Double> {
    public TransaccionDeposito(String id, double monto) {
        super(id, monto, "Depósito");
    }

    @Override
    public void procesar() {
        System.out.println("Procesando depósito de $" + getMonto());
    }
}
