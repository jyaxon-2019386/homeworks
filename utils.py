import os
from dotenv import load_dotenv
import google.generativeai as genai

# Carga las variables de .env
load_dotenv()

# --- Configuración de Clientes API ---

# Configuración de Gemini
try:
    gemini_api_key = os.getenv("GEMINI_API_KEY")
    if not gemini_api_key:
        raise ValueError("La variable de entorno GEMINI_API_KEY no fue encontrada.")
    genai.configure(api_key=gemini_api_key)
    gemini_model = genai.GenerativeModel('gemini-flash-latest') # Cambiar a 'gemini-1.5-flash-latest' si da problemas
except Exception as e:
    print(f"Error al configurar Gemini: {e}")
    gemini_model = None

# --- Funciones de Interacción con el modelo ---

def get_gemini_response(prompt):
    """Obtiene una respuesta del modelo Gemini."""
    if not gemini_model:
        return "Error: El cliente de Gemini no está configurado correctamente."
    try:
        response = gemini_model.generate_content(prompt)
        return response.text
    except Exception as e:
        return f"Error al interactuar con la API de Gemini: {e}"

# --- Funciones Principales del Chatbot ---

def solve_algorithmic_problem_gemini(problem_description):
    """
    Usa Gemini para resolver un problema algorítmico con las 7 etapas exactas de la metodología
    y la estructura de pseudocódigo/diagrama de flujo requerida.
    """
    
    stages_prompt = f"""
    Resuelve el siguiente problema algorítmico siguiendo **ESTRICTAMENTE** y **CON EL MISMO TEXTO DESCRIPTIVO** las siete etapas de la solución de un problema, tal como se definen a continuación.

    Elige el lenguaje de programación más adecuado para el código funcional a menos que el usuario lo especifique en su descripción.

    **--- ESTRUCTURA DE LA SOLUCIÓN ---**

    **1. Identifique, indique y clarifique el problema:**
    Este paso implica una fase de identificación de los diversos problemas que llevan a la selección de un tema principal, que será el que vayamos a resolver (el problema seleccionado puede ser el más importante para el grupo de personas/organizaciones involucradas o puede ser seleccionado de acuerdo con la experiencia del grupo que se ocupa del mismo). Implica además una clara definición de cuál es el problema a tratar estableciendo qué puede estar causándolo y dónde están las dificultades, decidiendo sobre los puntos principales del mismo.

    **2. Analice el problema recopilando hechos e información:**
    Implica la recopilación de la información necesaria para trabajar en el problema a fin de familiarizarse con todas las causas posibles.

    **3. Desarrolle soluciones alternativas:**
    Implica la enumeración y el examen de todas las diferentes formas para solucionar un problema y un análisis del impacto tanto positivo como negativo de cada solución alternativa.
    
    **4. Seleccione la mejor solución:**
    Este paso consiste en el proceso de seleccionar la mejor o mejores soluciones alternativas del grupo de soluciones posibles que hemos encontrado. La alternativa ideal puede no ser la mejor en ese momento. La mejor alternativa se determina con base no solamente en su eficiencia, o porque es la solución más rápida, sino además en consideración de factores tales como el presupuesto y tiempo disponibles, la situación económica, la capacidad del personal para ejecutarla, etc.
    
    **5. Diseñe un plan de acción (Incluye Pseudocódigo y Diagrama de Flujo):**
    Implica definir una meta, delineando los objetivos y tareas específicas, el programa y presupuesto, las responsabilidades, etc.
    
    **A. Pseudocódigo (Parte de la Etapa 5):**
    **IMPORTANTE:** Genera el pseudocódigo estructurado. Debes usar palabras clave como **ALGORITMO, VARIABLES, INICIO, LEER, ESCRIBIR, SI, FINSI, MIENTRAS, FINMIENTRAS, FIN.**
    
    **B. Diagrama de Flujo (Representación Textual, Parte de la Etapa 5):**
    **IMPORTANTE:** Dibuja el diagrama de flujo usando texto, flechas (->) y formas para representar el flujo del algoritmo.

    **6. Implemente una solución (Código Funcional):**
    Implica poner la solución escogida en ejecución (código) y supervisar su progreso, así como el seguimiento correcto del plan del proyecto.

    **7. Evalúe:**
    Este paso implica la evaluación sobre cómo hemos alcanzado nuestro objetivo, determinando los efectos o ramificaciones de la solución y las implicaciones positivas y negativas del proceso/fases del proyecto respecto a nuestra idea y objetivos iniciales.

    **--- PROBLEMA A RESOLVER ---**
    {problem_description}
    """
    return get_gemini_response(stages_prompt)

def get_code_explanation_gemini(code):
    """Usa Gemini para explicar un fragmento de código."""
    prompt = f"""
    Explica el siguiente fragmento de código paso a paso. Sé claro y conciso.
    Describe qué hace cada parte importante y cuál es el propósito general del código.

    Código a explicar:
    ```
    {code}
    ```
    """
    return get_gemini_response(prompt)
