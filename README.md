# Implementación de un protocolo de comunicación en tiempo real

El equipo de mensajería de una empresa de fintech necesita implementar un protocolo de comunicación en tiempo real para mejorar la experiencia del usuario en la aplicación de chat. El protocolo debe ser una alternativa a REST, utilizando WebSocket para permitir comunicaciones bidireccionales y en tiempo real. El sistema debe manejar la conexión, el envío y la recepción de mensajes, así como la gestión de usuarios conectados.

## Informacion General

| Campo | Valor |
|-------|-------|
| **Tema** | Protocolos de comunicación no convencionales |
| **Nivel** | advanced-l1 |
| **Tipo** | practical |
| **Tiempo estimado** | 3-4 horas |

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

### Fase 1: Configuración del entorno y exploración del protocolo

**Objetivo:** Entender las ventajas de WebSocket sobre REST y configurar el entorno para comenzar la implementación.

**Tiempo estimado:** 1 hora

**Instrucciones:**

- Investiga las diferencias entre REST y WebSocket.
- Identifica las ventajas de utilizar WebSocket para comunicaciones en tiempo real.
- Configura un entorno de desarrollo para empezar a trabajar con WebSocket.

**Entregable:** Un informe breve que describa las ventajas de WebSocket y la configuración del entorno.

<details>
<summary>Pistas de conocimiento</summary>

- Piensa en cómo WebSocket mantiene una conexión persistente.
- Considera cómo WebSocket puede mejorar la latencia en comparación con REST.

</details>

### Fase 2: Implementación de la conexión WebSocket

**Objetivo:** Establecer una conexión WebSocket entre el cliente y el servidor.

**Tiempo estimado:** 1 hora

**Instrucciones:**

- Implementa la lógica para establecer una conexión WebSocket.
- Maneja la apertura y cierre de la conexión.
- Verifica que la conexión se establece correctamente.

**Entregable:** Una conexión WebSocket funcional entre el cliente y el servidor.

<details>
<summary>Pistas de conocimiento</summary>

- Recuerda que WebSocket mantiene una conexión persistente.
- Considera cómo manejar errores de conexión.

</details>

### Fase 3: Envío y recepción de mensajes

**Objetivo:** Implementar la lógica para enviar y recibir mensajes a través de la conexión WebSocket.

**Tiempo estimado:** 1 hora

**Instrucciones:**

- Implementa la lógica para enviar mensajes desde el cliente al servidor.
- Implementa la lógica para recibir mensajes en el cliente.
- Verifica que los mensajes se envían y reciben correctamente.

**Entregable:** Una implementación funcional para enviar y recibir mensajes a través de WebSocket.

<details>
<summary>Pistas de conocimiento</summary>

- Piensa en cómo serializar y deserializar los mensajes.
- Considera cómo manejar mensajes grandes o con formatos complejos.

</details>

## Dimensiones Evaluadas

- **queEs**: ¿Qué es WebSocket y cómo difiere de REST?
- **paraQueSirve**: ¿Por qué es útil utilizar WebSocket para comunicaciones en tiempo real?
- **comoSeUsa**: ¿Cómo se implementa una conexión WebSocket y se envían/reciben mensajes?
- **erroresComunes**: ¿Cuáles son los errores comunes al trabajar con WebSocket y cómo se manejan?

## Criterios de Evaluacion

- Explicación de las ventajas de WebSocket sobre REST.
- Configuración correcta del entorno de desarrollo.
- Establecimiento de una conexión WebSocket funcional.
- Implementación de la lógica para enviar y recibir mensajes.
- Manejo de errores de conexión y mensajes.

---

*Reto generado automaticamente por Challenge Generator - Pragma*
