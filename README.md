# 📊 Evaluación de Calidad de Software – TechSolutions S.A.

## 📌 Descripción
Este proyecto corresponde a un estudio de caso enfocado en la evaluación de la calidad de software aplicando estándares internacionales como ISO/IEC 25010.  
Se desarrollaron pruebas unitarias sobre el módulo **GestorCitas** con el objetivo de validar su funcionamiento, identificar defectos y proponer mejoras en la calidad del sistema.

---

## 🎯 Objetivo
Evaluar la calidad del módulo **GestorCitas** mediante la implementación de pruebas unitarias y análisis de código, detectando fallos y proponiendo acciones de mejora basadas en estándares de calidad de software.

---

## 🧩 Funcionalidades evaluadas

### 📅 GestorCitas
- Registro de citas médicas
- Validación de datos de entrada (paciente)
- Control de duplicidad de horarios
- Manejo de datos inválidos

---

## 🧪 Tecnologías utilizadas
- Java 17
- JUnit 5
- Maven
- IntelliJ IDEA

---

## 📂 Estructura del proyecto

    src
     ├── main
     │   └── java
     │       └── com.techsolutions
     │           └── GestorCitas.java
     └── test
         └── java
             └── com.techsolutions
                 └── GestorCitasTest.java

---

## ▶️ Ejecución de pruebas

Ejecutar desde la terminal:

    mvn clean test

O desde el IDE ejecutando la clase `GestorCitasTest`.

---

## ✅ Resultados
- ✔ 3 pruebas ejecutadas correctamente
- ✔ Validación de escenarios principales
- ✔ Identificación de errores en validación de datos

---

## ⚠️ Defectos encontrados
- Falta de validación del formato de hora
- Riesgo de entrada de datos inválidos
- Validación limitada en campos de entrada
- Posible inconsistencia en manejo de datos duplicados

---

## 🚀 Recomendaciones
- Implementar validación de formato de hora (Regex)
- Mejorar la sanitización de datos de entrada
- Aumentar la cobertura de pruebas unitarias
- Aplicar herramientas de análisis estático como Checkstyle
- Incluir pruebas de seguridad y rendimiento

---

## 👨‍💻 Autor
- **Estudiante:** Daniela Tobar Moreno
- **Estudio de caso:** Evaluación de Calidad de Software
- **Universidad:** UNIMINUTO
- **Curso:** Estándares y Métricas de Calidad de Software
- **Docente:** Jorge Luis Pincay Lozada  