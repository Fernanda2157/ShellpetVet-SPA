import { useState, useEffect } from 'react';
import { 
  aplicarVacunaAPI, 
  aplicarDesparasitacionAPI, 
  aplicarVitaminizacionAPI, 
  consultarCarnetIntegralAPI, 
  obtenerMascotasAPI 
} from '../services/preventiveService';
import type { CarnetItemRespuestaDTO } from '../types/preventive.types';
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

export function ModuloPreventiva() {
  const [clientes, setClientes] = useState<Cliente[]>([]);
  const [clienteIdSeleccionado, setClienteIdSeleccionado] = useState<string>('');
  
  const [mascotas, setMascotas] = useState<Mascota[]>([]);
  const [mascotasFiltradas, setMascotasFiltradas] = useState<Mascota[]>([]);
  const [mascotaIdSeleccionada, setMascotaIdSeleccionada] = useState<string>('');

  const [carnetIntegral, setCarnetIntegral] = useState<CarnetItemRespuestaDTO[]>([]);
  const [subVista, setSubVista] = useState<'vacuna' | 'desparasitacion' | 'vitamina' | 'carnet'>('vacuna');
  const [loading, setLoading] = useState(false);
  const [mensaje, setMensaje] = useState('');

  // Estados de Formulario: Vacuna
  const [nombreVacuna, setNombreVacuna] = useState('');
  const [loteVacuna, setLoteVacuna] = useState('');
  const [refuerzoVacuna, setRefuerzoVacuna] = useState('');
  const [vetVacuna, setVetVacuna] = useState('');
  const [obsVacuna, setObsVacuna] = useState('');

  // Estados de Formulario: Desparasitación
  const [tipoDesp, setTipoDesp] = useState<'INTERNA' | 'EXTERNA'>('INTERNA');
  const [productoDesp, setProductoDesp] = useState('');
  const [pesoDesp, setPesoDesp] = useState('');
  const [loteDesp, setLoteDesp] = useState('');
  const [refuerzoDesp, setRefuerzoDesp] = useState('');
  const [vetDesp, setVetDesp] = useState('');
  const [obsDesp, setObsDesp] = useState('');

  // Estados de Formulario: Vitaminización
  const [productoVit, setProductoVit] = useState('');
  const [pesoVit, setPesoVit] = useState('');
  const [loteVit, setLoteVit] = useState('');
  const [refuerzoVit, setRefuerzoVit] = useState('');
  const [vetVit, setVetVit] = useState('');
  const [obsVit, setObsVit] = useState('');

  // 1. Cargar Clientes y Mascotas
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

  // 2. Filtrar mascotas por cliente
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

  // 3. Cargar Carnet Integral cuando cambie la mascota o se elija la vista de carnet
  useEffect(() => {
    if (!mascotaIdSeleccionada) {
      setCarnetIntegral([]);
      return;
    }
    const cargarCarnet = async () => {
      try {
        const data = await consultarCarnetIntegralAPI(Number(mascotaIdSeleccionada));
        setCarnetIntegral(data);
      } catch (error) {
        console.error("Error al consultar carnet integral:", error);
        setCarnetIntegral([]);
      }
    };
    cargarCarnet();
  }, [mascotaIdSeleccionada, subVista]);

  // Handlers de Envíos
  const handleRegistrarVacuna = async (e: React.FormEvent) => {
    e.preventDefault();
    setLoading(true);
    setMensaje('');
    try {
      await aplicarVacunaAPI({
        mascotaId: Number(mascotaIdSeleccionada),
        nombreVacuna,
        numeroLote: loteVacuna || undefined,
        fechaProximoRefuerzo: refuerzoVacuna || undefined,
        veterinarioFirmante: vetVacuna || undefined,
        observaciones: obsVacuna || undefined,
      });
      setMensaje('¡Vacuna aplicada con éxito! 💉');
      setNombreVacuna(''); setLoteVacuna(''); setRefuerzoVacuna(''); setVetVacuna(''); setObsVacuna('');
    } catch (error) {
      alert("Error al registrar vacuna.");
    } finally { setLoading(false); }
  };

  const handleRegistrarDesparasitacion = async (e: React.FormEvent) => {
    e.preventDefault();
    setLoading(true);
    setMensaje('');
    try {
      await aplicarDesparasitacionAPI({
        mascotaId: Number(mascotaIdSeleccionada),
        tipo: tipoDesp,
        producto: productoDesp,
        pesoAnimal: pesoDesp ? Number(pesoDesp) : undefined,
        numeroLote: loteDesp || undefined,
        fechaProximaDosis: refuerzoDesp || undefined,
        veterinarioFirmante: vetDesp || undefined,
        observaciones: obsDesp || undefined,
      });
      setMensaje('¡Desparasitación registrada con éxito! 🐛');
      setProductoDesp(''); setPesoDesp(''); setLoteDesp(''); setRefuerzoDesp(''); setVetDesp(''); setObsDesp('');
    } catch (error) {
      alert("Error al registrar desparasitación.");
    } finally { setLoading(false); }
  };

  const handleRegistrarVitaminizacion = async (e: React.FormEvent) => {
    e.preventDefault();
    setLoading(true);
    setMensaje('');
    try {
      await aplicarVitaminizacionAPI({
        mascotaId: Number(mascotaIdSeleccionada),
        producto: productoVit,
        pesoAnimal: pesoVit ? Number(pesoVit) : undefined,
        numeroLote: loteVit || undefined,
        fechaProximaDosis: refuerzoVit || undefined,
        veterinarioFirmante: vetVit || undefined,
        observaciones: obsVit || undefined,
      });
      setMensaje('¡Vitaminización registrada con éxito! 💊');
      setProductoVit(''); setPesoVit(''); setLoteVit(''); setRefuerzoVit(''); setVetVit(''); setObsVit('');
    } catch (error) {
      alert("Error al registrar vitaminización.");
    } finally { setLoading(false); }
  };

  return (
    <div className="max-w-4xl mx-auto space-y-6">
      {/* Cabecera y Navegación de Pestañas */}
      <div className="bg-white p-6 rounded-2xl shadow-xl border border-purple-100 text-center">
        <h2 className="text-2xl font-bold text-purple-900 mb-1">Medicina Preventiva & Historial Integral</h2>
        <p className="text-sm text-gray-500 mb-4">Control de inmunización, desparasitación, vitaminas y carnet.</p>
        
        <div className="flex flex-wrap justify-center gap-2">
          <button onClick={() => setSubVista('vacuna')} className={`px-3 py-2 rounded-xl text-xs font-bold transition cursor-pointer ${subVista === 'vacuna' ? 'bg-purple-600 text-white shadow-md' : 'bg-purple-50 text-purple-700 hover:bg-purple-100'}`}>
            Aplicar Vacuna 💉
          </button>
          <button onClick={() => setSubVista('desparasitacion')} className={`px-3 py-2 rounded-xl text-xs font-bold transition cursor-pointer ${subVista === 'desparasitacion' ? 'bg-purple-600 text-white shadow-md' : 'bg-purple-50 text-purple-700 hover:bg-purple-100'}`}>
            Desparasitar 🐛
          </button>
          <button onClick={() => setSubVista('vitamina')} className={`px-3 py-2 rounded-xl text-xs font-bold transition cursor-pointer ${subVista === 'vitamina' ? 'bg-purple-600 text-white shadow-md' : 'bg-purple-50 text-purple-700 hover:bg-purple-100'}`}>
            Vitaminizar 💊
          </button>
          <button onClick={() => setSubVista('carnet')} className={`px-3 py-2 rounded-xl text-xs font-bold transition cursor-pointer ${subVista === 'carnet' ? 'bg-purple-600 text-white shadow-md' : 'bg-purple-50 text-purple-700 hover:bg-purple-100'}`}>
            Carnet Integral 📋
          </button>
        </div>
      </div>

      {/* Selectores de Cliente y Mascota */}
      <div className="bg-white p-6 rounded-2xl shadow-md border border-purple-100 grid grid-cols-1 md:grid-cols-2 gap-4">
        <div>
          <label className="block text-xs font-bold text-gray-700 uppercase mb-1">1. Cliente / Dueño</label>
          <select value={clienteIdSeleccionado} onChange={(e) => setClienteIdSeleccionado(e.target.value)} className="w-full border-2 border-purple-100 p-2.5 rounded-xl outline-none focus:border-purple-600 bg-purple-50 text-sm font-medium">
            <option value="" disabled>Selecciona un cliente...</option>
            {clientes.map((c) => (
              <option key={c.id} value={c.id}>{c.nombre} {c.apellido} (Telf: {c.telefono})</option>
            ))}
          </select>
        </div>
        <div>
          <label className="block text-xs font-bold text-gray-700 uppercase mb-1">2. Mascota</label>
          <select value={mascotaIdSeleccionada} onChange={(e) => setMascotaIdSeleccionada(e.target.value)} className="w-full border-2 border-purple-100 p-2.5 rounded-xl outline-none focus:border-purple-600 bg-purple-50 text-sm font-medium" disabled={mascotasFiltradas.length === 0}>
            {mascotasFiltradas.length === 0 ? (
              <option value="">Sin mascotas registradas</option>
            ) : (
              mascotasFiltradas.map((m) => (
                <option key={m.id} value={m.id}>🐾 {m.nombre} ({m.especie})</option>
              ))
            )}
          </select>
        </div>
      </div>

      {/* Mensaje Global */}
      {mensaje && (
        <div className="p-3 bg-emerald-100 border border-emerald-300 text-emerald-800 rounded-xl text-sm font-semibold text-center">
          {mensaje}
        </div>
      )}

      {/* Renderizado de Formularios o Carnet */}
      {subVista === 'vacuna' && (
        <section className="bg-white p-6 rounded-2xl shadow-xl border border-purple-100">
          <h3 className="text-xl font-bold text-purple-900 mb-4">Registrar Vacuna</h3>
          <form onSubmit={handleRegistrarVacuna} className="space-y-4">
            <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
              <div>
                <label className="block text-xs font-bold text-gray-700 uppercase mb-1">Nombre Vacuna *</label>
                <input type="text" placeholder="Ej: Séxtuple" value={nombreVacuna} onChange={(e) => setNombreVacuna(e.target.value)} className="w-full border-2 border-purple-100 p-2.5 rounded-xl outline-none" required />
              </div>
              <div>
                <label className="block text-xs font-bold text-gray-700 uppercase mb-1">Número de Lote</label>
                <input type="text" placeholder="Ej: LOTE-123" value={loteVacuna} onChange={(e) => setLoteVacuna(e.target.value)} className="w-full border-2 border-purple-100 p-2.5 rounded-xl outline-none" />
              </div>
            </div>
            <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
              <div>
                <label className="block text-xs font-bold text-gray-700 uppercase mb-1">Próximo Refuerzo</label>
                <input type="date" value={refuerzoVacuna} onChange={(e) => setRefuerzoVacuna(e.target.value)} className="w-full border-2 border-purple-100 p-2.5 rounded-xl outline-none" />
              </div>
              <div>
                <label className="block text-xs font-bold text-gray-700 uppercase mb-1">Veterinario Firmante</label>
                <input type="text" placeholder="Ej: Dr. Pérez" value={vetVacuna} onChange={(e) => setVetVacuna(e.target.value)} className="w-full border-2 border-purple-100 p-2.5 rounded-xl outline-none" />
              </div>
            </div>
            <div>
              <label className="block text-xs font-bold text-gray-700 uppercase mb-1">Observaciones</label>
              <textarea placeholder="Notas..." value={obsVacuna} onChange={(e) => setObsVacuna(e.target.value)} className="w-full border-2 border-purple-100 p-2.5 rounded-xl outline-none" rows={2} />
            </div>
            <button type="submit" disabled={loading || !mascotaIdSeleccionada} className="w-full bg-purple-600 hover:bg-purple-700 text-white font-bold py-3 rounded-xl transition cursor-pointer disabled:bg-gray-400">
              Guardar Vacuna
            </button>
          </form>
        </section>
      )}

      {subVista === 'desparasitacion' && (
        <section className="bg-white p-6 rounded-2xl shadow-xl border border-purple-100">
          <h3 className="text-xl font-bold text-purple-900 mb-4">Registrar Desparasitación</h3>
          <form onSubmit={handleRegistrarDesparasitacion} className="space-y-4">
            <div className="grid grid-cols-1 md:grid-cols-3 gap-4">
              <div>
                <label className="block text-xs font-bold text-gray-700 uppercase mb-1">Tipo *</label>
                <select value={tipoDesp} onChange={(e) => setTipoDesp(e.target.value as 'INTERNA' | 'EXTERNA')} className="w-full border-2 border-purple-100 p-2.5 rounded-xl outline-none bg-white">
                  <option value="INTERNA">Interna</option>
                  <option value="EXTERNA">Externa</option>
                </select>
              </div>
              <div>
                <label className="block text-xs font-bold text-gray-700 uppercase mb-1">Producto *</label>
                <input type="text" placeholder="Ej: Drontal Plus" value={productoDesp} onChange={(e) => setProductoDesp(e.target.value)} className="w-full border-2 border-purple-100 p-2.5 rounded-xl outline-none" required />
              </div>
              <div>
                <label className="block text-xs font-bold text-gray-700 uppercase mb-1">Peso Animal (kg)</label>
                <input type="number" step="0.1" placeholder="Ej: 12.5" value={pesoDesp} onChange={(e) => setPesoDesp(e.target.value)} className="w-full border-2 border-purple-100 p-2.5 rounded-xl outline-none" />
              </div>
            </div>
            <div className="grid grid-cols-1 md:grid-cols-3 gap-4">
              <div>
                <label className="block text-xs font-bold text-gray-700 uppercase mb-1">Lote</label>
                <input type="text" placeholder="Lote..." value={loteDesp} onChange={(e) => setLoteDesp(e.target.value)} className="w-full border-2 border-purple-100 p-2.5 rounded-xl outline-none" />
              </div>
              <div>
                <label className="block text-xs font-bold text-gray-700 uppercase mb-1">Próxima Dosis</label>
                <input type="date" value={refuerzoDesp} onChange={(e) => setRefuerzoDesp(e.target.value)} className="w-full border-2 border-purple-100 p-2.5 rounded-xl outline-none" />
              </div>
              <div>
                <label className="block text-xs font-bold text-gray-700 uppercase mb-1">Veterinario</label>
                <input type="text" placeholder="Dr..." value={vetDesp} onChange={(e) => setVetDesp(e.target.value)} className="w-full border-2 border-purple-100 p-2.5 rounded-xl outline-none" />
              </div>
            </div>
            <div>
              <label className="block text-xs font-bold text-gray-700 uppercase mb-1">Observaciones</label>
              <textarea placeholder="Notas..." value={obsDesp} onChange={(e) => setObsDesp(e.target.value)} className="w-full border-2 border-purple-100 p-2.5 rounded-xl outline-none" rows={2} />
            </div>
            <button type="submit" disabled={loading || !mascotaIdSeleccionada} className="w-full bg-purple-600 hover:bg-purple-700 text-white font-bold py-3 rounded-xl transition cursor-pointer disabled:bg-gray-400">
              Guardar Desparasitación
            </button>
          </form>
        </section>
      )}

      {subVista === 'vitamina' && (
        <section className="bg-white p-6 rounded-2xl shadow-xl border border-purple-100">
          <h3 className="text-xl font-bold text-purple-900 mb-4">Registrar Vitaminización</h3>
          <form onSubmit={handleRegistrarVitaminizacion} className="space-y-4">
            <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
              <div>
                <label className="block text-xs font-bold text-gray-700 uppercase mb-1">Producto Vitamínico *</label>
                <input type="text" placeholder="Ej: Vimin Complex" value={productoVit} onChange={(e) => setProductoVit(e.target.value)} className="w-full border-2 border-purple-100 p-2.5 rounded-xl outline-none" required />
              </div>
              <div>
                <label className="block text-xs font-bold text-gray-700 uppercase mb-1">Peso Animal (kg)</label>
                <input type="number" step="0.1" placeholder="Ej: 12.5" value={pesoVit} onChange={(e) => setPesoVit(e.target.value)} className="w-full border-2 border-purple-100 p-2.5 rounded-xl outline-none" />
              </div>
            </div>
            <div className="grid grid-cols-1 md:grid-cols-3 gap-4">
              <div>
                <label className="block text-xs font-bold text-gray-700 uppercase mb-1">Lote</label>
                <input type="text" placeholder="Lote..." value={loteVit} onChange={(e) => setLoteVit(e.target.value)} className="w-full border-2 border-purple-100 p-2.5 rounded-xl outline-none" />
              </div>
              <div>
                <label className="block text-xs font-bold text-gray-700 uppercase mb-1">Próxima Dosis</label>
                <input type="date" value={refuerzoVit} onChange={(e) => setRefuerzoVit(e.target.value)} className="w-full border-2 border-purple-100 p-2.5 rounded-xl outline-none" />
              </div>
              <div>
                <label className="block text-xs font-bold text-gray-700 uppercase mb-1">Veterinario</label>
                <input type="text" placeholder="Dr..." value={vetVit} onChange={(e) => setVetVit(e.target.value)} className="w-full border-2 border-purple-100 p-2.5 rounded-xl outline-none" />
              </div>
            </div>
            <div>
              <label className="block text-xs font-bold text-gray-700 uppercase mb-1">Observaciones</label>
              <textarea placeholder="Notas..." value={obsVit} onChange={(e) => setObsVit(e.target.value)} className="w-full border-2 border-purple-100 p-2.5 rounded-xl outline-none" rows={2} />
            </div>
            <button type="submit" disabled={loading || !mascotaIdSeleccionada} className="w-full bg-purple-600 hover:bg-purple-700 text-white font-bold py-3 rounded-xl transition cursor-pointer disabled:bg-gray-400">
              Guardar Vitaminización
            </button>
          </form>
        </section>
      )}

      {subVista === 'carnet' && (
        <section className="bg-white p-6 rounded-2xl shadow-xl border border-purple-100">
          <h3 className="text-xl font-bold text-purple-900 mb-4">Carnet Histórico Integral 📋</h3>
          {carnetIntegral.length === 0 ? (
            <div className="p-4 bg-purple-50 rounded-xl text-center text-gray-500 text-sm">
              No hay registros preventivos para esta mascota.
            </div>
          ) : (
            <div className="space-y-4">
              {carnetIntegral.map((item) => (
                <div key={`${item.tipoProcedimiento}-${item.id}`} className="border border-purple-200 rounded-xl p-4 bg-white shadow-sm hover:shadow-md transition">
                  <div className="flex flex-wrap justify-between items-center border-b border-purple-100 pb-2 mb-3">
                    <span className="font-bold text-purple-900 text-base">
                      {item.tipoProcedimiento === 'VACUNA' && '💉 Vacuna: '}
                      {item.tipoProcedimiento.includes('DESPARASITACION') && '🐛 Desparasitación: '}
                      {item.tipoProcedimiento === 'VITAMINIZACION' && '💊 Vitamina: '}
                      {item.nombreProducto}
                    </span>
                    <span className="text-xs bg-purple-100 text-purple-800 font-semibold px-2.5 py-1 rounded-full">
                      {item.tipoProcedimiento}
                    </span>
                  </div>
                  <div className="grid grid-cols-1 md:grid-cols-3 gap-2 text-sm text-gray-700 mb-2">
                    <div><strong className="text-gray-900">Aplicación:</strong> {new Date(item.fechaAplicacion).toLocaleString()}</div>
                    <div><strong className="text-gray-900">Próxima Dosis:</strong> {item.fechaProximoRefuerzo || 'No programada'}</div>
                    <div><strong className="text-gray-900">Peso:</strong> {item.pesoAnimal ? `${item.pesoAnimal} kg` : 'N/A'}</div>
                    <div className="md:col-span-2"><strong className="text-gray-900">Veterinario:</strong> {item.veterinarioFirmante}</div>
                    <div><strong className="text-gray-900">Lote:</strong> {item.numeroLote || 'STD'}</div>
                  </div>
                  {item.observaciones && (
                    <div className="text-xs text-gray-600 bg-gray-50 p-2.5 rounded-lg mt-2">
                      <strong>Observaciones:</strong> {item.observaciones}
                    </div>
                  )}
                </div>
              ))}
            </div>
          )}
        </section>
      )}
    </div>
  );
}