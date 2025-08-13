import React, { useEffect, useState } from "react";
import { getApuestas, getApuestasPorUsuario, crearItem } from "./api";
import ApuestaForm from "./ApuestaForm";
import ApuestaList from "./ApuestaList";
import ItemModal from "./ItemModal";

export default function App() {
  const [apuestas, setApuestas] = useState([]);
  const [usuarioId, setUsuarioId] = useState("");
  const [isItemModalOpen, setIsItemModalOpen] = useState(false);
  const [items, setItems] = useState([]); // Si quieres mostrar los items también

  useEffect(() => {
    cargarApuestas();
  }, []);

  const cargarApuestas = () => {
    getApuestas().then(setApuestas);
  };

  const handleAdd = (nueva) => {
    setApuestas([...apuestas, nueva]);
  };

  const buscarPorUsuario = async () => {
    if (!usuarioId) {
      alert("Ingrese un ID de usuario");
      return;
    }
    const data = await getApuestasPorUsuario(usuarioId);
    setApuestas(data);
  };

  const resetFiltro = () => {
    setUsuarioId("");
    cargarApuestas();
  };

  const guardarItem = async (itemData) => {
    try {
      const nuevoItem = await crearItem(itemData);
      setItems([...items, nuevoItem]);
      alert("Item creado correctamente");
    } catch (err) {
      console.error(err);
      alert("Error al crear item");
    }
  };

  return (
    <div style={{ padding: "20px" }}>
      <h1>Gestión de Apuestas</h1>

      <button onClick={() => setIsItemModalOpen(true)}>
        + Agregar Item
      </button>

      <ItemModal
        isOpen={isItemModalOpen}
        onClose={() => setIsItemModalOpen(false)}
        onSave={guardarItem}
      />

      <hr />

      <ApuestaForm onAdd={handleAdd} />

      <hr />

      <div style={{ marginBottom: "10px" }}>
        <input
          type="number"
          placeholder="Buscar por ID de usuario"
          value={usuarioId}
          onChange={(e) => setUsuarioId(e.target.value)}
        />
        <button onClick={buscarPorUsuario}>Buscar</button>
        <button onClick={resetFiltro} style={{ marginLeft: "5px" }}>
          Ver todas
        </button>
      </div>

      <ApuestaList apuestas={apuestas} />

      {/* Opcional: mostrar los items creados */}
      {items.length > 0 && (
        <>
          <h2>Items creados</h2>
          <ul>
            {items.map((item) => (
              <li key={item.id}>{item.nombre} - {item.descripcion}</li>
            ))}
          </ul>
        </>
      )}
    </div>
  );
}
