import { useEffect, useState } from "react";
import {
  listarTareas,
  crearTarea,
  completarTarea,
  eliminarTarea,
} from "../services/tareaService";

function TareasPage() {
  const [tareas, setTareas] = useState([]);
  const [formulario, setFormulario] = useState({
    titulo: "",
    descripcion: "",
  });

  useEffect(() => {
    const obtenerTareas = async () => {
      try {
        const data = await listarTareas();
        setTareas(data);
      } catch (error) {
        console.error("Error al cargar tareas:", error);
      }
    };

    obtenerTareas();
  }, []);

  const cargarTareas = async () => {
    try {
      const data = await listarTareas();
      setTareas(data);
    } catch (error) {
      console.error("Error al cargar tareas:", error);
    }
  };

  const manejarCambio = (event) => {
    setFormulario({
      ...formulario,
      [event.target.name]: event.target.value,
    });
  };

  const guardarTarea = async (event) => {
    event.preventDefault();

    if (formulario.titulo.trim() === "") {
      alert("El título es obligatorio");
      return;
    }

    await crearTarea(formulario);

    setFormulario({
      titulo: "",
      descripcion: "",
    });

    await cargarTareas();
  };

  const marcarComoCompletada = async (id) => {
    await completarTarea(id);
    await cargarTareas();
  };

  const borrarTarea = async (id) => {
    const confirmar = confirm("¿Deseas eliminar esta tarea?");

    if (confirmar) {
      await eliminarTarea(id);
      await cargarTareas();
    }
  };

  return (
    <div className="contenedor">
      <div className="tarjeta">
        <h1>Gestor de Tareas</h1>



<p className="autor">
  Desarrollado por Marco Avila, Bayron Pueyo <br />
  Ingeniería de Software <br />
  Universidad de Cartagena
</p>

<p className="subtitulo">
  Aplicación web con React, Spring Boot, MySQL y Arquitectura Hexagonal
</p>

        <form className="formulario" onSubmit={guardarTarea}>
          <input
            type="text"
            name="titulo"
            placeholder="Título de la tarea"
            value={formulario.titulo}
            onChange={manejarCambio}
          />

          <textarea
            name="descripcion"
            placeholder="Descripción de la tarea"
            value={formulario.descripcion}
            onChange={manejarCambio}
          />

          <button type="submit">Agregar tarea</button>
        </form>

        <h2>Listado de tareas</h2>

        {tareas.length === 0 ? (
          <p className="mensaje-vacio">No hay tareas registradas.</p>
        ) : (
          <div className="lista-tareas">
            {tareas.map((tarea) => (
              <div
                key={tarea.id}
                className={tarea.completada ? "tarea completada" : "tarea"}
              >
                <div>
                  <h3>{tarea.titulo}</h3>
                  <p>{tarea.descripcion}</p>
                  <span>
                    Estado: {tarea.completada ? "Completada" : "Pendiente"}
                  </span>
                </div>

                <div className="acciones">
                  {!tarea.completada && (
                    <button onClick={() => marcarComoCompletada(tarea.id)}>
                      Completar
                    </button>
                  )}

                  <button
                    className="eliminar"
                    onClick={() => borrarTarea(tarea.id)}
                  >
                    Eliminar
                  </button>
                </div>
              </div>
            ))}
          </div>
        )}
      </div>
    </div>
  );
}

export default TareasPage;