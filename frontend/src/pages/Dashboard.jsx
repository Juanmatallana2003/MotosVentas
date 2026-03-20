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

export default function Dashboard({ onNavigate }) {
  const [stats, setStats] = useState(null);
  const [ventas, setVentas] = useState([]);
  const [motos, setMotos] = useState([]);

  useEffect(() => {
    fetch(`${API}/api/dashboard/stats`).then(r => r.json()).then(setStats).catch(()=>{});
    fetch(`${API}/api/ventas`).then(r => r.json()).then(data => setVentas(Array.isArray(data) ? data.slice(-5).reverse() : [])).catch(()=>{});
    fetch(`${API}/api/inventario`).then(r => r.json()).then(data => setMotos(Array.isArray(data) ? data.slice(-5).reverse() : [])).catch(()=>{});
  }, []);

  return (
    <>
      <div className="accent-bar" />
      <div className="stats-grid">
        <div className="stat-card">
          <div className="stat-label">Clientes Registrados</div>
          <div className="stat-value info">{stats?.totalClientes ?? 0}</div>
          <div className="stat-sub">Total en sistema</div>
          <div className="stat-icon">👤</div>
        </div>
        <div className="stat-card">
          <div className="stat-label">Motos Disponibles</div>
          <div className="stat-value">{stats?.motosDisponibles ?? 0}</div>
          <div className="stat-sub">Listas para venta</div>
          <div className="stat-icon">🏍</div>
        </div>
        <div className="stat-card">
          <div className="stat-label">Total Inventario</div>
          <div className="stat-value warning">{stats?.totalInventario ?? 0}</div>
          <div className="stat-sub">Motos en catálogo</div>
          <div className="stat-icon">📋</div>
        </div>
        <div className="stat-card">
          <div className="stat-label">Ingresos del Mes</div>
          <div className="stat-value success">{fmt(stats?.ingresosMes)}</div>
          <div className="stat-sub">{stats?.ventasMes ?? 0} ventas este mes</div>
          <div className="stat-icon">💰</div>
        </div>
      </div>

      <div className="grid-2">
        <div className="card">
          <div className="card-header">
            <div className="card-title"><span className="dot" />Últimas Ventas</div>
            <button className="btn btn-ghost btn-sm" onClick={() => onNavigate('ventas')}>Ver todas</button>
          </div>
          <div className="card-body">
            {ventas.length === 0
              ? <div className="empty-state"><div className="empty-state-text">No hay ventas registradas</div></div>
              : ventas.map(v => (
                <div className="list-item" key={v.id}>
                  <div className="list-item-main">
                    <div className="list-item-title">{v.clienteNombre || 'Cliente'}</div>
                    <div className="list-item-sub">{v.motoVentaInfo || 'Moto'} — {fmtDate(v.fecha)}</div>
                  </div>
                  <div className="list-item-price">{fmt(v.precioFinal)}</div>
                </div>
              ))
            }
          </div>
        </div>

        <div className="card">
          <div className="card-header">
            <div className="card-title"><span className="dot info" />Inventario Reciente</div>
            <button className="btn btn-ghost btn-sm" onClick={() => onNavigate('inventario')}>Ver todo</button>
          </div>
          <div className="card-body">
            {motos.length === 0
              ? <div className="empty-state"><div className="empty-state-text">No hay motos en inventario</div></div>
              : motos.map(m => (
                <div className="list-item" key={m.id}>
                  <div className="list-item-main">
                    <div className="list-item-title">{m.marca} {m.modelo} {m.anio || ''}</div>
                    <div className="list-item-sub">{m.cilindraje || ''} {m.color ? '· ' + m.color : ''}</div>
                  </div>
                  <div style={{ display: 'flex', alignItems: 'center', gap: 8 }}>
                    <span className={`badge badge-${m.estado === 'DISPONIBLE' ? 'success' : m.estado === 'RESERVADA' ? 'warning' : 'muted'}`}>{m.estado}</span>
                    <span style={{ fontFamily: "'Bebas Neue',sans-serif", fontSize: 16 }}>{fmt(m.precio)}</span>
                  </div>
                </div>
              ))
            }
          </div>
        </div>
      </div>
    </>
  );
}