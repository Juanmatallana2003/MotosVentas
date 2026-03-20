import React from 'react';
import { useState } from 'react';
import Dashboard from './pages/Dashboard';
import Inventario from './pages/Inventario';
import Ventas from './pages/Ventas';
import Clientes from './pages/Clientes';
import Empleados from './pages/Empleados';
import './App.css';

const PAGES = {
  dashboard: 'Dashboard',
  inventario: 'Inventario de Motos',
  ventas: 'Ventas',
  clientes: 'Clientes',
  empleados: 'Empleados',
};

export default function App() {
  const [page, setPage] = useState('dashboard');

  const renderPage = () => {
    switch (page) {
      case 'dashboard':  return <Dashboard onNavigate={setPage} />;
      case 'inventario': return <Inventario />;
      case 'ventas':     return <Ventas />;
      case 'clientes':   return <Clientes />;
      case 'empleados':  return <Empleados />;
      default:           return <Dashboard onNavigate={setPage} />;
    }
  };

  return (
    <div className="app-layout">
      <aside className="sidebar">
        <div className="sidebar-logo">
          <div className="logo-mark">
            <div className="logo-icon">⚙</div>
            <span className="logo-text">MotosTaller</span>
          </div>
          <div className="logo-sub">Concesionario</div>
        </div>
        <nav>
          <div className="nav-section">
            <div className="nav-label">Principal</div>
            <div className={`nav-item ${page==='dashboard'?'active':''}`} onClick={()=>setPage('dashboard')}>
              <span className="nav-icon">▤</span><span>Dashboard</span>
            </div>
          </div>
          <div className="nav-section">
            <div className="nav-label">Concesionario</div>
            <div className={`nav-item ${page==='inventario'?'active':''}`} onClick={()=>setPage('inventario')}>
              <span className="nav-icon">▬</span><span>Inventario</span>
            </div>
            <div className={`nav-item ${page==='ventas'?'active':''}`} onClick={()=>setPage('ventas')}>
              <span className="nav-icon">✦</span><span>Ventas</span>
            </div>
          </div>
          <div className="nav-section">
            <div className="nav-label">Gestión</div>
            <div className={`nav-item ${page==='clientes'?'active':''}`} onClick={()=>setPage('clientes')}>
              <span className="nav-icon">☺</span><span>Clientes</span>
            </div>
            <div className={`nav-item ${page==='empleados'?'active':''}`} onClick={()=>setPage('empleados')}>
              <span className="nav-icon">♡</span><span>Empleados</span>
            </div>
          </div>
        </nav>
        <div className="sidebar-footer">
          <div className="version-tag">v1.0.0 — MotosTaller Pro</div>
        </div>
      </aside>

      <div className="main">
        <div className="topbar">
          <div className="page-title">{PAGES[page]}</div>
        </div>
        <div className="content">
          {renderPage()}
        </div>
      </div>
    </div>
  );
}