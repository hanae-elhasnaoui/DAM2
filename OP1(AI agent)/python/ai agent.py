import ollama
import time
from rich.console import Console
from rich.markdown import Markdown

console = Console()
modelo = "gemma4:e2b"


# Función para ejecutar un agente y medir su tiempo
def ejecutar_agente(prompt, contenido):
    inicio = time.perf_counter()

    respuesta = ollama.chat(
        model=modelo,
        messages=[
            {"role": "system", "content": prompt},
            {"role": "user", "content": contenido}
        ]
    )

    tiempo = time.perf_counter() - inicio

    return respuesta["message"]["content"], tiempo


# Prompts de los agentes
prompt_redactor = """
Eres un redactor especializado en informática.
Escribe un párrafo claro y preciso sobre el tema indicado.
"""

prompt_corrector = """
Eres un corrector especializado en informática.
Corrige los errores gramaticales, técnicos y de estilo.
Devuelve únicamente el párrafo corregido.
"""

prompt_juez = """
Eres un juez especializado en informática.
Evalúa la claridad, precisión técnica y gramática.
Puntúa cada criterio del 1 al 10 y justifica tu valoración.
"""

tema = "La inteligencia artificial en la programación"


# CADENA DE TRES AGENTES
inicio_total = time.perf_counter()

# Agente 1: Redactor
console.print(Markdown("## REDACTOR"))

texto, t1 = ejecutar_agente(prompt_redactor, tema)

console.print(Markdown(texto))
console.print(f"Tiempo: {t1:.2f} segundos")


# Agente 2: Corrector
console.print(Markdown("## CORRECTOR"))

corregido, t2 = ejecutar_agente(prompt_corrector, texto)

console.print(Markdown(corregido))
console.print(f"Tiempo: {t2:.2f} segundos")


# Agente 3: Juez
console.print(Markdown("## JUEZ"))

evaluacion, t3 = ejecutar_agente(prompt_juez, corregido)

console.print(Markdown(evaluacion))
console.print(f"Tiempo: {t3:.2f} segundos")


# Tiempo total de los agentes
total = t1 + t2 + t3

console.print(Markdown(f"**Tiempo total: {total:.2f} segundos**"))


# COMPARACIÓN CON UN SOLO AGENTE

prompt_unico = """
Eres un experto en informática.
Redacta un párrafo sobre el tema indicado.
Revisa su gramática, claridad y precisión técnica.
Devuelve el párrafo final.
"""

console.print(Markdown("## AGENTE ÚNICO"))

resultado_unico, t4 = ejecutar_agente(prompt_unico, tema)

console.print(Markdown(resultado_unico))
console.print(f"Tiempo: {t4:.2f} segundos")


# Evaluación del agente único
console.print(Markdown("## EVALUACIÓN DEL AGENTE ÚNICO"))

evaluacion_unica, t5 = ejecutar_agente(
    prompt_juez, resultado_unico
)

console.print(Markdown(evaluacion_unica))
console.print(f"Tiempo: {t5:.2f} segundos")


# Comparación de tiempos
console.print(Markdown(f"""
## COMPARACIÓN DE TIEMPOS

| Agente | Tiempo |
|---|---:|
| Redactor | {t1:.2f} s |
| Corrector | {t2:.2f} s |
| Juez | {t3:.2f} s |
| **Total tres agentes** | **{total:.2f} s** |
| Agente único | {t4:.2f} s |
| Agente único + evaluación | {t4 + t5:.2f} s |
"""))

# Después de realizar la prueba, he comprobado que utilizar tres agentes no compensa para esta tarea.

# La cadena de tres agentes ha tardado 24,76 segundos, mientras que el agente único, incluyendo su evaluación, ha tardado 14,11 segundos. Esto supone un ahorro de 10,65 segundos, aproximadamente un 43 % del tiempo total.

# Además, la calidad de ambos resultados ha sido similar, sin observar una mejora significativa al utilizar tres agentes.

# Por tanto, para una tarea sencilla como redactar un párrafo sobre informática, considero que es más eficiente utilizar un único agente. Sin embargo, para tareas más complejas, la especialización de varios agentes podría resultar beneficiosa.