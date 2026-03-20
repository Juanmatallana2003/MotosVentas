import React, { useEffect, useState } from 'react';

const API = process.env.REACT_APP_API_URL || 'http://localhost:8080';

const EMPTY = { marca:'', modelo:'', anio:'', cilindraje:'', color:'', kilometraje:'', precio:'', estado:'DISPONIBLE', descripcion:'', imagenUrl:'' };

function fmt(val) {
  if (val == null) return '-';
  return new Intl.NumberFormat('es-CO', { style: 'currency', currency: 'COP', minimumFractionDigits: 0 }).format(val);
}

export default function Inventario() {
  const [motos, setMotos] = useState([]);
  const [filtro, setFiltro] = useState('TODOS');
  const [modal, setModal] = useState(false);
  const [form, setForm] = useState(EMPTY);
  const [editId, setEditId] = useState(null);

  const load = () => fetch(`${API}/api/inventario`).then(r => r.json()).then(setMotos).catch(()=>{});
  useEffect(() => { load(); }, []);

  const filtered = filtro === 'TODOS' ? motos : motos.filter(m => m.estado === filtro);

  const openNew = () => { setForm(EMPTY); setEditId(null); setModal(true); };
  const openEdit = (m) => { setForm({ ...m, precio: m.precio || '' }); setEditId(m.id); setModal(true); };

  const save = async () => {
    const method = editId ? 'PUT' : 'POST';
    const url = editId ? `${API}/api/inventario/${editId}` : `${API}/api/inventario`;
    await fetch(url, { method, headers: { 'Content-Type': 'application/json' }, body: JSON.stringify({ ...form, precio: parseFloat(form.precio) }) });
    setModal(false); load();
  };

  const del = async (id) => {
    if (!window.confirm('¿Eliminar esta moto?')) return;
    await fetch(`${API}/api/inventario/${id}`, { method: 'DELETE' });
    load();
  };

  const badgeClass = (e) => e === 'DISPONIBLE' ? 'success' : e === 'RESERVADA' ? 'warning' : 'muted';

  return (
    <>
      <div className="section-header">
        <div className="section-title">Inventario de Motos</div>
        <div className="section-actions">
          <div className="filter-bar" style={{ margin: 0 }}>
            {['TODOS','DISPONIBLE','RESERVADA','VENDIDA'].map(f => (
              <button key={f} className={`filter-btn ${filtro===f?'active':''}`} onClick={() => setFiltro(f)}>
                {f === 'TODOS' ? 'Todos' : f.charAt(0) + f.slice(1).toLowerCase()}
              </button>
            ))}
          </div>
          <button className="btn btn-primary" onClick={openNew}>+ Agregar Moto</button>
        </div>
      </div>

      <div className="moto-grid">
        {filtered.length === 0
          ? <div className="empty-state" style={{ gridColumn: '1/-1' }}><div className="empty-state-icon">🏍</div><div className="empty-state-text">No hay motos con este filtro</div></div>
          : filtered.map(m => (
            <div className="moto-card" key={m.id}>
              <div className="moto-img">
                {m.imagenUrl
                  ? <img src={m.imagenUrl} alt={m.marca} onError={e => { e.target.style.display='none'; }} />
                  : <span className="moto-img-placeholder">🏍</span>}
                <div className="moto-status"><span className={`badge badge-${badgeClass(m.estado)}`}>{m.estado}</span></div>
              </div>
              <div className="moto-body">
                <div className="moto-brand">{m.marca}</div>
                <div className="moto-name">{m.modelo} {m.anio || ''}</div>
                <div className="moto-specs">
                  {m.cilindraje && <span className="moto-spec">⚙ {m.cilindraje}</span>}
                  {m.color && <span className="moto-spec">■ {m.color}</span>}
                  {m.kilometraje && <span className="moto-spec">▶ {m.kilometraje}</span>}
                </div>
                <div className="moto-price-label">Precio</div>
                <div className="moto-price">{fmt(m.precio)}</div>
                <div className="moto-actions">
                  <button className="btn btn-secondary btn-sm" style={{ flex: 1 }} onClick={() => openEdit(m)}>Editar</button>
                  <button className="btn btn-danger btn-sm" onClick={() => del(m.id)}>🗑</button>
                </div>
              </div>
            </div>
          ))
        }
      </div>

      {modal && (
        <div className="modal-overlay" onClick={e => e.target === e.currentTarget && setModal(false)}>
          <div className="modal">
            <div className="modal-header">
              <div className="modal-title">{editId ? 'Editar Moto' : 'Agregar Moto al Inventario'}</div>
              <button className="modal-close" onClick={() => setModal(false)}>✕</button>
            </div>
            <div className="modal-body">
              <div className="form-row">
                <div className="form-group"><label>Marca *</label><input value={form.marca} onChange={e => setForm({...form, marca: e.target.value})} placeholder="Honda, Yamaha..." /></div>
                <div className="form-group"><label>Modelo *</label><input value={form.modelo} onChange={e => setForm({...form, modelo: e.target.value})} placeholder="CBR600..." /></div>
              </div>
              <div className="form-row">
                <div className="form-group"><label>Año</label><input value={form.anio} onChange={e => setForm({...form, anio: e.target.value})} placeholder="2024" /></div>
                <div className="form-group"><label>Cilindraje</label><input value={form.cilindraje} onChange={e => setForm({...form, cilindraje: e.target.value})} placeholder="600cc" /></div>
              </div>
              <div className="form-row">
                <div className="form-group"><label>Color</label><input value={form.color} onChange={e => setForm({...form, color: e.target.value})} placeholder="Rojo..." /></div>
                <div className="form-group"><label>Kilometraje</label><input value={form.kilometraje} onChange={e => setForm({...form, kilometraje: e.target.value})} placeholder="0 km" /></div>
              </div>
              <div className="form-row">
                <div className="form-group"><label>Precio *</label><input type="number" value={form.precio} onChange={e => setForm({...form, precio: e.target.value})} placeholder="0.00" /></div>
                <div className="form-group"><label>Estado</label>
                  <select value={form.estado} onChange={e => setForm({...form, estado: e.target.value})}>
                    <option value="DISPONIBLE">Disponible</option>
                    <option value="RESERVADA">Reservada</option>
                    <option value="VENDIDA">Vendida</option>
                  </select>
                </div>
              </div>
              <div className="form-group"><label>Descripción</label><textarea value={form.descripcion} onChange={e => setForm({...form, descripcion: e.target.value})} placeholder="Características..." /></div>
              <div className="form-group"><label>URL de Imagen</label><input value={form.imagenUrl} onChange={e => setForm({...form, imagenUrl: e.target.value})} placeholder="https://..." /></div>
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