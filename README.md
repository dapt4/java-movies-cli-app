<div align="center">

# 🎬 Platzi Play

**Catálogo de películas y documentales en línea de comandos, hecho en Java puro**

Un proyecto que aplica los principios de la Programación Orientada a Objetos a un caso real:
gestionar el catálogo de una plataforma de streaming desde la terminal.

[![Java](https://img.shields.io/badge/Java-17%2B-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://openjdk.org/)
[![IntelliJ IDEA](https://img.shields.io/badge/IntelliJ_IDEA-000000?style=for-the-badge&logo=intellij-idea&logoColor=white)](https://www.jetbrains.com/idea/)
[![Zero Dependencies](https://img.shields.io/badge/dependencias-0-success?style=for-the-badge)](#-requisitos)
[![Platzi](https://img.shields.io/badge/Curso-Platzi-98CA3F?style=for-the-badge&logo=platzi&logoColor=white)](https://platzi.com/)

[Características](#-características) •
[Inicio rápido](#-inicio-rápido) •
[Uso](#-uso) •
[Arquitectura](#-arquitectura) •
[Persistencia](#-persistencia-de-datos) •
[Hoja de ruta](#-hoja-de-ruta)

</div>

---

## 📖 Descripción

**Platzi Play** es una aplicación de consola que simula el backend de una plataforma de streaming.
Permite añadir, buscar, filtrar, reproducir y eliminar contenido audiovisual (películas y
documentales). El catálogo se guarda en un fichero de texto plano, así que se mantiene entre
ejecuciones.

Nació como proyecto práctico del curso de **Programación Orientada a Objetos con Java** de Platzi.
Está pensado como referencia limpia y fácil de leer para conceptos como herencia, polimorfismo,
interfaces, enums, records, excepciones personalizadas, la API de Streams y la E/S de ficheros con NIO.

## ✨ Características

| | Funcionalidad | Descripción |
|---|---|---|
| ➕ | **Añadir contenido** | Registra películas o documentales con validación interactiva de cada dato |
| 📋 | **Listar catálogo** | Muestra un resumen (título, duración y género) de todo el contenido |
| 🔎 | **Buscar por título** | Búsqueda sin distinguir mayúsculas que devuelve la ficha técnica completa |
| 🎭 | **Filtrar por género** | Acción, Comedia, Drama, Animada, Ciencia Ficción y Terror |
| 🏷️ | **Filtrar por tipo** | Separa películas de documentales |
| ⭐ | **Ranking de populares** | Top N de contenidos ordenados por calificación |
| ▶️ | **Reproducir** | Simula la reproducción y lleva un contador de visualizaciones |
| 🗑️ | **Eliminar** | Quita contenido del catálogo en memoria |
| 📣 | **Promociones** | Al arrancar se anuncia automáticamente el contenido `Promocionable` |
| 💾 | **Persistencia** | Carga y guarda el catálogo en `contenido.txt` |

## 🚀 Inicio rápido

### Requisitos

- **JDK 17 o superior** (el proyecto de IntelliJ está configurado con JDK 21)
- Ninguna dependencia externa: solo la biblioteca estándar de Java

```bash
java -version   # debe mostrar 17 o superior
```

### Opción A: desde la terminal

```bash
# 1. Clonar el repositorio
git clone git@github.com:dapt4/java-movies-cli-app.git
cd java-movies-cli-app

# 2. Compilar
javac -d out $(find src -name "*.java")

# 3. Ejecutar (desde la raíz del proyecto)
java -cp out platzi.play.Main
```

> [!IMPORTANT]
> Ejecuta siempre la aplicación **desde la raíz del proyecto**. El fichero `contenido.txt`
> se resuelve con una ruta relativa al directorio de trabajo actual.

### Opción B: desde IntelliJ IDEA

1. `File → Open…` y selecciona la carpeta del proyecto.
2. Comprueba en `File → Project Structure → SDK` que haya un JDK 17+ configurado.
3. Abre [`Main.java`](src/platzi/play/Main.java) y pulsa ▶️ **Run**.

## 🕹️ Uso

Al iniciar, la aplicación carga el catálogo, muestra los minutos totales disponibles y las
promociones activas, y después presenta el menú principal:

```text
Platzi Play v: 1.0.0
Mas de 1624 minutos de contenido
Descubre el contenido promocional: la tierra narrado por: Diego Perozo ahora  en platzi play
Ingrese una de las siguientes opciones:
1. Agregar contenido
2. mostrar todo
3. buscar por titulo
4. Buscar por genero
5. Ver los 5 populares
6. Reproducir
7. Buscar por tipo
8. Eliminar
9. Salir
```

<details>
<summary><b>📺 Ejemplo de sesión</b></summary>

```text
Opcion elegida: 5
Indique la cantidad de elementos a visualizar
3
Interstellar con calificacion de: 5.0
Coco con calificacion de: 4.7
Titanic con calificacion de: 4.6

Opcion elegida: 6
Titulo del contenido a reproducir:
Interstellar
Interstellar ha sido reproducido 0 vez(es)
Reproduciendo la pelicula: Interstellar

Opcion elegida: 7
Que tipo de contenido desea:
 - PELICULA
 - DOCUMENTAL:
DOCUMENTAL
la tierra(2026) Genero: DRAMA Calificacion: 2.3/5
```

</details>

### Validación de entradas

La capa de entrada ([`ScannerUtils`](src/platzi/play/util/ScannerUtils.java)) es tolerante a errores:

- **Enteros**: vuelve a pedir el dato hasta recibir un número válido.
- **Decimales**: acepta tanto `4.5` como `4,5`.
- **Géneros**: lista las opciones disponibles y no distingue mayúsculas de minúsculas.
- **Calificaciones**: solo se guardan valores entre `0` y `5`.

## 🏛️ Arquitectura

### Estructura del proyecto

```text
java-poo-platzi/
├── contenido.txt                        # Catálogo persistido (base de datos en texto plano)
└── src/platzi/play/
    ├── Main.java                        # Punto de entrada y bucle del menú interactivo
    ├── MainStackHeap.java               # Ejemplo didáctico: referencias en Stack vs Heap
    ├── contenido/                       # 🎞️  Modelo de dominio
    │   ├── Contenido.java               #     Clase abstracta base
    │   ├── Pelicula.java                #     Contenido concreto
    │   ├── Documental.java              #     Contenido concreto + Promocionable
    │   ├── Promocionable.java           #     Interfaz de comportamiento
    │   ├── Genero.java                  #     Enum de géneros
    │   └── ResumenContenido.java        #     Record inmutable (DTO)
    ├── plataforma/                      # 🧠 Lógica de negocio
    │   ├── Plataforma.java              #     Gestión del catálogo y las visualizaciones
    │   └── Usuario.java                 #     Entidad de usuario
    ├── excepcion/                       # ⚠️  Errores de dominio
    │   └── PeliculaExistenteException.java
    └── util/                            # 🔧 Infraestructura
        ├── FileUtils.java               #     Lectura y escritura del catálogo
        └── ScannerUtils.java            #     Captura y validación de entradas
```

### Diagrama de clases

```mermaid
classDiagram
    direction LR

    class Contenido {
        <<abstract>>
        -String titulo
        -int duracion
        -Genero genero
        -double calificacion
        -LocalDate fechaEstreno
        +reproducir()* void
        +obtenerFichaTecnica() String
        +calificar(double) void
        +esPopular() boolean
    }

    class Pelicula {
        +reproducir() void
    }

    class Documental {
        -String narrador
        +reproducir() void
        +promocionar() String
    }

    class Promocionable {
        <<interface>>
        +promocionar() String
    }

    class Genero {
        <<enumeration>>
        ACCION
        COMEDIA
        DRAMA
        ANIMADA
        CIENCIA_FICCION
        TERROR
    }

    class ResumenContenido {
        <<record>>
        String titulo
        int duracion
        Genero genero
    }

    class Plataforma {
        -String nombre
        -List~Contenido~ contenido
        -Map~Contenido, Integer~ visualizaciones
        +agregar(Contenido) void
        +buscarPorTitulo(String) Contenido
        +buscarPorGenero(Genero) List~Contenido~
        +getPopulares(int) List~Contenido~
        +reproducir(Contenido) void
        +eliminar(Contenido) void
    }

    class Usuario {
        -String nombre
        -String email
        -LocalDateTime fechaRegistro
        +ver(Contenido) void
    }

    Contenido <|-- Pelicula
    Contenido <|-- Documental
    Promocionable <|.. Documental
    Contenido --> Genero
    Plataforma o-- "0..*" Contenido : agrega
    Plataforma ..> ResumenContenido : crea
    Plataforma ..> PeliculaExistenteException : lanza
    Usuario ..> Contenido : ve
```

### Conceptos de Java aplicados

| Concepto | Dónde se aplica |
|---|---|
| **Abstracción** | `Contenido` es abstracta y define el contrato `reproducir()` |
| **Herencia** | `Pelicula` y `Documental` extienden `Contenido` |
| **Polimorfismo** | Cada subtipo implementa `reproducir()` a su manera |
| **Interfaces** | `Promocionable` añade comportamiento sin acoplarse a la jerarquía |
| **Encapsulamiento** | Atributos privados con getters/setters; `calificar()` valida el rango |
| **Agregación** | `Plataforma` contiene una colección de `Contenido` |
| **Sobrecarga de constructores** | Encadenados con `this(...)` y `super(...)` |
| **Enums** | `Genero` restringe los valores válidos |
| **Records** (Java 16+) | `ResumenContenido` como DTO inmutable |
| **Excepciones personalizadas** | `PeliculaExistenteException` evita títulos duplicados |
| **Streams y method references** | Filtrado, ordenación y mapeo en `Plataforma` |
| **Switch expressions** (Java 14+) | Despacho del menú en `Main` |
| **Text blocks** (Java 15+) | Texto multilínea del menú |
| **NIO.2** | `Files` y `Paths` para la persistencia |
| **`java.time`** | `LocalDate` y `LocalDateTime` para las fechas |

## 💾 Persistencia de datos

El catálogo se guarda en [`contenido.txt`](contenido.txt), un fichero de texto plano
delimitado por `|`, con un registro por línea:

```text
TIPO|TITULO|DURACION|GENERO|CALIFICACION|FECHA_ESTRENO[|NARRADOR]
```

| Campo | Tipo | Ejemplo | Notas |
|---|---|---|---|
| `TIPO` | `PELICULA` \| `DOCUMENTAL` | `PELICULA` | Indica qué subclase instanciar |
| `TITULO` | Texto | `Interstellar` | No puede contener `\|` |
| `DURACION` | Entero (minutos) | `169` | |
| `GENERO` | Valor de `Genero` | `CIENCIA_FICCION` | |
| `CALIFICACION` | Decimal `0–5` | `5.0` | Si se deja vacío, vale `0.0` |
| `FECHA_ESTRENO` | ISO-8601 | `2014-11-07` | |
| `NARRADOR` | Texto | `Diego Perozo` | Solo en documentales |

**Ejemplo:**

```text
PELICULA|Interstellar|169|CIENCIA_FICCION|5.0|2014-11-07
DOCUMENTAL|la tierra|120|DRAMA|2.3|2026-12-27|Diego Perozo
```

Cada contenido nuevo se **añade al final** del fichero en cuanto se registra
(`StandardOpenOption.APPEND`), y el fichero se crea automáticamente si no existe.

## ⚠️ Limitaciones conocidas

Siendo un proyecto educativo, hay algunos comportamientos que conviene conocer:

- **Eliminar no se persiste**: el contenido borrado desaparece de la memoria pero sigue en
  `contenido.txt`, así que vuelve a aparecer al reiniciar.
- **Contador de reproducciones**: muestra el número de visualizaciones *anteriores* a la actual
  (la primera reproducción aparece como `0 vez(es)`). Además, se pierde al cerrar la aplicación.
- **Calificación fuera de rango**: un valor fuera de `0–5` se descarta sin avisar y el contenido
  se queda con `0.0`.
- **Fecha de estreno**: el contenido creado desde el menú toma la fecha actual como fecha de estreno.
- **Sin tests automatizados** ni herramienta de build (Maven/Gradle).

## 🗺️ Hoja de ruta

- [ ] Persistir la eliminación reescribiendo `contenido.txt`
- [ ] Pedir la fecha de estreno al añadir contenido
- [ ] Integrar `Usuario` en el flujo (perfiles e historial de reproducción)
- [ ] Migrar a **Maven** o **Gradle** y añadir tests con **JUnit 5**
- [ ] Usar `Optional<Contenido>` en `buscarPorTitulo` en lugar de devolver `null`
- [ ] Persistir las visualizaciones entre sesiones
- [ ] Añadir nuevos tipos de contenido (series, temporadas, episodios)

## 🤝 Contribuir

¡Las contribuciones son bienvenidas! Para proponer cambios:

1. Haz un *fork* del repositorio.
2. Crea una rama descriptiva: `git checkout -b feature/persistir-eliminacion`
3. Haz *commit* de tus cambios: `git commit -m "feat: persiste la eliminación de contenido"`
4. Sube la rama: `git push origin feature/persistir-eliminacion`
5. Abre un **Pull Request**.

## 👤 Autor

**dapt4**: [@dapt4](https://github.com/dapt4)

Proyecto desarrollado como parte de la formación en Java de [Platzi](https://platzi.com/).

---

<div align="center">

Si este proyecto te resultó útil, considera darle una ⭐ en GitHub.

</div>
