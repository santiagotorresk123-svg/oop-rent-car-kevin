# Jerarquía de Clases - Semana 04

## Diagrama
      Vehiculo
         |
    +----+----+
    |         |
    Carro     Moto

## Justificación
Se eligió la jerarquía de vehículos porque refleja un caso real en el dominio:
- Todos los vehículos comparten atributos básicos (placa, modelo, tarifa diaria, disponibilidad).
- Dependiendo del tipo de vehículo, se agregan atributos específicos (puertas en Carro, cilindrada en Moto).

## Atributos Heredados
- placa (String)
- modelo (String)
- tarifaDiaria (double)
- disponible (boolean)

## Métodos Sobrescritos
- mostrarInfo():
    - En **Carro** se agrega el número de puertas.
    - En **Moto** se agrega la cilindrada.