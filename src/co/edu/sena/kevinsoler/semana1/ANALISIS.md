# ANALISIS.md

## Objeto Principal: Vehiculo
- Representa los autos disponibles para alquiler.
- Atributos: placa, modelo, tarifaDiaria, disponible.
- Métodos: mostrarInfo(), calcularCosto(), cambiarDisponibilidad().

## Objeto Secundario: Cliente
- Representa al usuario que alquila un vehículo.
- Atributos: nombre, cédula, teléfono.
- Métodos: mostrarDatos().

## Relación
- Un cliente puede alquilar uno o varios vehículos.
- El vehículo tiene un estado de disponibilidad que cambia según el alquiler.

## Justificación
Elegí estos objetos porque son esenciales en el proceso de alquiler. El vehículo es el recurso principal y el cliente es quien lo solicita. Ambos interactúan en el flujo de negocio de Autos en Movimiento.

## Reflexión
Este ejercicio me ayudó a entender cómo modelar objetos del mundo real en código Java, aplicando atributos y métodos de forma coherente con el dominio.