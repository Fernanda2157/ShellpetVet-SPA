import { useState, useEffect } from 'react';
import { registrarMascotaAPI } from '../services/petService';
import { obtenerClientesAPI } from '../../customer/services/customerService';

interface Props {
  clienteIdPreseleccionado?: number | null;
}

interface Cliente {
  id: number;
  nombre: string;
  apellido?: string;
  // Agrega aquí otras propiedades si las devuelve tu API (ej. telefono)
}

export function FormPet({ clienteIdPreseleccionado }: Props) {
  const [clientes, setClientes] = useState<Cliente[]>([]);
  const [clienteId, setClienteId] = useState(clienteIdPreseleccionado?.toString() || '');
  const [nombre, setNombre] = useState('');
  const [especie, setEspecie] = useState('PERRO');
  const [raza, setRaza] = useState('');
  const [fechaNacimiento, setFechaNacimiento] = useState('');
  const [sexo, setSexo] = useState('Macho');
  const [esterilizado, setEsterilizado] = useState(false);
  const [tipoManto, setTipoManto] = useState('');
  const [observacionesMedicas, setObservacionesMedicas] = useState('');
  
  const [loading, setLoading] = useState(false);
  const [mensaje, setMensaje] = useState('');

  // Cargar la lista de clientes al abrir el formulario
  useEffect(() => {
    const cargarClientes = async () => {
      try {
        const data = await obtenerClientesAPI();
        setClientes(data);
        // Si no hay cliente preseleccionado y la lista no está vacía, puedes asignar el primero por defecto
        if (!clienteId && data.length > 0) {
          setClienteId(data[0].id.toString());
        }
      } catch (error) {
        console.error("Error al cargar la lista de clientes:", error);
      }
    };
    cargarClientes();
  }, []);

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault();
    setLoading(true);
    setMensaje('');

    try {
      const mascotaCreada = await registrarMascotaAPI({
        clienteId: Number(clienteId),
        nombre,
        especie,
        raza,
        fechaNacimiento: fechaNacimiento || undefined,
        sexo,
        esterilizado,
        tipoManto,
        observacionesMedicas
      });

      setMensaje(`¡Mascota '${mascotaCreada.nombre}' registrada con éxito (ID #${mascotaCreada.id})! 🐾`);
      
      // Limpiar campos específicos de la mascota
      setNombre('');
      setRaza('');
      setFechaNacimiento('');
      setTipoManto('');
      setObservacionesMedicas('');
      setEsterilizado(false);
    } catch (error) {
      console.error("Error al registrar mascota:", (error as any).response?.data || error);
      alert("Error al guardar la mascota. Verifica los campos obligatorios.");
    } finally {
      setLoading(false);
    }
  };

  return (
    <section className="bg-white p-6 rounded-2xl shadow-xl border border-purple-100 max-w-xl mx-auto">
      <h2 className="text-2xl font-bold text-purple-900 mb-1">Registro de Mascotas</h2>
      <p className="text-sm text-gray-500 mb-6">Selecciona al cliente tutor y registra su mascota.</p>

      {mensaje && (
        <div className="mb-4 p-3 bg-emerald-100 border border-emerald-300 text-emerald-800 rounded-xl text-sm font-semibold">
          {mensaje}
        </div>
      )}

      <form onSubmit={handleSubmit} className="space-y-4">
        <div>
          <label className="block text-xs font-bold text-gray-700 uppercase mb-1">Cliente Tutor</label>
          <select
            value={clienteId}
            onChange={(e) => setClienteId(e.target.value)}
            className="w-full border-2 border-purple-100 p-2.5 rounded-xl outline-none focus:border-purple-600 bg-purple-50"
            required
          >
            <option value="" disabled>Selecciona un cliente...</option>
            {clientes.map((c) => (
              <option key={c.id} value={c.id}>
                {c.nombre} {c.apellido || ''} (ID: #{c.id})
              </option>
            ))}
          </select>
        </div>

        <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
          <div>
            <label className="block text-xs font-bold text-gray-700 uppercase mb-1">Nombre de la Mascota</label>
            <input
              type="text"
              placeholder="Ej: Max"
              value={nombre}
              onChange={(e) => setNombre(e.target.value)}
              className="w-full border-2 border-purple-100 p-2.5 rounded-xl outline-none focus:border-purple-600"
              required
            />
          </div>
          <div>
            <label className="block text-xs font-bold text-gray-700 uppercase mb-1">Especie</label>
            <select
              value={especie}
              onChange={(e) => setEspecie(e.target.value)}
              className="w-full border-2 border-purple-100 p-2.5 rounded-xl outline-none focus:border-purple-600 bg-white"
            >
              <option value="PERRO">PERRO</option>
              <option value="GATO">GATO</option>
              <option value="OTRO">OTRO</option>
            </select>
          </div>
        </div>

        <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
          <div>
            <label className="block text-xs font-bold text-gray-700 uppercase mb-1">Raza</label>
            <input
              type="text"
              placeholder="Ej: Labrador / Mestizo"
              value={raza}
              onChange={(e) => setRaza(e.target.value)}
              className="w-full border-2 border-purple-100 p-2.5 rounded-xl outline-none focus:border-purple-600"
            />
          </div>
          <div>
            <label className="block text-xs font-bold text-gray-700 uppercase mb-1">Sexo</label>
            <select
              value={sexo}
              onChange={(e) => setSexo(e.target.value)}
              className="w-full border-2 border-purple-100 p-2.5 rounded-xl outline-none focus:border-purple-600 bg-white"
            >
              <option value="Macho">Macho</option>
              <option value="Hembra">Hembra</option>
            </select>
          </div>
        </div>

        <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
          <div>
            <label className="block text-xs font-bold text-gray-700 uppercase mb-1">Fecha de Nacimiento</label>
            <input
              type="date"
              value={fechaNacimiento}
              onChange={(e) => setFechaNacimiento(e.target.value)}
              className="w-full border-2 border-purple-100 p-2.5 rounded-xl outline-none focus:border-purple-600 bg-white"
            />
          </div>
          <div>
            <label className="block text-xs font-bold text-gray-700 uppercase mb-1">Tipo de Manto</label>
            <input
              type="text"
              placeholder="Ej: Corto / Largo / Doble"
              value={tipoManto}
              onChange={(e) => setTipoManto(e.target.value)}
              className="w-full border-2 border-purple-100 p-2.5 rounded-xl outline-none focus:border-purple-600"
            />
          </div>
        </div>

        <div className="flex items-center gap-2 py-2">
          <input
            type="checkbox"
            id="esterilizado"
            checked={esterilizado}
            onChange={(e) => setEsterilizado(e.target.checked)}
            className="w-4 h-4 text-purple-600 border-purple-300 rounded focus:ring-purple-500"
          />
          <label htmlFor="esterilizado" className="text-sm font-bold text-gray-700">
            ¿Está esterilizado / castrado?
          </label>
        </div>

        <div>
          <label className="block text-xs font-bold text-gray-700 uppercase mb-1">Observaciones Médicas</label>
          <textarea
            placeholder="Alergias, condiciones especiales..."
            value={observacionesMedicas}
            onChange={(e) => setObservacionesMedicas(e.target.value)}
            className="w-full border-2 border-purple-100 p-2.5 rounded-xl outline-none focus:border-purple-600"
            rows={2}
          />
        </div>

        <button
          type="submit"
          disabled={loading}
          className="w-full bg-purple-600 hover:bg-purple-700 text-white font-bold py-3 rounded-xl transition shadow-md cursor-pointer disabled:bg-gray-400"
        >
          {loading ? 'Guardando Mascota...' : 'Registrar Mascota'}
        </button>
      </form>
    </section>
  );
}