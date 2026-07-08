# Proyecto E2E - SauceDemo

## Descripción

Este proyecto implementa una estrategia de automatización End-to-End (E2E) sobre la aplicación **SauceDemo** utilizando dos frameworks de automatización diferentes:

- **Serenity BDD + Java + Screenplay**
- **Playwright + Python + Behave (BDD)**

El objetivo es demostrar la implementación de pruebas automatizadas bajo buenas prácticas de desarrollo, reutilización de código, arquitectura Screenplay, integración continua mediante Jenkins y generación automática de reportes.

Sitio bajo prueba:

https://www.saucedemo.com/

---

# Objetivos

Este proyecto tiene como propósito:

- Automatizar flujos funcionales de la aplicación SauceDemo.
- Implementar escenarios utilizando BDD (Behavior Driven Development).
- Aplicar el patrón de diseño Screenplay.
- Generar evidencias automáticas de ejecución.
- Integrar la ejecución de pruebas mediante Jenkins.
- Mantener una estructura limpia, reutilizable y escalable.

---

# Tecnologías utilizadas

## Serenity BDD

- Java JDK 17
- Maven 3.x
- Serenity BDD 4.x
- Screenplay Pattern
- Selenium WebDriver
- Cucumber
- JUnit

## Playwright

- Python 3.11
- Playwright
- Behave
- Behave HTML Formatter

## Integración Continua

- Jenkins
- Pipeline
- HTML Publisher
- Git

---

# Estructura del proyecto

```
saucedemo-e2e
│
├── Jenkinsfile
├── README.md
│
├── serenity-java
│   ├── pom.xml
│   ├── serenity.properties
│   ├── src
│   └── target
│
└── playwright-python
    ├── features
    ├── reports
    ├── requirements.txt
    ├── behave.ini
    └── venv
```

---

# Escenarios automatizados

## Serenity BDD

### Escenario 1

Comprar un producto exitosamente.

Flujo:

- Abrir SauceDemo.
- Iniciar sesión.
- Agregar producto al carrito.
- Completar Checkout.
- Validar mensaje de compra exitosa.

---

### Escenario 2

Validar el precio de un producto en el carrito.

Flujo:

- Abrir SauceDemo.
- Iniciar sesión.
- Agregar producto al carrito.
- Validar precio mostrado.

---

## Playwright

### Escenario 3

Login con usuario bloqueado.

Flujo:

- Abrir SauceDemo.
- Intentar iniciar sesión con un usuario bloqueado.
- Validar mensaje de error.

---

### Escenario 4

Ordenamiento de productos por precio.

Flujo:

- Abrir SauceDemo.
- Iniciar sesión.
- Ordenar productos por precio de menor a mayor.
- Validar el orden correcto.

---

# Requisitos del entorno

Instalar previamente:

- Git
- Java JDK 17
- Maven
- Python 3.11
- Playwright
- Jenkins
- Google Chrome / Chromium
- Visual Studio Code (recomendado)

---

# Instalación

## Clonar el repositorio

```bash
git clone https://github.com/USUARIO/saucedemo-e2e.git
```

Ingresar al proyecto

```bash
cd saucedemo-e2e
```

---

# Configuración Serenity

Ingresar al proyecto

```bash
cd serenity-java
```

Compilar

```bash
mvn clean install
```

Ejecutar pruebas

```bash
mvn clean verify
```

Reporte generado

```
target/site/serenity/index.html
```

---

# Configuración Playwright

Ingresar al proyecto

```bash
cd playwright-python
```

Crear entorno virtual

Windows

```bash
py -3.11 -m venv venv
```

Activar entorno virtual

PowerShell

```bash
.\venv\Scripts\Activate.ps1
```

CMD

```bash
venv\Scripts\activate
```

Instalar dependencias

```bash
pip install -r requirements.txt
```

Instalar navegadores

```bash
playwright install
```

Ejecutar pruebas

```bash
behave
```

Generar reporte HTML

```bash
behave -f behave_html_formatter:HTMLFormatter -o reports/playwright-report.html
```

Reporte generado

```
reports/playwright-report.html
```

---

# Ejecución Headless

```powershell
$env:HEADLESS="true"
behave
```

---

# Ejecución Headed

```powershell
$env:HEADLESS="false"
behave
```

---

# Jenkins

El proyecto contiene un archivo:

```
Jenkinsfile
```

El pipeline ejecuta automáticamente:

## Stage 1

Checkout del repositorio.

## Stage 2

Ejecución de Serenity BDD.

Comando:

```bash
mvn clean verify
```

Publica automáticamente:

- Reporte Serenity
- Evidencias de ejecución

## Stage 3

Ejecución de Playwright.

Comandos:

```bash
pip install -r requirements.txt
playwright install
behave
```

Publica automáticamente:

- Reporte HTML
- Screenshots (en caso de fallo)

---

# Reportes

## Serenity

```
target/site/serenity/index.html
```

Incluye:

- Escenarios ejecutados.
- Resultado de cada paso.
- Evidencias.
- Estadísticas.

---

## Playwright

```
reports/playwright-report.html
```

Incluye:

- Escenarios ejecutados.
- Resultado de cada prueba.
- Tiempo de ejecución.

---

# Capturas de pantalla

Playwright captura automáticamente una imagen cuando un escenario falla.

Ubicación:

```
reports/screenshots
```

---

# Buenas prácticas implementadas

- Arquitectura Screenplay.
- Principio de reutilización.
- Separación entre Features y Step Definitions.
- Locators robustos mediante atributos `data-test`.
- Uso de BDD con Gherkin.
- Integración Continua con Jenkins.
- Generación automática de reportes.
- Código reutilizable y mantenible.

---

# Autor

Proyecto desarrollado como parte del **Reto 2 – Estrategia de Automatización End-to-End (E2E)** utilizando Serenity BDD y Playwright.

---

# Licencia

Proyecto desarrollado únicamente con fines académicos y de aprendizaje.