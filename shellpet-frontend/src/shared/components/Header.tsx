interface HeaderProps {
  moduloActivo: string;
  onCambiarModulo: (modulo: 'customer' | 'pet' | 'grooming' | 'inventory' | 'preventive') => void;
}

export function Header({ moduloActivo, onCambiarModulo }: HeaderProps) {
  return (
    <>
      {/* Banner de Expectativa */}
      <div className="bg-purple-900 text-purple-200 text-xs text-center py-2 font-semibold tracking-wider uppercase">
        ✨ Próximamente Gran Reinauguración • EVOLUCIONAMOS POR Y PARA ELLOS ✨
      </div>

      {/* Header Corporativo */}
      <header className="bg-purple-600 text-white shadow-lg p-5">
        <div className="max-w-7xl mx-auto flex flex-col md:flex-row justify-between items-center gap-4">
          <div>
            <h1 className="text-3xl font-extrabold tracking-wide">
              SHELLPET <span className="text-yellow-300">Vet&SPA</span>
            </h1>
            <p className="text-xs text-purple-200 font-medium">Machachi - La Primavera</p>
          </div>
          
          {/* Navegación Modular */}
          <nav className="flex flex-wrap gap-2">
            <button
              onClick={() => onCambiarModulo('customer')}
              className={`px-3 py-1.5 rounded-xl text-xs font-bold transition cursor-pointer ${
                moduloActivo === 'customer' ? 'bg-yellow-400 text-purple-950' : 'bg-purple-800 text-white'
              }`}
            >
              Clientes
            </button>
            <button
              onClick={() => onCambiarModulo('pet')}
              className={`px-3 py-1.5 rounded-xl text-xs font-bold transition cursor-pointer ${
                moduloActivo === 'pet' ? 'bg-yellow-400 text-purple-950' : 'bg-purple-800 text-white'
              }`}
            >
              Mascotas
            </button>
            <button
              onClick={() => onCambiarModulo('grooming')}
              className={`px-3 py-1.5 rounded-xl text-xs font-bold transition cursor-pointer ${
                moduloActivo === 'grooming' ? 'bg-yellow-400 text-purple-950' : 'bg-purple-800 text-white'
              }`}
            >
              Grooming
            </button>
            <button
              onClick={() => onCambiarModulo('inventory')}
              className={`px-3 py-1.5 rounded-xl text-xs font-bold transition cursor-pointer ${
                moduloActivo === 'inventory' ? 'bg-yellow-400 text-purple-950' : 'bg-purple-800 text-white'
              }`}
            >
              Inventario & Commerce
            </button>
            <button
              onClick={() => onCambiarModulo('preventive')}
              className={`px-3 py-1.5 rounded-xl text-xs font-bold transition cursor-pointer ${
                moduloActivo === 'preventive' ? 'bg-yellow-400 text-purple-950' : 'bg-purple-800 text-white'
              }`}
            >
              Medicina Preventiva
            </button>
          </nav>
        </div>
      </header>
    </>
  );
}