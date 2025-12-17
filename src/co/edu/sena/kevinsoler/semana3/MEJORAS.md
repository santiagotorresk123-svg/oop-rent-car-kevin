# Mejoras - Semana 03

## Encapsulación Aplicada

### Clase: Cliente
- Atributos encapsulados: nombre, cédula, teléfono
- Validaciones agregadas: nombre no vacío, cédula con mínimo 6 caracteres, teléfono con 7-10 dígitos
- Métodos auxiliares privados para validar formato de teléfono

### Clase: Vehiculo
- Atributos encapsulados: placa, modelo, tarifaDiaria, disponible
- Validaciones agregadas: placa no vacía, modelo no vacío, tarifa positiva
- Método de negocio `calcularCosto(int dias)` con validación de días positivos

### Clase: Reserva
- Atributos encapsulados: cliente, vehículo, fechaReserva
- Validaciones agregadas: cliente y vehículo no nulos, fecha en formato `YYYY-MM-DD`
- Método `obtenerResumen()` para mostrar información clara de la reserva

### Clase: ContratoAlquiler
- Atributos encapsulados: númeroContrato, vehículo, cliente, díasAlquiler
- Validaciones agregadas: númeroContrato no vacío, cliente y vehículo no nulos, días positivos
- Método `calcularTotal()` con validación de días y uso de `Vehiculo.calcularCosto()`

### Clase: GestorReservas
- Atributo encapsulado: lista de reservas (`ArrayList<Reserva>`)
- Validaciones agregadas: reserva no nula al agregar
- Métodos para mostrar reservas y contar el total

---

## Constructores Sobrecargados

### Clase: Cliente
- Constructor completo con nombre, cédula y teléfono
- Constructor básico con nombre y cédula
- Constructor mínimo con solo nombre

### Clase: Vehiculo
- Constructor completo con placa, modelo, tarifa y disponibilidad
- Constructor básico con placa y modelo

### Clase: Reserva
- Constructor completo con cliente, vehículo y fecha

### Clase: ContratoAlquiler
- Constructor completo con número de contrato, vehículo, cliente y días

---

## Beneficios Logrados
- Mayor seguridad y control de datos gracias a la encapsulación
- Flexibilidad al crear objetos con diferentes constructores
- Validaciones que evitan datos inconsistentes o inválidos
- Código más profesional, mantenible y fácil de escalar
- Documentación clara de las mejoras realizadas