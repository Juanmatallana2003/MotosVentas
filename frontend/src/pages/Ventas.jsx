import React, { useEffect, useState } from 'react';

const API = process.env.REACT_APP_API_URL || 'http://localhost:8080';

function fmt(val) {
  if (val == null) return '-';
  return new Intl.NumberFormat('es-CO', { style: 'currency', currency: 'COP', minimumFractionDigits: 0 }).format(val);
}

function fmtDate(d) {
  if (!d) return '-';
  return new Date(d + 'T00:00:00').toLocaleDateString('es-CO');
}

export default function Ventas() {
  const [ventas, setVentas] = useState([]);
  const [modal, setModal] = useState(false);
  const [clientes, setClientes] = useState([]);
  const [motos, setMotos] = useState([]);
  const [empleados, setEmpleados] = useState([]);
  const [form, setForm] = useState({ clienteId:'', motoVentaId:'', empleadoId:'', metodoPago:'EFECTIVO', precioFinal:'', fecha: new Date().toISOString().split('T')[0], observaciones:'' });

  const load = () => fetch(`${API}/api/ventas`).then(r => r.json()).then(d => setVentas(Array.isArray(d) ? d : [])).catch(()=>{});
  useEffect(() => { load(); }, []);

  const openModal = async () => {
    const [c, m, e] = await Promise.all([
      fetch(`${API}/api/clientes`).then(r => r.json()),
      fetch(`${API}/api/inventario/disponibles`).then(r => r.json()),
      fetch(`${API}/api/empleados/activos`).then(r => r.json()),
    ]);
    setClientes(Array.isArray(c) ? c : []);
    setMotos(Array.isArray(m) ? m : []);
    setEmpleados(Array.isArray(e) ? e.filter(emp => emp.cargo === 'VENDEDOR' || emp.cargo === 'ADMINISTRADOR') : []);
    setModal(true);
  };

  const save = async () => {
    await fetch(`${API}/api/ventas`, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({ ...form, clienteId: parseInt(form.clienteId), motoVentaId: parseInt(form.motoVentaId), empleadoId: form.empleadoId ? parseInt(form.empleadoId) : null, precioFinal: parseFloat(form.precioFinal) }),
    });
    setModal(false); load();
  };

  const del = async (id) => {
    if (!window.confirm('¿Eliminar esta venta?')) return;
    await fetch(`${API}/api/ventas/${id}`, { method: 'DELETE' });
    load();
  };

  return (
    <>
      <div className="section-header">
        <div className="section-title">Registro de Ventas</div>
        <button className="btn btn-primary" onClick={openModal}>+ Nueva Venta</button>
      </div>
      <div className="table-wrap">
        <table>
          <thead><tr><th>#</th><th>Fecha</th><th>Cliente</th><th>Moto</th><th>Vendedor</th><th>Precio</th><th>Método Pago</th><th>Acciones</th></tr></thead>
          <tbody>
            {ventas.length === 0
              ? <tr><td colSpan="8" className="empty-row">No hay ventas registradas</td></tr>
              : ventas.map(v => (
                <tr key={v.id}>
                  <td className="td-mono">#{v.id}</td>
                  <td className="td-muted">{fmtDate(v.fecha)}</td>
                  <td className="td-bold">{v.clienteNombre || '-'}</td>
                  <td className="td-muted">{v.motoVentaInfo || '-'}</td>
                  <td className="td-muted">{v.empleadoNombre || '-'}</td>
                  <td className="td-success">{fmt(v.precioFinal)}</td>
                  <td><span className="badge badge-info">{v.metodoPago || '-'}</span></td>
                  <td><div className="table-actions"><button className="btn btn-danger btn-sm" onClick={() => del(v.id)}>🗑</button></div></td>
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
              <div className="modal-title">Nueva Venta</div>
              <button className="modal-close" onClick={() => setModal(false)}>✕</button>
            </div>
            <div className="modal-body">
              <div className="form-row">
                <div className="form-group"><label>Cliente *</label>
                  <select value={form.clienteId} onChange={e => setForm({...form, clienteId: e.target.value})}>
                    <option value="">Seleccione cliente...</option>
                    {clientes.map(c => <option key={c.id} value={c.id}>{c.nombre} {c.apellido}</option>)}
                  </select>
                </div>
                <div className="form-group"><label>Moto *</label>
                  <select value={form.motoVentaId} onChange={e => setForm({...form, motoVentaId: e.target.value})}>
                    <option value="">Seleccione moto...</option>
                    {motos.map(m => <option key={m.id} value={m.id}>{m.marca} {m.modelo} {m.anio||''} - {fmt(m.precio)}</option>)}
                  </select>
                </div>
              </div>
              <div className="form-row">
                <div className="form-group"><label>Vendedor</label>
                  <select value={form.empleadoId} onChange={e => setForm({...form, empleadoId: e.target.value})}>
                    <option value="">Sin asignar</option>
                    {empleados.map(e => <option key={e.id} value={e.id}>{e.nombre} {e.apellido}</option>)}
                  </select>
                </div>
                <div className="form-group"><label>Método de Pago</label>
                  <select value={form.metodoPago} onChange={e => setForm({...form, metodoPago: e.target.value})}>
                    <option value="EFECTIVO">Efectivo</option>
                    <option value="CREDITO">Crédito</option>
                    <option value="DEBITO">Débito</option>
                    <option value="TRANSFERENCIA">Transferencia</option>
                  </select>
                </div>
              </div>
              <div className="form-row">
                <div className="form-group"><label>Precio Final *</label><input type="number" value={form.precioFinal} onChange={e => setForm({...form, precioFinal: e.target.value})} placeholder="0.00" /></div>
                <div className="form-group"><label>Fecha</label><input type="date" value={form.fecha} onChange={e => setForm({...form, fecha: e.target.value})} /></div>
              </div>
              <div className="form-group"><label>Observaciones</label><textarea value={form.observaciones} onChange={e => setForm({...form, observaciones: e.target.value})} placeholder="Notas adicionales..." /></div>
            </div>
            <div className="modal-footer">
              <button className="btn btn-secondary" onClick={() => setModal(false)}>Cancelar</button>
              <button className="btn btn-primary" onClick={save}>Registrar Venta</button>
            </div>
          </div>
        </div>
      )}
    </>
  );
}