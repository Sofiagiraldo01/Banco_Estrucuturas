class TransaccionTransferencia extends Transaccion<Double> {
    private final String cuentaDestino;

    public TransaccionTransferencia(String id, double monto, String cuentaDestino) {
        super(id, monto, "Transferencia");
        this.cuentaDestino = cuentaDestino;
    }

    @Override
    public void procesar() {
        System.out.println("Procesando transferencia de $" + getMonto() + " a cuenta " + cuentaDestino);
    }
}
