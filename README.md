# Proyecto: Veterinaria - Gestión de Animales

Este es un proyecto en Java que simula la gestión de animales en una veterinaria, permitiendo registrar perros y gatos, consultar su información y calcular dosis de medicamentos según su peso.

## Tecnologías Utilizadas
- Java
- Git y GitHub para control de versiones

## Estructura del Repositorio
- **main**: Rama principal, vacía según lo requerido.
- **develop**: Contiene el código base, README y licencia.

## Estructura del Código
- `entities`: Clase abstracta `AnimalEntity`, concretas (`PerroEntity`, `GatoEntity`) e interfaces (`ConsultarInterface`, `RegistrarInterface`, `CuidadosInterface`).
- `repositories`: `PerroRepository`, `GatoRepository`.
- `services`: `PerroService`, `GatoService`.
- `Main.java`: Punto de entrada.

## Ejecución
Compilar:
```bash
find src -name "*.java" -print | xargs javac -d out

