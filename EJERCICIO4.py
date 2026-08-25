# ejercicio_p04.py
# Propósito: Agrupar una lista de tuplas (estudiante, curso) dentro de un diccionario por curso.

def agrupar_estudiantes():
    # Datos de entrada originales
    estudiantes_lista = [
        ("Camila", "11A"),
        ("Julián", "11B"),
        ("Valentina", "11A"),
        ("Mateo", "11C"),
        ("Santiago", "11B"),
        ("Lucía", "11A")
    ]

    cursos = {}

    # Agrupación por clave (curso)
    for nombre, curso in estudiantes_lista:
        if curso not in cursos:
            cursos[curso] = []  # Inicializa la lista si la clave no existe
        cursos[curso].append(nombre)

    print("=== ESTUDIANTES AGRUPADOS POR CURSO ===")
    for curso, lista_alumnos in cursos.items():
        nombres_formateados = ", ".join(lista_alumnos)
        print(f"Curso {curso}: [{nombres_formateados}]")

if __name__ == "__main__":
    agrupar_estudiantes()