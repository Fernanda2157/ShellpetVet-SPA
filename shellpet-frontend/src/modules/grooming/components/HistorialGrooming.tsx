import { useState, useEffect } from 'react';
import { consultarHistorialGroomingAPI, cambiarEstadoGroomingAPI } from '../services/groomingService';
import { obtenerMascotasAPI } from '../../preventive_medicien/services/preventiveService';
import type { FichaGroomingRespuestaDTO } from '../types/grooming.types';
import axios from 'axios';

interface Cliente {
  id: number;
  nombre: string;
  apellido: string;
  telefono: string;
}

interface Mascota {
  id: number;
  nombre: string;
  especie: string;
  clienteId?: number;
  cliente_id?: number;
}

export function HistorialGrooming() {
  const [clientes, setClientes] = useState<Cliente[]>([]);
  const [clienteIdSeleccionado, setClienteIdSeleccionado] = useState<string>('');
  
  const [mascotas, setMascotas] = useState<Mascota[]>([]);
  const [mascotasFiltradas, setMascotasFiltradas] = useState<Mascota[]>([]);
  const [mascotaIdSeleccionada, setMascotaIdSeleccionada] = useState<string>('');

  const [historial, setHistorial] = useState<FichaGroomingRespuestaDTO[]>([]);
  const [loading, setLoading] = useState(false);

  // 1. Cargar Clientes y Mascotas de forma independiente al montar
  useEffect(() => {
    const cargarDatosIniciales = async () => {
      try {
        const resClientes = await axios.get('http://localhost:8080/api/clientes');
        const listaClientes = resClientes.data || [];
        setClientes(listaClientes);

        if (listaClientes.length > 0) {
          setClienteIdSeleccionado(listaClientes[0].id.toString());
        }
      } catch (error) {
        console.error("Error al cargar clientes:", error);
      }

      try {
        const listaMascotas = await obtenerMascotasAPI();
        setMascotas(listaMascotas || []);
      } catch (error) {
        console.error("Error al cargar mascotas:", error);
        setMascotas([]);
      }
    };
    cargarDatosIniciales();
  }, []);

  // 2. Filtrar mascotas en cascada cada vez que cambie el cliente seleccionado
  useEffect(() => {
    if (!clienteIdSeleccionado || !Array.isArray(mascotas)) {
      setMascotasFiltradas([]);
      setMascotaIdSeleccionada('');
      return;
    }

    const delCliente = mascotas.filter(m => {
      const idDueño = m.clienteId ?? m.cliente_id;
      return Number(idDueño) === Number(clienteIdSeleccionado);
    });

    setMascotasFiltradas(delCliente);

    if (delCliente.length > 0) {
      setMascotaIdSeleccionada(delCliente[0].id.toString());
    } else {
      setMascotaIdSeleccionada('');
    }
  }, [clienteIdSeleccionado, mascotas]);

  // 3. Cargar historial cuando cambie la mascota seleccionada
  useEffect(() => {
    if (!mascotaIdSeleccionada) {
      setHistorial([]);
      return;
    }

    const cargarHistorial = async () => {
      setLoading(true);
      try {
        const data = await consultarHistorialGroomingAPI(Number(mascotaIdSeleccionada));
        setHistorial(data);
      } catch (error) {
        console.error("Error al consultar el historial de grooming:", error);
        setHistorial([]);
      } finally {
        setLoading(false);
      }
    };

    cargarHistorial();
  }, [mascotaIdSeleccionada]);

  // Función para cambiar el estado de la ficha
  const handleCambiarEstado = async (id: number, accion: string) => {
    try {
      await cambiarEstadoGroomingAPI(id, accion);
      const data = await consultarHistorialGroomingAPI(Number(mascotaIdSeleccionada));
      setHistorial(data);
    } catch (error) {
      console.error("Error al cambiar estado:", error);
      alert("No se pudo cambiar el estado de la ficha.");
    }
  };

  return (
    <section className="bg-white p-6 rounded-2xl shadow-xl border border-purple-100 max-w-4xl mx-auto mt-6">
      <h2 className="text-2xl font-bold text-purple-900 mb-1">Historial de Grooming (Spa)</h2>
      <p className="text-sm text-gray-500 mb-6">Consulta las fichas y atenciones previas de la mascota.</p>

      {/* Selector en Cascada: 1. Cliente -> 2. Mascota */}
      <div className="grid grid-cols-1 md:grid-cols-2 gap-4 bg-purple-50 p-4 rounded-xl border border-purple-100 mb-6">
        <div>
          <label className="block text-xs font-bold text-gray-700 uppercase mb-1">1. Seleccionar Dueño / Cliente</label>
          <select
            value={clienteIdSeleccionado}
            onChange={(e) => setClienteIdSeleccionado(e.target.value)}
            className="w-full border-2 border-purple-100 p-2.5 rounded-xl outline-none focus:border-purple-600 bg-white text-sm font-medium"
          >
            <option value="" disabled>Selecciona un cliente...</option>
            {clientes.map((c) => (
              <option key={c.id} value={c.id}>
                {c.nombre} {c.apellido} (Telf: {c.telefono})
              </option>
            ))}
          </select>
        </div>

        <div>
          <label className="block text-xs font-bold text-gray-700 uppercase mb-1">2. Seleccionar Mascota del Cliente</label>
          <select
            value={mascotaIdSeleccionada}
            onChange={(e) => setMascotaIdSeleccionada(e.target.value)}
            className="w-full border-2 border-purple-100 p-2.5 rounded-xl outline-none focus:border-purple-600 bg-white text-sm font-medium"
            disabled={mascotasFiltradas.length === 0}
          >
            {mascotasFiltradas.length === 0 ? (
              <option value="">Este cliente no tiene mascotas registradas</option>
            ) : (
              mascotasFiltradas.map((m) => (
                <option key={m.id} value={m.id}>
                  🐾 {m.nombre} ({m.especie}) - ID: #{m.id}
                </option>
              ))
            )}
          </select>
        </div>
      </div>

      {loading ? (
        <p className="text-sm text-purple-600 font-semibold py-4 text-center">Cargando historial...</p>
      ) : historial.length === 0 ? (
        <div className="p-4 bg-purple-50 rounded-xl text-center text-gray-500 text-sm">
          No hay registros de grooming para esta mascota.
        </div>
      ) : (
        <div className="space-y-4">
          {historial.map((ficha) => (
            <div key={ficha.id} className="border border-purple-200 rounded-xl p-4 bg-white shadow-sm hover:shadow-md transition">
              <div className="flex flex-wrap justify-between items-center border-b border-purple-100 pb-2 mb-3">
                <span className="font-bold text-purple-900">Ficha #{ficha.id}</span>
                <span className="text-xs bg-purple-100 text-purple-800 font-semibold px-2.5 py-1 rounded-full">
                  Estado: {ficha.estado}
                </span>
              </div>

              <div className="grid grid-cols-1 md:grid-cols-3 gap-3 text-sm text-gray-700 mb-3">
                <div>
                  <span className="font-semibold text-gray-900">Fecha de Ingreso:</span> {new Date(ficha.fechaIngreso).toLocaleString()}
                </div>
                <div>
                  <span className="font-semibold text-gray-900">Precio:</span> ${ficha.precio.toFixed(2)}
                </div>
                <div>
                  <span className="font-semibold text-gray-900">Groomer:</span> {ficha.groomerAsignado || 'No asignado'}
                </div>
              </div>

              <div className="mb-2">
                <span className="text-xs font-bold text-gray-700 uppercase">Servicios: </span>
                <div className="flex flex-wrap gap-1 mt-1">
                  {ficha.servicios.map((serv, index) => (
                    <span key={index} className="bg-purple-50 text-purple-700 border border-purple-200 text-xs px-2 py-0.5 rounded-md font-medium">
                      {serv}
                    </span>
                  ))}
                </div>
              </div>

              <div className="grid grid-cols-1 md:grid-cols-2 gap-2 text-xs text-gray-600 bg-gray-50 p-3 rounded-lg mt-3">
                <div><strong className="text-gray-800">Piel:</strong> {ficha.estadoPiel || 'N/A'}</div>
                <div><strong className="text-gray-800">Pelo:</strong> {ficha.estadoPelo || 'N/A'}</div>
                <div><strong className="text-gray-800">Temperamento:</strong> {ficha.temperamento || 'N/A'}</div>
                <div><strong className="text-gray-800">Parásitos:</strong> {ficha.tieneParasitos ? 'Sí ⚠️' : 'No ✔️'}</div>
                {ficha.indicacionesCliente && (
                  <div className="md:col-span-2"><strong className="text-gray-800">Indicaciones:</strong> {ficha.indicacionesCliente}</div>
                )}
                {ficha.observaciones && (
                  <div className="md:col-span-2"><strong className="text-gray-800">Observaciones:</strong> {ficha.observaciones}</div>
                )}
              </div>

              {/* Botones dinámicos de cambio de estado */}
              <div className="flex flex-wrap gap-2 mt-4 pt-3 border-t border-purple-100 items-center justify-between">
                <div className="text-xs text-gray-500 font-medium">
                  Flujo del servicio:
                </div>
                <div className="flex gap-2">
                  {ficha.estado === 'EN_ESPERA' && (
                    <button
                      onClick={() => handleCambiarEstado(ficha.id, 'INICIAR')}
                      className="bg-amber-500 hover:bg-amber-600 text-white text-xs font-bold px-3 py-1.5 rounded-lg transition cursor-pointer shadow-sm"
                    >
                      Iniciar Atención ✂️
                    </button>
                  )}
                  {ficha.estado === 'EN_PROCESO' && (
                    <button
                      onClick={() => handleCambiarEstado(ficha.id, 'FINALIZAR')}
                      className="bg-blue-600 hover:bg-blue-700 text-white text-xs font-bold px-3 py-1.5 rounded-lg transition cursor-pointer shadow-sm"
                    >
                      Finalizar Servicio ✨
                    </button>
                  )}
                  {ficha.estado === 'LISTO' && (
                    <button
                      onClick={() => handleCambiarEstado(ficha.id, 'ENTREGAR')}
                      className="bg-emerald-600 hover:bg-emerald-700 text-white text-xs font-bold px-3 py-1.5 rounded-lg transition cursor-pointer shadow-sm"
                    >
                      Entregar a Tutor 🏠🐾
                    </button>
                  )}
                  {ficha.estado === 'ENTREGADO' && (
                    <span className="text-xs font-bold text-emerald-700 bg-emerald-50 border border-emerald-200 px-3 py-1 rounded-lg">
                      Servicio Completado 🏁
                    </span>
                  )}
                </div>
              </div>

            </div>
          ))}
        </div>
      )}
    </section>
  );
}