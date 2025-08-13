import React from "react";

export default function ApuestaList({ apuestas }) {
  return (
    <div>
      <h2>Apuestas Realizadas</h2>
      <table border="1" cellPadding="5">
        <thead>
          <tr>
            <th>ID</th>
            <th>Monto</th>
            <th>Usuario</th>
            <th>Item</th>
          </tr>
        </thead>
        <tbody>
          {apuestas.map((a) => (
            <tr key={a.id}>
              <td>{a.id}</td>
              <td>{a.amount}</td>
              <td>{a.usuario?.nombre}</td>
              <td>{a.item?.id}</td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}