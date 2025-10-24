import streamlit as st
from utils import solve_algorithmic_problem_gemini

# --- Configuración de la Página y Título ---
st.set_page_config(page_title="Algoritmos - Asistente Conversacional", layout="wide")

st.title("🤖 Asistente de Problemas Algorítmicos")

# --- Configuración del Sidebar ---
st.sidebar.header("⚙️ Motor de Inteligencia Artificial")
selected_model = "Gemini"
st.sidebar.markdown(f"**Modelo Activo:** **{selected_model}**")

st.sidebar.markdown("---")
st.sidebar.subheader("ℹ️ Sobre el Asistente:")
st.sidebar.markdown(
    """
    Este asistente utiliza el modelo **Gemini** de Google, un modelo 
    diseñado para el razonamiento, análisis y generación de código.
    
    Su función principal es resolver problemas algorítmicos 
    siguiendo estrictamente la metodología de **7 etapas de solución de problemas** (Identificación, Análisis, Soluciones Alternativas, Selección, Plan de Acción, 
    Implementación y Evaluación).
    """
)

# --- Inicialización del Historial de Chat ---

if "messages" not in st.session_state:
    st.session_state.messages = []
    st.session_state.messages.append(
        {"role": "assistant", "content": "¡Hola! Soy un asistente virtual impulsado por Gemini. Estoy listo para ayudarte a resolver problemas algorítmicos siguiendo la metodología de 7 etapas. Describe tu problema."}
    )

# --- Función de Llamada al Modelo ---
def get_solution(prompt):
    """Llama directamente a la función de resolución de Gemini."""
    # Como solo tenemos Gemini, la llamamos directamente
    return solve_algorithmic_problem_gemini(prompt)


# --- Mostrar Historial de Mensajes ---
for message in st.session_state.messages:
    with st.chat_message(message["role"]):
        st.markdown(message["content"])


# --- Entrada del Usuario (Chat Input) ---
if prompt := st.chat_input("Escribe aquí el problema algorítmico a resolver..."):
    st.session_state.messages.append({"role": "user", "content": prompt})
    
    with st.chat_message("user"):
        st.markdown(prompt)
    
    with st.chat_message("assistant"):
        with st.spinner(f"🤖 **{selected_model}** está analizando el problema y generando la solución de 7 etapas..."):
            
            # Llamada sin necesidad de pasar el modelo como argumento, ya que es fijo
            respuesta_bot = get_solution(prompt)
            
            st.markdown(respuesta_bot)
            
        st.session_state.messages.append({"role": "assistant", "content": respuesta_bot})
