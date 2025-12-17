# Polimorfismo - Semana 05

## 1. Sobrecarga (Overloading)
- Métodos sobrecargados en `GestorVehiculos`:
    - `buscarVehiculo(String placa)`
    - `buscarVehiculo(String modelo, boolean porModelo)`
- Justificación: Permite buscar vehículos por diferentes criterios sin duplicar lógica.

---

## 2. Sobrescritura (Overriding)
- Métodos sobrescritos:
    - `mostrarInfo()` en `Carro` y `Moto`
    - `obtenerDescripcion()` en `Carro` y `Moto`

| Método              | Vehiculo (Padre)             | Carro (Subclase)                  | Moto (Subclase)                  |
|---------------------|------------------------------|-----------------------------------|----------------------------------|
| `mostrarInfo()`     | Muestra placa, modelo, tarifa| Añade número de puertas           | Añade cilindrada                 |
| `obtenerDescripcion()` | "Vehículo genérico"       | "Carro: modelo con puertas"       | "Moto: modelo de cilindrada cc"  |

---

## 3. Polimorfismo Dinámico
Ejemplo:
```java
for (Vehiculo v : listaVehiculos) {
    v.mostrarInfo();
    System.out.println(v.obtenerDescripcion());
}
