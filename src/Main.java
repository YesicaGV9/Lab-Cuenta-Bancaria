public class Main {
    public static void main(String[] args) {

        CuentaBancaria ahorros = new CuentaAhorros("AH-001", "Ana Torres",
                2_000_000.0, 1.5, 500_000.0);

        CuentaBancaria corriente = new CuentaCorriente("CC-002", "Empresa XYZ S.A.S.",
                5_000_000.0, 8_000.0, 2_000_000.0);

        CuentaBancaria inversion = new CuentaInversion("INV-003", "Carlos Ríos",
                10_000_000.0, 12.5, 12, 150_000.0);

        CuentaBancaria[] cuentas = {ahorros, corriente, inversion};

        System.out.println("-------- DESCRIPCIÓN DE CUENTAS --------");
        for (CuentaBancaria c : cuentas) {
            System.out.println(c.describir());
        }

        System.out.println("\n-------- COMISIONES --------");
        for (CuentaBancaria c : cuentas) {
            System.out.printf("%-12s → comisión: $%.2f%n",
                    c.getClass().getSimpleName(), c.calcularComision());
        }

        System.out.println("\n------- RETIRO DE $500.000 --------");
        for (CuentaBancaria c : cuentas) {
            c.realizarRetiro(500_000.0);
            System.out.printf("%-12s → saldo resultante: $%.2f%n",
                    c.getClass().getSimpleName(), c.getSaldo());
        }
    }
}