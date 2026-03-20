import React, { useEffect, useState } from 'react';

const API = process.env.REACT_APP_API_URL || 'http://localhost:8080';
const EMPTY = { nombre:'', apellido:'', cargo:'', email:'', telefono:'', activo: true };

export default function Empleados() {
  const [empleados, setEmpleados] = useState([]);
  const [modal, setModal] = useState(false);
  const [form, setForm] = useState(EMPTY);
  const [editId, setEditId] = useState(null);

  const load = () => fetch(`${API}/api/empleados`).then(r => r.json()).then(d => setEmpleados(Array.isArray(d) ? d : [])).catch(()=>{});
  useEffect(() => { load(); }, []);

  const openNew = () => { setForm(EMPTY); setEditId(null); setModal(true); };
  const openEdit = (e) => { setForm(e); setEditId(e.id); setModal(true); };

  const save = async () => {
    const method = editId ? 'PUT' : 'POST';
    const url = editId ? `${API}/api/empleados/${editId}` : `${API}/api/empleados`;
    await fetch(url, { method, headers: { 'Content-Type': 'application/json' }, body: JSON.stringify(form) });
    setModal(false); load();
  };

  const del = async (id) => {
    if (!window.confirm('¿Eliminar este empleado?')) return;
    await fetch(`${API}/api/empleados/${id}`, { method: 'DELETE' });
    load();
  };

  const cargos = { VENDEDOR: 'Vendedor', ADMINISTRADOR: 'Administrador', RECEPCIONISTA: 'Recepción' };

  return (
    <>
      <div className="section-header">
        <div className="section-title">Empleados</div>
        <button className="btn btn-primary" onClick={openNew}>+ Nuevo Empleado</button>
      </div>
      <div className="table-wrap">
        <table>
          <thead><tr><th>#</th><th>Nombre</th><th>Cargo</th><th>Email</th><th>Teléfono</th><th>Estado</th><th>Acciones</th></tr></thead>
          <tbody>
            {empleados.length === 0
              ? <tr><td colSpan="7" className="empty-row">No hay empleados registrados</td></tr>
              : empleados.map(e => (
                <tr key={e.id}>
                  <td className="td-mono">#{e.id}</td>
                  <td className="td-bold">{e.nombre} {e.apellido}</td>
                  <td><span className="badge badge-info">{cargos[e.cargo] || e.cargo}</span></td>
                  <td className="td-muted">{e.email || '-'}</td>
                  <td className="td-muted">{e.telefono || '-'}</td>
                  <td><span className={`badge badge-${e.activo ? 'success' : 'muted'}`}>{e.activo ? 'Activo' : 'Inactivo'}</span></td>
                  <td><div className="table-actions">
                    <button className="btn btn-ghost btn-sm" onClick={() => openEdit(e)}>✎</button>
                    <button className="btn btn-danger btn-sm" onClick={() => del(e.id)}>🗑</button>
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
              <div className="modal-title">{editId ? 'Editar Empleado' : 'Nuevo Empleado'}</div>
              <button className="modal-close" onClick={() => setModal(false)}>✕</button>
            </div>
            <div className="modal-body">
              <div className="form-row">
                <div className="form-group"><label>Nombre *</label><input value={form.nombre} onChange={e => setForm({...form, nombre: e.target.value})} placeholder="Nombre" /></div>
                <div className="form-group"><label>Apellido *</label><input value={form.apellido} onChange={e => setForm({...form, apellido: e.target.value})} placeholder="Apellido" /></div>
              </div>
              <div className="form-row">
                <div className="form-group"><label>Cargo *</label>
                  <select value={form.cargo} onChange={e => setForm({...form, cargo: e.target.value})}>
                    <option value="">Seleccione...</option>
                    <option value="VENDEDOR">Vendedor</option>
                    <option value="ADMINISTRADOR">Administrador</option>
                    <option value="RECEPCIONISTA">Recepcionista</option>
                  </select>
                </div>
                <div className="form-group"><label>Estado</label>
                  <select value={form.activo} onChange={e => setForm({...form, activo: e.target.value === 'true'})}>
                    <option value="true">Activo</option>
                    <option value="false">Inactivo</option>
                  </select>
                </div>
              </div>
              <div className="form-row">
                <div className="form-group"><label>Email</label><input type="email" value={form.email} onChange={e => setForm({...form, email: e.target.value})} placeholder="correo@ejemplo.com" /></div>
                <div className="form-group"><label>Teléfono</label><input value={form.telefono} onChange={e => setForm({...form, telefono: e.target.value})} placeholder="Teléfono" /></div>
              </div>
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