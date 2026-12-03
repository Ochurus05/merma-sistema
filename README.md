# Sistema de Registro y Control de Merma

**Proyecto:** merma-sistema  
**Aplicación de escritorio para la gestión de merma en McDonald's**

## 1. Descripción del proyecto

Este proyecto consiste en el desarrollo de una aplicación de escritorio en Java que permite registrar, gestionar y analizar la merma de productos dentro de una sucursal de McDonald's.

Su objetivo es facilitar el control de desperdicios, mejorar la captura de información y proporcionar reportes que apoyen la toma de decisiones en el área de producción.

## 2. Problema identificado

El registro de merma en la operación diaria puede presentar las siguientes problemáticas:

- Captura manual lenta.
- Errores humanos durante el registro.
- Falta de información organizada.
- Pérdida o inconsistencia de datos.
- Dificultad para consultar registros anteriores.

## 3. Solución propuesta

Se desarrolló una aplicación que permite:

- Gestionar el catálogo de productos.
- Registrar merma manualmente.
- Realizar registros automáticos mediante la funcionalidad disponible en la aplicación.
- Almacenar información en archivos CSV.
- Consultar el historial de registros.
- Generar reportes semanales y mensuales.

## 4. Arquitectura del sistema

La aplicación utiliza una arquitectura local de escritorio.

```text
       Usuario
          |
          v
   Interfaz Java Swing
          |
          v
    Lógica de negocio
          |
          v
   Gestión de registros
          |
          v
     Archivo CSV
     (mermas.csv)
```

La información se almacena localmente, sin necesidad de una base de datos externa.

## 5. Tabla de contenidos

1. Descripción del proyecto
2. Problema identificado
3. Solución propuesta
4. Arquitectura
5. Requerimientos
6. Instalación
7. Configuración
8. Uso del sistema
9. Pruebas automatizadas
10. Integración continua
11. Control de versiones
12. Contribución
13. Roadmap

## 6. Requerimientos

### Software

- Java JDK 17 o superior.
- Apache NetBeans IDE.
- Apache Maven.
- Git.

### Dependencias

- JUnit 5 para pruebas automatizadas.
- Librerías estándar de Java.

### Infraestructura

- No requiere servidor web.
- No requiere base de datos.
- Funciona localmente en una computadora.

## 7. Instalación

### 7.1 Clonar el repositorio

```bash
git clone https://github.com/Ochurus05/merma-sistema.git
```

Entrar a la carpeta:

```bash
cd merma-sistema
```

### 7.2 Abrir el proyecto

1. Abrir Apache NetBeans.
2. Seleccionar File → Open Project.
3. Buscar la carpeta `merma-sistema`.
4. Abrir el proyecto.

### 7.3 Compilar el proyecto

En NetBeans:

1. Hacer clic derecho sobre el proyecto.
2. Seleccionar Clean and Build.
3. Esperar a que aparezca BUILD SUCCESS.

### 7.4 Ejecutar la aplicación

1. Hacer clic derecho sobre el proyecto.
2. Seleccionar Run.

También puede ejecutarse desde la clase principal `sistema.Main`, configurada en Maven.

## 8. Configuración

El archivo de almacenamiento utilizado es:

```text
mermas.csv
```

La aplicación utiliza este archivo para conservar los registros de merma.

La lista de productos se administra mediante la funcionalidad correspondiente del sistema.

## 9. Uso del sistema

### Usuario final

1. Abrir la aplicación.
2. Acceder al menú de productos.
3. Seleccionar o integrar los productos necesarios.
4. Ingresar la cantidad de merma.
5. Registrar la merma.
6. Consultar el historial.
7. Revisar los reportes semanales y mensuales.

### Usuario administrador

- Revisar los registros almacenados.
- Consultar el archivo CSV.
- Revisar los reportes.
- Gestionar los productos disponibles.

## 10. Pruebas automatizadas

El proyecto utiliza JUnit 5 para validar condiciones básicas del registro de merma.

Se implementaron tres pruebas unitarias:

- Validar cantidades positivas.
- Rechazar cantidades negativas en la prueba unitaria.
- Rechazar cantidades iguales a cero en la prueba unitaria.

### Resultadosón de proyectos.
