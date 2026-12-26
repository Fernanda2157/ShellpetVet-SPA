import { useState } from 'react';
import { registrarClienteAPI } from '../services/customerService';

interface Props {
  onClienteGuardado: (id: number, nombreCompleto: string) => void;
}

export function FormCustomer({ onClienteGuardado }: Props) {
  const [nombre, setNombre] = useState('');
  const [apellido, setApellido] = useState('');
  const [telefono, setTelefono] = useState('');
  const [direccion, setDireccion] = useState('');
  const [email, setEmail] = useState('');
  
  const [loading, setLoading] = useState(false);
  const [mensaje, setMensaje] = useState('');

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault();
    setLoading(true);
    setMensaje('');

    try {
      const clienteCreado = await registrarClienteAPI({
        nombre,
        apellido,
        telefono,
        direccion,
        email
      });

      const idGenerado = clienteCreado.id;
      setMensaje(`¡Cliente '${nombre} ${apellido}' registrado con éxito (ID #${idGenerado})! 🎉`);
      onClienteGuardado(idGenerado, `${nombre} ${apellido}`);

      // Limpiar campos
      setNombre('');
      setApellido('');
      setTelefono('');
      setDireccion('');
      setEmail('');
    } catch (error: any) {
      console.error("Error al registrar cliente:", error.response?.data || error);
      alert("Error al guardar el cliente. Revisa que los campos obligatorios (nombre, apellido, teléfono) estén llenos.");
    } finally {
      setLoading(false);
    }
  };

  return (
    <section className="bg-white p-6 rounded-2xl shadow-xl border border-purple-100 max-w-xl mx-auto">
      <h2 className="text-2xl font-bold text-purple-900 mb-1">Registro de Clientes (Dueños)</h2>
      <p className="text-sm text-gray-500 mb-6">Ingresa los datos del cliente para enlazarlos posteriormente con sus mascotas.</p>

      {mensaje && (
        <div className="mb-4 p-3 bg-emerald-100 border border-emerald-300 text-emerald-800 rounded-xl text-sm font-semibold">
          {mensaje}
        </div>
      )}

      <form onSubmit={handleSubmit} className="space-y-4">
        <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
          <div>
            <label className="block text-xs font-bold text-gray-700 uppercase mb-1">Nombre</label>
            <input
              type="text"
              placeholder="Ej: Juan"
              value={nombre}
              onChange={(e) => setNombre(e.target.value)}
              className="w-full border-2 border-purple-100 p-2.5 rounded-xl outline-none focus:border-purple-600"
              required
            />
          </div>
          <div>
            <label className="block text-xs font-bold text-gray-700 uppercase mb-1">Apellido</label>
            <input
              type="text"
              placeholder="Ej: Pérez"
              value={apellido}
              onChange={(e) => setApellido(e.target.value)}
              className="w-full border-2 border-purple-100 p-2.5 rounded-xl outline-none focus:border-purple-600"
              required
            />
          </div>
        </div>

        <div>
          <label className="block text-xs font-bold text-gray-700 uppercase mb-1">Teléfono de Contacto</label>
          <input
            type="text"
            placeholder="Ej: 0987417476"
            value={telefono}
            onChange={(e) => setTelefono(e.target.value)}
            className="w-full border-2 border-purple-100 p-2.5 rounded-xl outline-none focus:border-purple-600"
            required
          />
        </div>

        <div>
          <label className="block text-xs font-bold text-gray-700 uppercase mb-1">Correo Electrónico</label>
          <input
            type="email"
            placeholder="Ej: juan@email.com"
            value={email}
            onChange={(e) => setEmail(e.target.value)}
            className="w-full border-2 border-purple-100 p-2.5 rounded-xl outline-none focus:border-purple-600"
          />
        </div>

        <div>
          <label className="block text-xs font-bold text-gray-700 uppercase mb-1">Dirección</label>
          <input
            type="text"
            placeholder="Ej: Machachi - La Primavera"
            value={direccion}
            onChange={(e) => setDireccion(e.target.value)}
            className="w-full border-2 border-purple-100 p-2.5 rounded-xl outline-none focus:border-purple-600"
          />
        </div>

        <button
          type="submit"
          disabled={loading}
          className="w-full bg-purple-600 hover:bg-purple-700 text-white font-bold py-3 rounded-xl transition shadow-md cursor-pointer disabled:bg-gray-400"
        >
          {loading ? 'Guardando en Base de Datos...' : 'Guardar Cliente'}
        </button>
      </form>
    </section>
  );
}