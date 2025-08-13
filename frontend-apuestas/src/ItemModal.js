import React, { useState } from "react";

export default function ItemModal({ isOpen, onClose, onSave }) {
  const [name, setNombre] = useState("");

  const handleSubmit = (e) => {
    e.preventDefault();

    if (!name.trim()) {
      alert("El nombre es obligatorio");
      return;
    }

    onSave({ name });
    setNombre("");
    onClose();
  };

  if (!isOpen) return null;

  return (
    <div style={styles.overlay}>
      <div style={styles.modal}>
        <h2>Agregar Item</h2>
        <form onSubmit={handleSubmit}>
          <div>
            <label>Nombre:</label>
            <input type="text" value={name} onChange={(e) => setNombre(e.target.value)} style={styles.input} />
          </div>

          <div style={styles.buttons}>
            <button type="submit">Guardar</button>
            <button type="button" onClick={onClose} style={styles.cancelBtn}>
              Cancelar
            </button>
          </div>
        </form>
      </div>
    </div>
  );
}

const styles = {
  overlay: {
    position: "fixed",
    top: 0, left: 0,
    width: "100%", height: "100%",
    background: "rgba(0,0,0,0.5)",
    display: "flex", justifyContent: "center", alignItems: "center",
  },
  modal: {
    background: "#fff",
    padding: "20px",
    borderRadius: "8px",
    width: "400px",
    maxWidth: "90%",
  },
  input: {
    width: "100%",
    marginTop: "5px",
    marginBottom: "10px",
    padding: "8px",
  },
  buttons: {
    display: "flex",
    justifyContent: "space-between",
  },
  cancelBtn: {
    background: "red",
    color: "white",
    border: "none",
    padding: "6px 12px",
  },
};
