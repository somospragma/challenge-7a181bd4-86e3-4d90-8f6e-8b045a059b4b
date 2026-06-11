# Gestión de Flujos Reactivos en Sistema de Pagos

En un sistema de procesamiento de pagos, múltiples fuentes emiten eventos de transacción (tarjeta, transferencia, e-wallet). El sistema debe manejar estos flujos de manera reactiva, asegurando la resiliencia, escalabilidad y confiabilidad. Los eventos incluyen detalles de la transacción (monto, moneda, ID de operación, canal de origen). El sistema debe validar cada evento (monto > 0, moneda válida), fusionar eventos de la misma operación desde diferentes canales, y asegurar la idempotencia del registro de la transacción por número de operación + canal. Los eventos no válidos o duplicados deben ser descartados sin afectar el procesamiento de eventos válidos.

## Informacion General

| Campo | Valor |
|-------|-------|
| **Tema** | Programación Reactiva |
| **Nivel** | junior-l1 |
| **Tipo** | practical |
| **Tiempo estimado** | 8 horas |

## Fases del Reto

### Fase 0: Configuración del Proyecto

**Objetivo:** Obtener el proyecto base funcional enviando el Código Base a un asistente de IA, que lo analizará, corregirá errores y generará un ZIP listo para usar.

**Tiempo estimado:** 15-30 minutos

**Instrucciones:**

- Asegúrate de tener instalado para ejecutar el proyecto: Un IDE o editor de código.
- Copia todo el contenido del campo **Código Base** de este reto — incluyendo el texto de instrucciones que aparece al inicio.
- Abre un asistente de IA (Claude en claude.ai, ChatGPT o Gemini — se recomienda Claude), pega el contenido copiado en el chat y envíalo.
- El asistente analizará los archivos, corregirá errores y generará un archivo ZIP descargable. Descárgalo y extráelo en la carpeta donde quieras trabajar.
- Verifica que el proyecto arranca sin errores.

**Entregable:** El proyecto compila/arranca sin errores.

<details>
<summary>Pistas de conocimiento</summary>

- Copia el Código Base completo incluyendo el texto de instrucciones al inicio — esas instrucciones le indican al asistente exactamente qué hacer con los archivos.
- Si el asistente no genera el ZIP automáticamente al terminar el análisis, escríbele: "genera el ZIP ahora".
- Si el proyecto tiene errores al arrancar, comparte el mensaje de error con el mismo asistente para que lo corrija.

</details>

### Fase 1: Validación y Filtrado de Eventos

**Objetivo:** Implementar la validación y filtrado de eventos de transacción entrantes.

**Tiempo estimado:** 2 horas

**Instrucciones:**

- Descartar eventos con monto <= 0 o moneda no válida.
- Asegurar que cada evento de transacción es único por número de operación + canal.

**Entregable:** Sistema que recibe eventos de transacción, valida y filtra eventos no válidos o duplicados.

<details>
<summary>Pistas de conocimiento</summary>

- Considera cómo manejar eventos en paralelo y asegurar consistencia.
- Piensa en cómo identificar y descartar duplicados de manera eficiente.

</details>

### Fase 2: Fusión de Eventos por Operación

**Objetivo:** Implementar la fusión de eventos de la misma operación provenientes de diferentes canales.

**Tiempo estimado:** 3 horas

**Instrucciones:**

- Agrupar eventos por número de operación.
- Asegurar que eventos de la misma operación se procesen juntos.

**Entregable:** Sistema que agrupa y fusiona eventos de la misma operación provenientes de diferentes canales.

<details>
<summary>Pistas de conocimiento</summary>

- Considera cómo manejar la latencia y asegurar que eventos de la misma operación se procesen en orden.
- Piensa en cómo asegurar que el sistema sea escalable y maneje múltiples fuentes de eventos.

</details>

### Fase 3: Registro Idempotente de Transacciones

**Objetivo:** Implementar el registro idempotente de transacciones en el sistema.

**Tiempo estimado:** 3 horas

**Instrucciones:**

- Asegurar que cada transacción se registre una sola vez por número de operación + canal.
- Manejar posibles fallos y reintentos de registro.

**Entregable:** Sistema que registra transacciones de manera idempotente, asegurando que cada transacción se registre una sola vez por número de operación + canal.

<details>
<summary>Pistas de conocimiento</summary>

- Considera cómo manejar reintentos de registro y asegurar que el sistema sea resiliente a fallos.
- Piensa en cómo asegurar que el registro de transacciones sea escalable y maneje múltiples fuentes de eventos.

</details>

## Dimensiones Evaluadas

- **queEs**: ¿Qué es la programación reactiva y cómo se aplica en el manejo de flujos de eventos?
- **paraQueSirve**: ¿Para qué sirve la validación y filtrado de eventos en un sistema de pagos?
- **comoSeUsa**: ¿Cómo se usa la fusión de eventos para manejar transacciones provenientes de múltiples canales?
- **erroresComunes**: ¿Cuáles son los errores comunes al implementar programación reactiva en un sistema de pagos?
- **queDecisionesImplica**: ¿Qué decisiones implica el registro idempotente de transacciones en un sistema reactivo?

## Criterios de Evaluacion

- Implementación de la validación y filtrado de eventos.
- Implementación de la fusión de eventos por operación.
- Implementación del registro idempotente de transacciones.

---

*Reto generado automaticamente por Challenge Generator - Pragma*
