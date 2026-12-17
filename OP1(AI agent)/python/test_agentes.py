import unittest


# Agente simulado
def agente(prompt, contenido):
    return contenido + " " + prompt


# Validar la respuesta del agente
def validar_respuesta(texto):
    if not texto:
        raise ValueError("El agente ha devuelto un texto vacío")
    else:
        return texto


# Cadena de agentes
def cadena(tema, ejecutar=agente):

    texto = ejecutar("redactado", tema)
    texto = validar_respuesta(texto)

    corregido = ejecutar("corregido", texto)
    corregido = validar_respuesta(corregido)

    evaluacion = ejecutar("evaluado", corregido)
    evaluacion = validar_respuesta(evaluacion)

    return evaluacion


# Simular un agente que falla
def agente_vacio(prompt, contenido):
    return ""


# Tests unitarios
class TestAgentes(unittest.TestCase):

    # Caso correcto
    def test_cadena(self):

        resultado = cadena("Informática")
        esperado = "Informática redactado corregido evaluado"

        self.assertEqual(resultado, esperado)

    # Caso incorrecto
    def test_agente_vacio(self):

        with self.assertRaises(ValueError):
            cadena("Informática", agente_vacio)


unittest.main(verbosity=2)