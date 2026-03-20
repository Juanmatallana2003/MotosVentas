import React, { useEffect, useState } from 'react';

const API = process.env.REACT_APP_API_URL || 'http://localhost:8080';
const EMPTY = { nombre:'', apellido:'', cedula:'', telefono:'', email:'', direccion:'' };

export default function Clientes() {
  const [clientes, setClientes] = useState([]);
  const [modal, setModal] = useState(false);
  const [form, setForm] = useState(EMPTY);
  const [editId, setEditId] = useState(null);

  const load = () => fetch(`${API}/api/clientes`).then(r => r.json()).then(d => setClientes(Array.isArray(d) ? d : [])).catch(()=>{});
  useEffect(() => { load(); }, []);

  const openNew = () => { setForm(EMPTY); setEditId(null); setModal(true); };
  const openEdit = (c) => { setForm(c); setEditId(c.id); setModal(true); };

  const save = async () => {
    const method = editId ? 'PUT' : 'POST';
    const url = editId ? `${API}/api/clientes/${editId}` : `${API}/api/clientes`;
    await fetch(url, { method, headers: { 'Content-Type': 'application/json' }, body: JSON.stringify(form) });
    setModal(false); load();
  };

  const del = async (id) => {
    if (!window.confirm('¿Eliminar este cliente?')) return;
    await fetch(`${API}/api/clientes/${id}`, { method: 'DELETE' });
    load();
  };

  return (
    <>
      <div className="section-header">
        <div className="section-title">Clientes</div>
        <button className="btn btn-primary" onClick={openNew}>+ Nuevo Cliente</button>
      </div>
      <div className="table-wrap">
        <table>
          <thead><tr><th>#</th><th>Nombre</th><th>Cédula</th><th>Email</th><th>Teléfono</th><th>Dirección</th><th>Acciones</th></tr></thead>
          <tbody>
            {clientes.length === 0
              ? <tr><td colSpan="7" className="empty-row">No hay clientes registrados</td></tr>
              : clientes.map(c => (
                <tr key={c.id}>
                  <td className="td-mono">#{c.id}</td>
                  <td className="td-bold">{c.nombre} {c.apellido}</td>
                  <td className="td-muted">{c.cedula || '-'}</td>
                  <td className="td-muted">{c.email || '-'}</td>
                  <td className="td-muted">{c.telefono || '-'}</td>
                  <td className="td-muted">{c.direccion || '-'}</td>
                  <td><div className="table-actions">
                    <button className="btn btn-ghost btn-sm" onClick={() => openEdit(c)}>✎</button>
                    <button className="btn btn-danger btn-sm" onClick={() => del(c.id)}>🗑</button>
                  </div></td>
                </tr>
              ))
            }
          </tbody>
        </table>
      </div>

      {modal && (
        <div className="modal-overlay" onClick={e => e.target === e.currentTarget && setModal(false)}>
          <div className="modal">
            <div className="modal-header">
              <div className="modal-title">{editId ? 'Editar Cliente' : 'Nuevo Cliente'}</div>
              <button className="modal-close" onClick={() => setModal(false)}>✕</button>
            </div>
            <div className="modal-body">
              <div className="form-row">
                <div className="form-group"><label>Nombre *</label><input value={form.nombre} onChange={e => setForm({...form, nombre: e.target.value})} placeholder="Nombre" /></div>
                <div className="form-group"><label>Apellido *</label><input value={form.apellido} onChange={e => setForm({...form, apellido: e.target.value})} placeholder="Apellido" /></div>
              </div>
              <div className="form-row">
                <div className="form-group"><label>Cédula</label><input value={form.cedula} onChange={e => setForm({...form, cedula: e.target.value})} placeholder="Número de cédula" /></div>
                <div className="form-group"><label>Teléfono</label><input value={form.telefono} onChange={e => setForm({...form, telefono: e.target.value})} placeholder="Teléfono" /></div>
              </div>
              <div className="form-group"><label>Email</label><input type="email" value={form.email} onChange={e => setForm({...form, email: e.target.value})} placeholder="correo@ejemplo.com" /></div>
              <div className="form-group"><label>Dirección</label><input value={form.direccion} onChange={e => setForm({...form, direccion: e.target.value})} placeholder="Dirección" /></div>
            </div>
            <div className="modal-footer">
              <button className="btn btn-secondary" onClick={() => setModal(false)}>Cancelar</button>
              <button className="btn btn-primary" onClick={save}>Guardar</button>
            </div>
          </div>
        </div>
      )}
    </>
  );
}