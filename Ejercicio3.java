// Ejercicio 3: Sistema de Pagos

abstract class Pago {
    protected double monto;

    public Pago(double monto) {
        this.monto = monto;
    }

    public abstract void procesarPago();
}

class PagoTarjeta extends Pago {
    private String numeroTarjeta;

    public PagoTarjeta(double monto, String numeroTarjeta) {
        super(monto);
        this.numeroTarjeta = numeroTarjeta;
    }

    @Override
    public void procesarPago() {
        System.out.println("Procesando pago de Q" + monto + " con tarjeta terminada en "
            + numeroTarjeta.substring(numeroTarjeta.length() - 4));
    }
}

class PagoEfectivo extends Pago {
    private double montoRecibido;

    public PagoEfectivo(double monto, double montoRecibido) {
        super(monto);
        this.montoRecibido = montoRecibido;
    }

    @Override
    public void procesarPago() {
        double cambio = montoRecibido - monto;
        System.out.println("Procesando pago de Q" + monto + " en efectivo. Cambio: Q" + cambio);
    }
}

public class Ejercicio3 {
    public static void main(String[] args) {
        Pago[] pagos = {
            new PagoTarjeta(150.50, "4111222233334444"),
            new PagoEfectivo(75.00, 100.00)
        };

        for (Pago pago : pagos) {
            pago.procesarPago();
        }
    }
}
