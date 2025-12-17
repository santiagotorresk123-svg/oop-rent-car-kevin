# 🚗 Proyecto Final Integrador — Semana 09

## 📌 Información del estudiante
- **Nombre:** Santiago
- **Programa:** Desarrollo de Software
- **Dominio:** Sistema de alquiler de vehículos
- **Semana:** 09

---

## 📊 Descripción del sistema
Este proyecto implementa un sistema de gestión de reservas de vehículos. Sus principales funciones son:

- Registrar clientes y vehículos.
- Crear, buscar, listar, actualizar y eliminar reservas.
- Calcular tarifas según el tipo de vehículo y días de alquiler.
- Generar estadísticas de ventas.

El sistema aplica principios de **Programación Orientada a Objetos (POO)** y buenas prácticas de desarrollo.

---

## 🏗️ Arquitectura del proyecto
La organización de paquetes y clases es la siguiente:

src/ └── co/edu/sena/kevinsoler/semana9/ ├── modelo/ │ ├── Cliente.java │ ├── Vehiculo.java (abstracta) │ ├── Carro.java (subclase de Vehiculo) │ ├── Moto.java (subclase de Vehiculo) │ └── Reserva.java ├── servicio/ │ └── GestorReservas.java ├── excepciones/ │ ├── ReservaInvalidaException.java │ └── DisponibilidadException.java └── Main.java

---

## 📐 Diagrama UML
El diagrama refleja:
- **Herencia:** `Vehiculo` → `Carro`, `Moto`.
- **Asociaciones:** `Reserva` con `Cliente` y `Vehiculo`.
- **Servicio:** `GestorReservas` gestiona reservas.

👉 Inserta aquí la imagen UML (`docs/diagrama-clases.png`).

---

## ⚙️ Conceptos POO aplicados
- **Encapsulación:** atributos privados y validaciones en constructores.
- **Herencia:** `Vehiculo` como clase base; `Carro` y `Moto` especializan comportamiento.
- **Polimorfismo:** `calcularTarifa(dias)` se implementa distinto en cada tipo de vehículo.
- **Abstracción:** `Vehiculo` define interfaz común y oculta detalles.
- **Excepciones:** manejo de errores de reserva y disponibilidad con clases personalizadas.
- **Colecciones:** `HashMap` para acceso por código y `List` para listado ordenado.

---

## ▶️ Ejecución del sistema
1. **Compilar:**
   ```bash
   java -cp bin co.edu.sena.kevinsoler.semana9.Main

## 📸 Capturas de Pantalla

### Menú Principal
![Menú Principal](docs/menu-principal.png)

### Agregar Reserva
![Agregar Reserva](docs/agregar-reserva.png)

### Buscar Reserva
![Buscar Reserva](docs//buscar-reserva.png)


### Estadísticas
![Estadísticas](docs/estadisticas.png)

### Diagrama de Clases
![Diagrama de Clases](docs/diagrama-clases.png)
