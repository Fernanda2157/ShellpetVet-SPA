import { useState } from 'react';
import { Header } from './shared/components/Header';
import { FormCustomer } from './modules/customer/components/FormCustomer';
import { FormPet } from './modules/pet/components/FormPet';
import { FormGrooming } from './modules/grooming/components/FormGrooming';
import { HistorialGrooming } from './modules/grooming/components/HistorialGrooming';
import { ModuloPreventiva } from './modules/preventive_medicien/components/ModuloPreventiva';
import { ModuloInventarioCommerce } from './modules/inventory_commerce/components/ModuloInventarioCommerce';

export function App() {
  const [moduloActivo, setModuloActivo] = useState<'customer' | 'pet' | 'grooming' | 'inventory' | 'preventive'>('customer');
  const [ultimoClienteId, setUltimoClienteId] = useState<number | null>(null);
  const [subVistaGrooming, setSubVistaGrooming] = useState<'registro' | 'historial'>('registro');

  return (
    <div className="min-h-screen bg-purple-50 text-gray-800 font-sans pb-12">
      <Header moduloActivo={moduloActivo} onCambiarModulo={setModuloActivo} />

      <main className="max-w-6xl mx-auto mt-8 px-4">
        {moduloActivo === 'customer' && (
          <FormCustomer onClienteGuardado={(id) => setUltimoClienteId(id)} />
        )}

        {moduloActivo === 'pet' && (
          <FormPet clienteIdPreseleccionado={ultimoClienteId} />
        )}

        {moduloActivo === 'grooming' && (
          <div className="space-y-6">
            <div className="bg-white p-6 rounded-2xl shadow-xl border border-purple-100 text-center max-w-2xl mx-auto">
              <h2 className="text-2xl font-bold text-purple-900 mb-1">Módulo de Peluquería & Grooming</h2>
              <p className="text-sm text-gray-500 mb-4">Historial y citas de peluquería.</p>
              
              <div className="flex justify-center gap-2">
                <button
                  onClick={() => setSubVistaGrooming('registro')}
                  className={`px-4 py-2 rounded-xl text-sm font-bold transition cursor-pointer ${
                    subVistaGrooming === 'registro'
                      ? 'bg-purple-600 text-white shadow-md'
                      : 'bg-purple-50 text-purple-700 hover:bg-purple-100'
                  }`}
                >
                  Registrar Ficha ✂️
                </button>
                <button
                  onClick={() => setSubVistaGrooming('historial')}
                  className={`px-4 py-2 rounded-xl text-sm font-bold transition cursor-pointer ${
                    subVistaGrooming === 'historial'
                      ? 'bg-purple-600 text-white shadow-md'
                      : 'bg-purple-50 text-purple-700 hover:bg-purple-100'
                  }`}
                >
                  Ver Historial 📋
                </button>
              </div>
            </div>

            {subVistaGrooming === 'registro' ? (
              <FormGrooming />
            ) : (
              <HistorialGrooming />
            )}
          </div>
        )}

        {moduloActivo === 'inventory' && (
          <ModuloInventarioCommerce />
        )}

        {moduloActivo === 'preventive' && (
          <ModuloPreventiva />
        )}
      </main>
    </div>
  );
}

export default App;