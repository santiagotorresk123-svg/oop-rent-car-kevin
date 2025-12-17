package co.edu.sena.kevinsoler.semana4;
public class Main {
    public static void main(String[] args) {
        // Array polimórfico
        Vehiculo[] vehiculos = new Vehiculo[3];

        vehiculos[0] = new Carro("ABC123", "Toyota Corolla", 120000, true, 4);
        vehiculos[1] = new Moto("XYZ789", "Yamaha FZ", 80000, true, 150);
        vehiculos[2] = new Carro("LMN456", "Mazda CX-5", 200000, false, 5);

        // Polimorfismo en acción
        for (Vehiculo v : vehiculos) {
            v.mostrarInfo();
            System.out.println("Costo por 3 días: $" + v.calcularCosto(3));
            System.out.println("---");
        }
    }
}