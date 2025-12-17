# Análisis de Diseño - Semana 06: Alquiler de Vehículos

## 1. Identificación de Abstracciones
### Clase Abstracta: Vehiculo
- Representa el concepto general de vehículo.
- Tiene atributos comunes (placa, modelo, tarifa, disponibilidad).
- Métodos abstractos: `calcularCosto()` y `obtenerDescripcion()`.
- Método concreto: `mostrarInfo()`.

Jerarquía:
Vehiculo
├── Carro
├── Moto
└── Camion

## 2. Interfaces Implementadas
### Interface Reservable
Define la capacidad de reservar un vehículo.
- Implementada por Carro y Moto.

### Interface Calificable