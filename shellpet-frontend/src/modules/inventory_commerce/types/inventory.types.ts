export interface ProductoRespuestaDTO {
  id: number;
  categoriaId: number;
  codigoBarras: string;
  nombre: string;
  descripcion: string;
  esInsumoMedico: boolean;
  stockMinimo: number;
  stockTotal: number;
  precioCompra: number;
  precioVenta: number;
  alertaStockBajo: boolean;
}

export interface RegistrarProductoDTO {
  categoriaId?: number;
  codigoBarras?: string;
  nombre: string;
  descripcion?: string;
  esInsumoMedico: boolean;
  stockMinimo: number;
  precioCompra: number;
  precioVenta: number;
  // Nuevos campos opcionales para el lote inicial si es insumo médico
  numeroLote?: string;
  fechaCaducidad?: string;
  cantidadInicial?: number;
}

export interface ReporteVentasDTO {
  productoId: number;
  nombreProducto: string;
  cantidadVendida: number;
  totalRecaudado: number;
}