const API_URL = "http://localhost:8080/api/v1";

export async function getApuestas() {
  const res = await fetch(`${API_URL}/apuesta`);
  return res.json();
}

export async function addApuesta(data) {
  const res = await fetch(`${API_URL}/apuesta`, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(data),
  });

  return res.json();
}

export async function getApuestasPorUsuario(usuarioId) {
  const res = await fetch(`${API_URL}/apuesta/total/usuario/${usuarioId}`);
  return res.json();
}

export async function crearItem(itemData) {
  const res = await fetch(`${API_URL}/item`, {
    method: "POST",
    headers: {
      "Content-Type": "application/json",
    },
    body: JSON.stringify(itemData),
  });
  
  if (!res.ok) throw new Error("Error al crear el item");
  return res.json();
}

export async function getItems() {
  const res = await fetch(`${API_URL}/item`);
  return res.json();
}