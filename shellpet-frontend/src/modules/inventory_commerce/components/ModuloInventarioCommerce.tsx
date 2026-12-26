import { useState, useEffect } from 'react';
import { listarProductosAPI, registrarProductoAPI, obtenerProductosEstrellaAPI } from '../services/inventoryService';
import type { ProductoRespuestaDTO, ReporteVentasDTO } from '../types/inventory.types';

export function ModuloInventarioCommerce() {
  const [subVista, setSubVista] = useState<'productos' | 'registrar' | 'reportes'>('productos');
  const [productos, setProductos] = useState<ProductoRespuestaDTO[]>([]);
  const [reporteEstrella, setReporteEstrella] = useState<ReporteVentasDTO[]>([]);
  const [loading, setLoading] = useState(false);
  const [mensaje, setMensaje] = useState('');

  // Formulario de Registro Base
  const [nombre, setNombre] = useState('');
  const [codigoBarras, setCodigoBarras] = useState('');
  const [descripcion, setDescripcion] = useState('');
  const [precioCompra, setPrecioCompra] = useState('');
  const [precioVenta, setPrecioVenta] = useState('');
  const [stockMinimo, setStockMinimo] = useState('5');
  const [esInsumoMedico, setEsInsumoMedico] = useState(false);

  // Estados específicos para el Lote (Solo si es insumo médico)
  const [numeroLote, setNumeroLote] = useState('');
  const [fechaCaducidad, setFechaCaducidad] = useState('');
  const [cantidadInicial, setCantidadInicial] = useState('10');

  const cargarDatos = async () => {
    setLoading(true);
    try {
      const dataProductos = await listarProductosAPI();
      setProductos(dataProductos);
      const dataReporte = await obtenerProductosEstrellaAPI();
      setReporteEstrella(dataReporte);
    } catch (error) {
      console.error("Error al cargar datos del inventario:", error);
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    cargarDatos();
  }, []);

  const handleRegistrar = async (e: React.FormEvent) => {
    e.preventDefault();
    setLoading(true);
    setMensaje('');
    try {
      await registrarProductoAPI({
        nombre,
        codigoBarras: codigoBarras || undefined,
        descripcion: descripcion || undefined,
        precioCompra: Number(precioCompra),
        precioVenta: Number(precioVenta),
        stockMinimo: Number(stockMinimo),
        esInsumoMedico,
        // Si es insumo médico, mandamos los datos del lote; si no, van undefined
        numeroLote: esInsumoMedico ? numeroLote : undefined,
        fechaCaducidad: esInsumoMedico && fechaCaducidad ? fechaCaducidad : undefined,
        cantidadInicial: esInsumoMedico ? Number(cantidadInicial) : undefined,
      });

      setMensaje('¡Producto registrado con éxito! 📦');
      
      // Limpiar formulario
      setNombre(''); setCodigoBarras(''); setDescripcion(''); 
      setPrecioCompra(''); setPrecioVenta(''); setStockMinimo('5'); 
      setEsInsumoMedico(false); setNumeroLote(''); setFechaCaducidad(''); setCantidadInicial('10');
      
      cargarDatos();
    } catch (error) {
      alert("Error al registrar el producto. Verifica los datos.");
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="max-w-5xl mx-auto space-y-6">
      <div className="bg-white p-6 rounded-2xl shadow-xl border border-purple-100 text-center">
        <h2 className="text-2xl font-bold text-purple-900 mb-1">Inventario & Commerce 📦</h2>
        <p className="text-sm text-gray-500 mb-4">Control de stock, productos, insumos médicos y análisis de ventas.</p>
        
        <div className="flex flex-wrap justify-center gap-2">
          <button
            onClick={() => setSubVista('productos')}
            className={`px-4 py-2 rounded-xl text-sm font-bold transition cursor-pointer ${
              subVista === 'productos' ? 'bg-purple-600 text-white shadow-md' : 'bg-purple-50 text-purple-700 hover:bg-purple-100'
            }`}
          >
            Catálogo y Stock 🏷️
          </button>
          <button
            onClick={() => setSubVista('registrar')}
            className={`px-4 py-2 rounded-xl text-sm font-bold transition cursor-pointer ${
              subVista === 'registrar' ? 'bg-purple-600 text-white shadow-md' : 'bg-purple-50 text-purple-700 hover:bg-purple-100'
            }`}
          >
            Registrar Producto ➕
          </button>
          <button
            onClick={() => setSubVista('reportes')}
            className={`px-4 py-2 rounded-xl text-sm font-bold transition cursor-pointer ${
              subVista === 'reportes' ? 'bg-purple-600 text-white shadow-md' : 'bg-purple-50 text-purple-700 hover:bg-purple-100'
            }`}
          >
            Productos Estrella (Ventas) 📊
          </button>
        </div>
      </div>

      {mensaje && (
        <div className="p-3 bg-emerald-100 border border-emerald-300 text-emerald-800 rounded-xl text-sm font-semibold text-center">
          {mensaje}
        </div>
      )}

      {subVista === 'productos' && (
        <section className="bg-white p-6 rounded-2xl shadow-xl border border-purple-100">
          <h3 className="text-xl font-bold text-purple-900 mb-4">Listado de Productos e Insumos</h3>
          {productos.length === 0 ? (
            <div className="p-4 bg-purple-50 rounded-xl text-center text-gray-500 text-sm">
              No hay productos registrados en el inventario. Haz clic en "Registrar Producto" para agregar uno.
            </div>
          ) : (
            <div className="overflow-x-auto">
              <table className="w-full text-left border-collapse">
                <thead>
                  <tr className="border-b border-purple-100 text-xs font-bold text-purple-900 uppercase">
                    <th className="p-3">Nombre</th>
                    <th className="p-3">Código / Tipo</th>
                    <th className="p-3">Stock Actual</th>
                    <th className="p-3">Precio Venta</th>
                    <th className="p-3 text-center">Estado</th>
                  </tr>
                </thead>
                <tbody className="divide-y divide-purple-50 text-sm">
                  {productos.map((prod) => (
                    <tr key={prod.id} className="hover:bg-purple-50/50 transition">
                      <td className="p-3 font-semibold text-gray-900">
                        {prod.nombre}
                        {prod.esInsumoMedico && <span className="ml-2 text-xs bg-blue-100 text-blue-800 px-2 py-0.5 rounded-md">Médico</span>}
                      </td>
                      <td className="p-3 text-gray-600">{prod.codigoBarras || 'N/A'}</td>
                      <td className="p-3">
                        <span className={`font-bold ${prod.alertaStockBajo ? 'text-red-600' : 'text-gray-800'}`}>
                          {prod.stockTotal} un.
                        </span>
                        <span className="text-xs text-gray-400 block">Mín: {prod.stockMinimo}</span>
                      </td>
                      <td className="p-3 font-medium text-emerald-700">${prod.precioVenta.toFixed(2)}</td>
                      <td className="p-3 text-center">
                        {prod.alertaStockBajo ? (
                          <span className="bg-red-100 text-red-700 font-semibold text-xs px-2.5 py-1 rounded-full">
                            ⚠️ Stock Bajo
                          </span>
                        ) : (
                          <span className="bg-emerald-100 text-emerald-700 font-semibold text-xs px-2.5 py-1 rounded-full">
                            Óptimo
                          </span>
                        )}
                      </td>
                    </tr>
                  ))}
                </tbody>
              </table>
            </div>
          )}
        </section>
      )}

      {subVista === 'registrar' && (
        <section className="bg-white p-6 rounded-2xl shadow-xl border border-purple-100">
          <h3 className="text-xl font-bold text-purple-900 mb-4">Registrar Nuevo Producto</h3>
          <form onSubmit={handleRegistrar} className="space-y-4">
            <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
              <div>
                <label className="block text-xs font-bold text-gray-700 uppercase mb-1">Nombre del Producto *</label>
                <input type="text" placeholder="Ej: Drontal Plus / Alimento Royal Canin" value={nombre} onChange={(e) => setNombre(e.target.value)} className="w-full border-2 border-purple-100 p-2.5 rounded-xl outline-none" required />
              </div>
              <div>
                <label className="block text-xs font-bold text-gray-700 uppercase mb-1">Código de Barras</label>
                <input type="text" placeholder="Ej: 786123456789" value={codigoBarras} onChange={(e) => setCodigoBarras(e.target.value)} className="w-full border-2 border-purple-100 p-2.5 rounded-xl outline-none" />
              </div>
            </div>

            <div className="grid grid-cols-1 md:grid-cols-3 gap-4">
              <div>
                <label className="block text-xs font-bold text-gray-700 uppercase mb-1">Precio Compra ($) *</label>
                <input type="number" step="0.01" placeholder="0.00" value={precioCompra} onChange={(e) => setPrecioCompra(e.target.value)} className="w-full border-2 border-purple-100 p-2.5 rounded-xl outline-none" required />
              </div>
              <div>
                <label className="block text-xs font-bold text-gray-700 uppercase mb-1">Precio Venta ($) *</label>
                <input type="number" step="0.01" placeholder="0.00" value={precioVenta} onChange={(e) => setPrecioVenta(e.target.value)} className="w-full border-2 border-purple-100 p-2.5 rounded-xl outline-none" required />
              </div>
              <div>
                <label className="block text-xs font-bold text-gray-700 uppercase mb-1">Stock Mínimo</label>
                <input type="number" placeholder="5" value={stockMinimo} onChange={(e) => setStockMinimo(e.target.value)} className="w-full border-2 border-purple-100 p-2.5 rounded-xl outline-none" />
              </div>
            </div>

            <div>
              <label className="block text-xs font-bold text-gray-700 uppercase mb-1">Descripción</label>
              <textarea placeholder="Detalles del producto..." value={descripcion} onChange={(e) => setDescripcion(e.target.value)} className="w-full border-2 border-purple-100 p-2.5 rounded-xl outline-none" rows={2} />
            </div>

            {/* Checkbox para Insumo Médico */}
            <div className="flex items-center gap-2 pt-2">
              <input type="checkbox" id="insumo" checked={esInsumoMedico} onChange={(e) => setEsInsumoMedico(e.target.checked)} className="w-4 h-4 text-purple-600 border-gray-300 rounded focus:ring-purple-500" />
              <label htmlFor="insumo" className="text-sm font-semibold text-gray-700 cursor-pointer">¿Es un insumo médico, vacuna o medicamento con lote y caducidad?</label>
            </div>

            {/* Sección condicional para Lotes (Solo aparece si se marca como insumo médico) */}
            {esInsumoMedico && (
              <div className="p-4 bg-purple-50/70 border border-purple-200 rounded-2xl space-y-4">
                <h4 className="text-xs font-bold text-purple-900 uppercase tracking-wide">📦 Datos de Trazabilidad y Lote (Obligatorio para Médicos)</h4>
                <div className="grid grid-cols-1 md:grid-cols-3 gap-4">
                  <div>
                    <label className="block text-xs font-bold text-gray-700 uppercase mb-1">Número de Lote *</label>
                    <input 
                      type="text" 
                      placeholder="Ej: LOT-9982" 
                      value={numeroLote} 
                      onChange={(e) => setNumeroLote(e.target.value)} 
                      className="w-full border-2 border-purple-100 p-2.5 rounded-xl outline-none bg-white" 
                      required={esInsumoMedico} 
                    />
                  </div>
                  <div>
                    <label className="block text-xs font-bold text-gray-700 uppercase mb-1">Fecha de Caducidad *</label>
                    <input 
                      type="date" 
                      value={fechaCaducidad} 
                      onChange={(e) => setFechaCaducidad(e.target.value)} 
                      className="w-full border-2 border-purple-100 p-2.5 rounded-xl outline-none bg-white" 
                      required={esInsumoMedico} 
                    />
                  </div>
                  <div>
                    <label className="block text-xs font-bold text-gray-700 uppercase mb-1">Cantidad Inicial *</label>
                    <input 
                      type="number" 
                      placeholder="10" 
                      value={cantidadInicial} 
                      onChange={(e) => setCantidadInicial(e.target.value)} 
                      className="w-full border-2 border-purple-100 p-2.5 rounded-xl outline-none bg-white" 
                      required={esInsumoMedico} 
                    />
                  </div>
                </div>
              </div>
            )}

            <button type="submit" disabled={loading} className="w-full bg-purple-600 hover:bg-purple-700 text-white font-bold py-3 rounded-xl transition cursor-pointer disabled:bg-gray-400">
              {loading ? 'Guardando...' : 'Guardar Producto'}
            </button>
          </form>
        </section>
      )}

      {subVista === 'reportes' && (
        <section className="bg-white p-6 rounded-2xl shadow-xl border border-purple-100">
          <h3 className="text-xl font-bold text-purple-900 mb-4">Reporte de Productos Más Vendidos 🏆</h3>
          {reporteEstrella.length === 0 ? (
            <div className="p-4 bg-purple-50 rounded-xl text-center text-gray-500 text-sm">
              No hay registros de ventas concluidas todavía.
            </div>
          ) : (
            <div className="space-y-3">
              {reporteEstrella.map((rep, idx) => (
                <div key={rep.productoId} className="border border-purple-100 rounded-xl p-4 flex items-center justify-between bg-white shadow-sm">
                  <div className="flex items-center gap-3">
                    <span className="w-8 h-8 rounded-full bg-purple-600 text-white font-bold flex items-center justify-center text-sm shadow">
                      #{idx + 1}
                    </span>
                    <div>
                      <h4 className="font-bold text-gray-900">{rep.nombreProducto}</h4>
                      <p className="text-xs text-gray-500">Unidades vendidas: <span className="font-semibold text-purple-800">{rep.cantidadVendida}</span></p>
                    </div>
                  </div>
                  <div className="text-right">
                    <span className="text-lg font-bold text-emerald-700">${rep.totalRecaudado.toFixed(2)}</span>
                    <span className="text-xs text-gray-400 block">Total Recaudado</span>
                  </div>
                </div>
              ))}
            </div>
          )}
        </section>
      )}
    </div>
  );
}