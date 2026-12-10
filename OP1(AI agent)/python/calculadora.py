import ollama

def calculadora(a:float,b:float,operacion:str)-> float:
    """
    Realiza una operación matemática entre dos números.

    Args:
        a: Primer número.
        b: Segundo número.
        operacion: sumar, restar, multiplicar o dividir.
    """
    
    if operacion=="sumar":
        return a+b
    if operacion=="restar":
        return a-b
    
    if operacion=="multiplicar":
        return a*b
    if operacion=="dividir":
        return a/b
    else:
        raise ValueError("operacion incorrecta")
        


pregunta = "¿Cuánto es 1247 por 38?"

mensajes = [
    {"role": "user", "content": pregunta}
]

respuesta = ollama.chat(
    model="qwen3.5:4b",
    messages=mensajes,
    tools=[calculadora]
)

print(respuesta.message.tool_calls)

# Ejecutar la herramienta
resultado = calculadora(
    **respuesta.message.tool_calls[0].function.arguments
)

# Añadir la llamada de la herramienta al historial
mensajes.append(respuesta.message)

# Añadir el resultado de la herramienta
mensajes.append({
    "role": "tool",
    "tool_name": "calculadora",
    "content": str(resultado)
})

# Respuesta final con herramienta
respuesta_final = ollama.chat(
    model="qwen3.5:4b",
    messages=mensajes
)

# Respuesta sin herramienta
respuesta_sin = ollama.chat(
    model="qwen3.5:4b",
    messages=[
        {"role": "user", "content": pregunta}
    ]
)

# Comparar las respuestas
print("Con herramienta:", respuesta_final.message.content)


# CONCLUSIÓN:
# El modelo qwen3.5:4b ha obtenido el resultado correcto (47386)
# tanto con herramienta como sin herramienta.
#
# Con herramienta: el modelo ha llamado a la función calculadora
# con los parámetros correctos, y Python ha realizado la operación.
#
# Sin herramienta: el modelo ha calculado correctamente el resultado
# y ha explicado el procedimiento de la multiplicación.
#
# Aunque el enunciado indicaba que un modelo de 4B falla,
# en las dos pruebas realizadas no ha cometido errores de cálculo.
#
# Las herramientas externas permiten obtener resultados
# más fiables y verificables.