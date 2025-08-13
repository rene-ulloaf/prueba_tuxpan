import React, { useState, useEffect } from "react";
import { addApuesta, getItems } from "./api";

export default function ApuestaForm({ onAdd }) {
  const [itemId, setItemId] = useState("");
  const [usuarioNombre, setUsuarioNombre] = useState("");
  const [montoApuesta, setMontoApuesta] = useState("");
  const [items, setItems] = useState([]);

  useEffect(() => {
      const fetchItems = async () => {
        try {
          const data = await getItems();
          if (Array.isArray(data)) {
            setItems(data);
          } else if (Array.isArray(data.items)) {
            // si la API devuelve { items: [...] }
            setItems(data.items);
          } else {
            console.error("Formato inesperado en getItems:", data);
            setItems([]);
          }
        } catch (error) {
          console.error("Error al cargar items:", error);
        }
      };
      fetchItems();
    }, []);

  const handleSubmit = async (e) => {
    e.preventDefault();
    if (!itemId || !usuarioNombre || !montoApuesta) return alert("Todos los campos son obligatorios");

    const nuevaApuesta = await addApuesta({
      itemId: parseInt(itemId),
      usuarioNombre,
      montoApuesta: parseInt(montoApuesta),
    });

    onAdd(nuevaApuesta);
    setItemId("");
    setUsuarioNombre("");
    setMontoApuesta("");
  };

  return (
    <form onSubmit={handleSubmit}>
      <h2>Realizar Apuesta</h2>
      <select
      value={itemId}
      onChange={(e) => setItemId(e.target.value)}
      required
      >
          <option value="">Seleccione un item</option>
          {items.map((item) => (
            <option key={item.id} value={item.id}>
              {item.name}
            </option>
          ))}
      </select>

      <input
        type="text"
        placeholder="Nombre del Usuario"
        value={usuarioNombre}
        onChange={(e) => setUsuarioNombre(e.target.value)}
      />
      <input
        type="number"
        placeholder="Monto"
        value={montoApuesta}
        onChange={(e) => setMontoApuesta(e.target.value)}
      />
      <button type="submit">Apostar</button>
    </form>
  );
}