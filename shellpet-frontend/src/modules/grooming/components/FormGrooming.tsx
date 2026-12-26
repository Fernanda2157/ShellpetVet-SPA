import { useState, useEffect } from 'react';
import { registrarGroomingAPI } from '../services/groomingService';
import { obtenerMascotasAPI } from '../../preventive_medicien/services/preventiveService';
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

export function FormGrooming() {
  const [clientes, setClientes] = useState<Cliente[]>([]);
  const [clienteIdSeleccionado, setClienteIdSeleccionado] = useState<string>('');
  
  const [mascotas, setMascotas] = useState<Mascota[]>([]);
  const [mascotasFiltradas, setMascotasFiltradas] = useState<Mascota[]>([]);
  const [mascotaId, setMascotaId] = useState('');

  const [fechaIngreso, setFechaIngreso] = useState(new Date().toISOString().slice(0, 16));
  const [serviciosSeleccionados, setServiciosSeleccionados] = useState<string[]>(['BAÑO']);
  const [estadoPiel, setEstadoPiel] = useState('');
  const [estadoPelo, setEstadoPelo] = useState('');
  const [tieneParasitos, setTieneParasitos] = useState(false);
  const [temperamento, setTemperamento] = useState('TRANQUILO');
  const [observaciones, setObservaciones] = useState('');
  const [indicacionesCliente, setIndicacionesCliente] = useState('');
  const [accesoriosIngreso, setAccesoriosIngreso] = useState('');
  const [groomerAsignado, setGroomerAsignado] = useState('');
  const [precio, setPrecio] = useState('');

  const [loading, setLoading] = useState(false);
  const [mensaje, setMensaje] = useState('');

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
      setMascotaId('');
      return;
    }

    const delCliente = mascotas.filter(m => {
      const idDueño = m.clienteId ?? m.cliente_id;
      return Number(idDueño) === Number(clienteIdSeleccionado);
    });

    setMascotasFiltradas(delCliente);

    if (delCliente.length > 0) {
      setMascotaId(delCliente[0].id.toString());
    } else {
      setMascotaId('');
    }
  }, [clienteIdSeleccionado, mascotas]);

  const handleCheckboxServicio = (servicio: string) => {
    if (serviciosSeleccionados.includes(servicio)) {
      setServiciosSeleccionados(serviciosSeleccionados.filter(s => s !== servicio));
    } else {
      setServiciosSeleccionados([...serviciosSeleccionados, servicio]);
    }
  };

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault();
    if (serviciosSeleccionados.length === 0) {
      alert("Selecciona al menos un servicio.");
      return;
    }
    if (!mascotaId) {
      alert("Por favor selecciona un cliente y su respectiva mascota.");
      return;
    }

    setLoading(true);
    setMensaje('');

    try {
      const respuesta = await registrarGroomingAPI({
        mascotaId: Number(mascotaId),
        fechaIngreso: fechaIngreso ? new Date(fechaIngreso).toISOString() : undefined,
        servicios: serviciosSeleccionados,
        estadoPiel,
        estadoPelo,
        tieneParasitos,
        temperamento,
        observaciones,
        indicacionesCliente,
        accesoriosIngreso,
        groomerAsignado,
        precio: precio ? Number(precio) : 0
      });

      setMensaje(`¡Ficha de Grooming #${respuesta.id} registrada con éxito! ✂️🐾`);
      
      setEstadoPiel('');
      setEstadoPelo('');
      setTieneParasitos(false);
      setObservaciones('');
      setIndicacionesCliente('');
      setAccesoriosIngreso('');
      setGroomerAsignado('');
      setPrecio('');
    } catch (error) {
      console.error("Error al registrar grooming:", error);
      alert("Error al guardar la ficha. Verifica los campos obligatorios.");
    } finally {
      setLoading(false);
    }
  };

  return (
    <section className="bg-white p-6 rounded-2xl shadow-xl border border-purple-100 max-w-2xl mx-auto">
      <h2 className="text-2xl font-bold text-purple-900 mb-1">Ingreso a Grooming (Spa)</h2>
      <p className="text-sm text-gray-500 mb-6">Registra la ficha de ingreso y evaluación de la mascota.</p>

      {mensaje && (
        <div className="mb-4 p-3 bg-emerald-100 border border-emerald-300 text-emerald-800 rounded-xl text-sm font-semibold">
          {mensaje}
        </div>
      )}

      <form onSubmit={handleSubmit} className="space-y-4">
        {/* Selector en Cascada: 1. Cliente -> 2. Mascota */}
        <div className="grid grid-cols-1 md:grid-cols-2 gap-4 bg-purple-50 p-4 rounded-xl border border-purple-100">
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
              value={mascotaId}
              onChange={(e) => setMascotaId(e.target.value)}
              className="w-full border-2 border-purple-100 p-2.5 rounded-xl outline-none focus:border-purple-600 bg-white text-sm font-medium"
              disabled={mascotasFiltradas.length === 0}
              required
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

        <div>
          <label className="block text-xs font-bold text-gray-700 uppercase mb-1">Fecha y Hora de Ingreso</label>
          <input
            type="datetime-local"
            value={fechaIngreso}
            onChange={(e) => setFechaIngreso(e.target.value)}
            className="w-full border-2 border-purple-100 p-2.5 rounded-xl outline-none focus:border-purple-600 bg-white"
            required
          />
        </div>

        <div>
          <label className="block text-xs font-bold text-gray-700 uppercase mb-1">Groomer Asignado</label>
          <input
            type="text"
            placeholder="Ej: Carlos Pérez..."
            value={groomerAsignado}
            onChange={(e) => setGroomerAsignado(e.target.value)}
            className="w-full border-2 border-purple-100 p-2.5 rounded-xl outline-none focus:border-purple-600"
          />
        </div>

        <div>
          <label className="block text-xs font-bold text-gray-700 uppercase mb-2">Servicios Solicitados</label>
          <div className="flex flex-wrap gap-4">
            {['BAÑO', 'CORTE', 'CORTE DE UÑAS', 'LIMPIEZA DE OÍDOS'].map((serv) => (
              <label key={serv} className="flex items-center gap-2 text-sm text-gray-700 cursor-pointer">
                <input
                  type="checkbox"
                  checked={serviciosSeleccionados.includes(serv)}
                  onChange={() => handleCheckboxServicio(serv)}
                  className="w-4 h-4 text-purple-600 border-purple-300 rounded focus:ring-purple-500"
                />
                {serv}
              </label>
            ))}
          </div>
        </div>

        <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
          <div>
            <label className="block text-xs font-bold text-gray-700 uppercase mb-1">Estado de la Piel</label>
            <input
              type="text"
              placeholder="Ej: Sana, irritada, seca..."
              value={estadoPiel}
              onChange={(e) => setEstadoPiel(e.target.value)}
              className="w-full border-2 border-purple-100 p-2.5 rounded-xl outline-none focus:border-purple-600"
            />
          </div>
          <div>
            <label className="block text-xs font-bold text-gray-700 uppercase mb-1">Estado del Pelo</label>
            <input
              type="text"
              placeholder="Ej: Enredado, brilloso, suelto..."
              value={estadoPelo}
              onChange={(e) => setEstadoPelo(e.target.value)}
              className="w-full border-2 border-purple-100 p-2.5 rounded-xl outline-none focus:border-purple-600"
            />
          </div>
        </div>

        <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
          <div>
            <label className="block text-xs font-bold text-gray-700 uppercase mb-1">Temperamento</label>
            <select
              value={temperamento}
              onChange={(e) => setTemperamento(e.target.value)}
              className="w-full border-2 border-purple-100 p-2.5 rounded-xl outline-none focus:border-purple-600 bg-white"
            >
              <option value="TRANQUILO">Tranquilo</option>
              <option value="NERVIOSO">Nervioso</option>
              <option value="AGRESIVO">Agresivo</option>
              <option value="ASUSTADIZO">Asustadizo</option>
              <option value="JUGUETON">Juguetón</option>
            </select>
          </div>
          <div>
            <label className="block text-xs font-bold text-gray-700 uppercase mb-1">Precio ($)</label>
            <input
              type="number"
              step="0.01"
              placeholder="Ej: 20.00"
              value={precio}
              onChange={(e) => setPrecio(e.target.value)}
              className="w-full border-2 border-purple-100 p-2.5 rounded-xl outline-none focus:border-purple-600"
            />
          </div>
        </div>

        <div className="flex items-center gap-2 py-2">
          <input
            type="checkbox"
            id="tieneParasitos"
            checked={tieneParasitos}
            onChange={(e) => setTieneParasitos(e.target.checked)}
            className="w-4 h-4 text-purple-600 border-purple-300 rounded focus:ring-purple-500"
          />
          <label htmlFor="tieneParasitos" className="text-sm font-bold text-gray-700">
            ¿Presenta parásitos externos (pulgas/garrapatas)?
          </label>
        </div>

        <div>
          <label className="block text-xs font-bold text-gray-700 uppercase mb-1">Accesorios de Ingreso</label>
          <input
            type="text"
            placeholder="Ej: Collar antipulgas, pañoleta, arnés..."
            value={accesoriosIngreso}
            onChange={(e) => setAccesoriosIngreso(e.target.value)}
            className="w-full border-2 border-purple-100 p-2.5 rounded-xl outline-none focus:border-purple-600"
          />
        </div>

        <div>
          <label className="block text-xs font-bold text-gray-700 uppercase mb-1">Indicaciones del Cliente</label>
          <textarea
            placeholder="Corte específico solicitado por el tutor..."
            value={indicacionesCliente}
            onChange={(e) => setIndicacionesCliente(e.target.value)}
            className="w-full border-2 border-purple-100 p-2.5 rounded-xl outline-none focus:border-purple-600"
            rows={2}
          />
        </div>

        <div>
          <label className="block text-xs font-bold text-gray-700 uppercase mb-1">Observaciones Médicas / Generales</label>
          <textarea
            placeholder="Notas internas del groomer..."
            value={observaciones}
            onChange={(e) => setObservaciones(e.target.value)}
            className="w-full border-2 border-purple-100 p-2.5 rounded-xl outline-none focus:border-purple-600"
            rows={2}
          />
        </div>

        <button
          type="submit"
          disabled={loading || !mascotaId}
          className="w-full bg-purple-600 hover:bg-purple-700 text-white font-bold py-3 rounded-xl transition shadow-md cursor-pointer disabled:bg-gray-400"
        >
          {loading ? 'Registrando Ficha...' : 'Guardar Ficha de Grooming'}
        </button>
      </form>
    </section>
  );
}