# Ejemplo de pruebas unitarias con JUnit 5

[![Java application](https://github.com/TestingCalidadUdec/ejemplo-junit-java/actions/workflows/maven.yml/badge.svg)](https://github.com/TestingCalidadUdec/ejemplo-junit-java/actions/workflows/maven.yml)

Proyecto **Maven** con pruebas **JUnit 5**, para el curso *Testing y Aseguramiento
de la Calidad de Software* (UdeC). Acompaña la clase 2, *Fundamentos de testing y
TDD*, y muestra la estructura estándar de un proyecto Java con pruebas.

Es el equivalente en Java de
[ejemplo-github-actions](https://github.com/TestingCalidadUdec/ejemplo-github-actions),
que hace lo mismo con Python y `pytest`. Comparar los dos repositorios ayuda a
separar lo que es propio de una herramienta de lo que es común a toda la
disciplina: el flujo de integración continua es casi idéntico, aunque cambien el
lenguaje, el gestor de dependencias y el ejecutor de pruebas.

## Estructura del proyecto

Maven impone una convención de directorios, y las herramientas del ecosistema la
dan por sentada:

```
pom.xml                      dependencias y configuración de la construcción
src/main/java/org/udec/      código de producción
src/test/java/org/udec/      pruebas, en el mismo paquete que la clase probada
target/                      todo lo generado, nunca se versiona
```

Que la prueba viva en el mismo paquete que la clase probada le da acceso a los
miembros con visibilidad de paquete, sin necesidad de relajar la visibilidad del
código de producción solo para poder probarlo.

## Qué contiene

| Paquete | Clase probada | Qué muestra la prueba |
|---|---|---|
| `expendedor` | `ExpendedorSimple` | `@BeforeEach` para preparar un estado limpio, `assertNotNull`, y dos excepciones de dominio verificadas con `assertThrows` |
| `racional` | `Racional` | Suma de fracciones, con el caso límite del denominador cero |
| `javadocex` | `MiCalculadora` | `assertEquals` con tolerancia, obligatoria al comparar `double`, y documentación Javadoc |

Diez pruebas en total, repartidas en tres clases.

## Ejecutar las pruebas localmente

```sh
mvn test          # compila y ejecuta las pruebas
mvn verify        # el ciclo completo hasta la verificación
mvn -Dtest=RacionalTest test    # una sola clase de prueba

mvn javadoc:javadoc             # genera la documentación en target/site/apidocs
```

Hace falta un JDK 17 o superior y Maven. Los reportes de Surefire quedan en
`target/surefire-reports/`, un `.txt` legible y un `.xml` por clase de prueba.

## Las anotaciones de JUnit 5

Las tres fases de una prueba (preparar, ejecutar, verificar) se declaran con
anotaciones, y `ExpendedorSimpleTest` las usa casi todas:

| Anotación | Cuándo se ejecuta |
|---|---|
| `@Test` | Marca un método como caso de prueba |
| `@BeforeEach` / `@AfterEach` | Antes o después de **cada** prueba |
| `@BeforeAll` / `@AfterAll` | Una sola vez, para toda la clase |
| `@DisplayName` | Nombre legible del caso en el reporte |

La distinción entre `All` y `Each` importa: lo que se comparte entre pruebas crea
dependencias entre ellas, y una prueba que solo pasa cuando otra corrió antes
deja de estar aislada.

## El workflow

El archivo `.github/workflows/maven.yml` está comentado paso a paso. Tres
detalles propios del mundo Java:

- **El JDK y el bytecode son cosas distintas.** El `pom.xml` compila para Java 12,
  una versión que ya no se distribuye como JDK. El flujo instala un JDK 17 y le
  pide a `javac` que genere bytecode 12.
- **`cache: maven`** guarda `~/.m2` entre ejecuciones. Sin eso, cada build vuelve
  a descargar JUnit y los plugins desde Maven Central.
- **`mvn verify`** recorre el ciclo de vida hasta la verificación, así que
  compila y prueba en un solo comando. Si alguna prueba falla, Maven devuelve un
  código distinto de cero y el job queda en rojo.

El paso final vuelca los reportes de Surefire en el resumen del job, con
`if: always()` para que aparezcan también cuando las pruebas fallan.

## La rama con el build en rojo

La rama [`defecto-racional`](../../tree/defecto-racional) y su
[*pull request*](../../pulls) contienen un defecto introducido a propósito en
`Racional.sumar`. El check aparece en rojo. **No la corrijan**: es material de
clase.

Sirve para practicar la lectura de un build fallido: abrir los *logs*, localizar
el paso que falló, y deducir el defecto desde el mensaje de la prueba antes de
abrir el código fuente.

## Ideas para experimentar

- Agregar **JaCoCo** al `pom.xml` y publicar el reporte de cobertura, como hace
  `pytest-cov` en el repositorio de Python.
- Convertir el job en una **matriz** (`strategy.matrix`) para compilar con JDK 17
  y 21 a la vez.
- Escribir una prueba **parametrizada** con `@ParameterizedTest` y `@ValueSource`,
  en lugar de repetir aserciones dentro de un mismo método.
- Probar `comprarBebida` con `eleccion = 3`, que hoy ninguna prueba cubre, y
  observar qué devuelve.

## Referencias

- [Documentación de JUnit 5](https://junit.org/junit5/docs/current/user-guide/)
- [Maven Surefire](https://maven.apache.org/surefire/maven-surefire-plugin/)
- [Entender GitHub Actions](https://docs.github.com/en/actions/get-started/understand-github-actions)
