![Duoc UC](https://www.duoc.cl/wp-content/uploads/2022/09/logo-0.png)
# 🧠 LlanquihueTourApp – Desarrollo Orientado a Objetos I

## 👤 Autor del proyecto
- **Nombre completo:** Elizabeth Pettersen
- **Sección:** 004A
- **Carrera:** Analista Programador Computacional
- **Sede:** Campus Online
  
---

## 📘 Descripción general del sistema
**LlanquihueTourApp** es un sistema en Java para **Llanquihue Tour**, una agencia de turismo de la Región de Los Lagos. El proyecto se desarrolla de forma incremental, semana a semana, y tiene un único punto de entrada: `ui/Main`, con un menú que ofrece las secciones **Personas** y **Servicios turísticos**.

- **Semana 5:** gestión de personas (empleados, guías y clientes) cargadas desde un archivo CSV, con validaciones, colecciones, búsquedas y filtros.
- **Semana 6:** jerarquía de clases para los servicios turísticos de la agencia, con herencia simple.
- **Semana 7:** polimorfismo y colecciones genéricas aplicados a los servicios turísticos.

---

## 🎯 Lo desarrollado en la semana 7
- `ServicioTuristico` pasó a ser una **clase abstracta**, con el método abstracto `mostrarInformacion()`. Un servicio turístico genérico no existe: siempre es una ruta, un paseo o una excursión.
- `RutaGastronomica`, `PaseoLacustre` y `ExcursionCultural` **sobrescriben** `mostrarInformacion()` con `@Override`, mostrando la información propia de cada tipo.
- `GestorServicios` guarda los servicios en una `List<ServicioTuristico>` con seis objetos de las tres subclases, y los recorre con un `for-each`. Al llamar a `mostrarInformacion()` desde una referencia de la superclase, Java ejecuta la versión de cada subclase (**polimorfismo**), sin usar `instanceof`.
- Los dos puntos de entrada anteriores se **unificaron en un solo `Main`** (`ui/Main`) con un menú principal.

---

## 🧱 Estructura general del proyecto

```plaintext
📁 data/
└── personas.csv                 # Datos de entrada de personas (UTF-8, separado por ;)
📁 src/cl/agencia/turismo/
├── data/       # GestorServicios (semanas 6 y 7), GestorPersonas y LectorCSV (semana 5)
├── model/      # Persona, Empleado, GuiaTuristico, Cliente, Direccion (semana 5)
│               # ServicioTuristico, RutaGastronomica, PaseoLacustre, ExcursionCultural (semanas 6 y 7)
├── ui/         # Main: único punto de entrada, con menú principal
└── util/       # Validador (semana 5)
```

### Clases de servicios turísticos

| Paquete | Clase | Rol |
|---|---|---|
| `model` | `ServicioTuristico` | Superclase abstracta: `nombre`, `duracionHoras` y `mostrarInformacion()` abstracto |
| `model` | `RutaGastronomica` | Hereda de `ServicioTuristico`; agrega `numeroDeParadas` |
| `model` | `PaseoLacustre` | Hereda de `ServicioTuristico`; agrega `tipoEmbarcacion` |
| `model` | `ExcursionCultural` | Hereda de `ServicioTuristico`; agrega `lugarHistorico` |
| `data` | `GestorServicios` | `List<ServicioTuristico>`, carga de servicios de prueba y recorrido polimórfico |

### Clases de personas

| Paquete | Clase | Rol |
|---|---|---|
| `model` | `Persona` | Clase base: rut, nombre, apellido, teléfono, email y `Direccion` |
| `model` | `Empleado`, `GuiaTuristico`, `Cliente` | Heredan de `Persona` con sus atributos propios |
| `model` | `Direccion` | Se usa por composición dentro de `Persona` |
| `data` | `LectorCSV` | Lee el CSV y crea los objetos, guardando los errores de las líneas inválidas |
| `data` | `GestorPersonas` | `ArrayList` de personas, con búsquedas y filtros |
| `util` | `Validador` | Validaciones reutilizables (correo y rut) |

### Menú del programa
1. **Personas:** listar, filtrar por tipo, filtrar por comuna, buscar por nombre y buscar por rut.
2. **Servicios turísticos:** muestra los seis servicios con `mostrarInformacion()`.
0. Salir

---

## ⚙️ Instrucciones para clonar, compilar y ejecutar el proyecto

1. Clona el repositorio desde GitHub:

```bash
git clone https://github.com/epettersenv-commits/Llanquihue-Tour-App-V4
```

2. Abre el proyecto en IntelliJ IDEA.

3. Verifica que `src` esté marcada como *Sources Root* y que la carpeta `data` con `personas.csv` esté en la raíz del proyecto.

4. Ejecuta `Main.java` del paquete `cl.agencia.turismo.ui`. El directorio de trabajo debe ser la raíz del proyecto.

---

**Repositorio GitHub:** https://github.com/epettersenv-commits/Llanquihue-Tour-App-V4
**Fecha de entrega:** [07/12/2026]

---

© Duoc UC | Escuela de Informática y Telecomunicaciones | Desarrollo Orientado a Objetos I
