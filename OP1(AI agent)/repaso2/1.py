import time
import ollama



def llamarOllamaSinStream(model,pregunta,think):
    inicio=time.time()
    respuesta=ollama.chat(
        model=model,
        think=think,
        stream=False,
        messages=[
            {
                'role':'user',
                'content':pregunta
            }
        ]
    )
    if think:
            print("\n--- RESPUESTA CON THINKING ---")
            print("Pensamiento:")
            print(respuesta['message']['thinking'])
    else:
            print("\n--- RESPUESTA SIN THINKING ---")
    
    
    print("Respuesta:")
    print(respuesta['message']['content'])
    
    tiempofinal=time.time()-inicio
    return  tiempofinal

def llamarOllamaSinStream(model,pregunta,think):
    inicio=time.time()
    respuesta=ollama.chat(
        model=model,
        think=think,
        stream=False,
        messages=[
            {
                'role':'user',
                'content':pregunta
            }
        ]
    )
    if think:
            print("\n--- RESPUESTA CON THINKING ---")
            print("Pensamiento:")
            print(respuesta['message']['thinking'])
    else:
            print("\n--- RESPUESTA SIN THINKING ---")
    
    
    print("Respuesta:")
    print(respuesta['message']['content'])
    
    tiempofinal=time.time()-inicio
    return  tiempofinal

def llamarOllamaConStream(model, pregunta, think):
    inicio = time.time()
    primerToken = None

    respuesta = ollama.chat(
        model=model,
        think=think,
        stream=True,
        messages=[
            {
                'role': 'user',
                'content': pregunta
            }
        ]
    )

    if think:
        print("\n--- RESPUESTA CON THINKING ---")
    else:
        print("\n--- RESPUESTA SIN THINKING ---")

    for parte in respuesta:
        pensamiento = parte['message'].get('thinking') or ""
        contenido = parte['message'].get('content') or ""

        if primerToken is None and (pensamiento or contenido):
            primerToken = time.time() - inicio

        if think:
            print(pensamiento, end="", flush=True)

        print(contenido, end="", flush=True)

    tiempofinal = time.time() - inicio

    print(f"\nTiempo primer token: {primerToken:.1f} segundos")
    print(f"Tiempo total: {tiempofinal:.1f} segundos")

    return tiempofinal

def resultado(t1, t2):
    tmax=0;
    tmin=0;
    if(t1>t2):
        tmax=t1
        tmin=t2
    else:
        tmax=t2
        tmin=t1

    veces=tmax/tmin
    por=(tmax-tmin)/tmin*100

    return veces, por

pregunta = "Si 5 máquinas fabrican 5 piezas en 5 minutos, ¿cuánto tardan 100 máquinas en fabricar 100 piezas? Explica."
t1=llamarOllamaSinStream("qwen3.5:4b",pregunta,False)
t2=llamarOllamaSinStream("qwen3.5:4b",pregunta,True)

print(f"Tiempo sin thinking: {t1:.1f} segundos")
print(f"Tiempo con thinking: {t2:.1f} segundos")

veces,por=resultado(t1,t2)
if(t1<t2):
    print(f" el modelo con thinking ha tardado {veces :.0f} veces que el modelo sin thinking")
else:
    print(f" el modelo sin thinking ha tardado {veces :.0f} veces que el modelo con thinking")
print(f" el porcentege de retraso es {por:.2f} %")


# con system

def llamarOllamaSinStream(model, pregunta, think, system):
    inicio = time.time()

    respuesta = ollama.chat(
        model=model,
        think=think,
        stream=False,
        messages=[
            {
                'role': 'system',
                'content': system
            },
            {
                'role': 'user',
                'content': pregunta
            }
        ]
    )

    tiempofinal = time.time() - inicio

    texto = respuesta['message']['content']

    print("\nModelo:", model)
    print("System:", system)
    print("Respuesta:", texto)

    return tiempofinal, texto


modelos = ["qwen3.5:0.8b", "qwen3.5:4b"]

systems = [
    "Responde en una sola frase.",
    "Explica la respuesta paso a paso."
]

pregunta = "Si 5 máquinas fabrican 5 piezas en 5 minutos, ¿cuánto tardan 100 máquinas en fabricar 100 piezas?"

resultados = []

for modelo in modelos:
    for system in systems:
        tiempo, texto = llamarOllamaSinStream(
            modelo, pregunta, False, system
        )

        resultados.append(
            (modelo, system, tiempo, len(texto))
        )


print("\n---------- TABLA DE RESULTADOS ----------")
print(f"{'MODELO':<18} {'SYSTEM':<15} {'TIEMPO':<12} {'CARACTERES'}")
print("-" * 65)

for modelo, system, tiempo, caracteres in resultados:

    if system == systems[0]:
        nombreSystem = "Una frase"
    else:
        nombreSystem = "Paso a paso"

    print(f"{modelo:<18} {nombreSystem:<15} {tiempo:<12.1f} {caracteres}")


# RESULTADOS:
# Modelo          System        Tiempo    Caracteres
# qwen3.5:0.8b    Una frase     5.4 s     101
# qwen3.5:0.8b    Paso a paso   3.9 s     1705
# qwen3.5:4b      Una frase     4.1 s     102
# qwen3.5:4b      Paso a paso   80.9 s    2320
#
# CONCLUSION:
# Ambos modelos parecen adaptarse al system:
# generan respuestas cortas con "Una frase" y mucho
# más largas con "Paso a paso".
# El modelo grande tarda mucho más en la explicación
# paso a paso, pero también produce más caracteres.
# Solo con estos datos no se puede afirmar que el
# modelo grande respete mejor las instrucciones.


