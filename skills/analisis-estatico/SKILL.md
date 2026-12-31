---
name: analisis-estatico
description: Analiza código Java mediante reglas básicas de análisis estático para identificar problemas de calidad y malas prácticas.
---

# Análisis Estático

## Objetivo
Revisar código Java para detectar problemas de calidad sin necesidad de ejecutar el programa.

## Reglas de análisis

### 1. Detección de catch vacío
Identificar bloques catch que no contienen instrucciones.

### 2. Detección de variables con nombres poco descriptivos
Identificar declaraciones de variables de tipo int, double o String cuyo nombre tenga una sola letra.

### 3. Detección de código extenso
Identificar cuando el código recibido supera las 20 líneas.

## Criterios de implementación

- Revisar todas las líneas de código recibidas.
- Detectar cada uno de los tres tipos de problemas.
- Agregar mensajes claros y descriptivos a una lista de alertas.
- Evitar alertas duplicadas por un mismo hallazgo.
- Mantener el código sencillo y comprensible.
- No modificar archivos que no correspondan al objetivo.

## Contexto de la actividad

Archivo objetivo: src/AnalizadorCalidad.java

Método: analizar(String[] lineas)

Resultado esperado: una lista de cadenas con los hallazgos detectados.
