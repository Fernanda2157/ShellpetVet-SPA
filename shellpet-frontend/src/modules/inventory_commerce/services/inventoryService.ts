import axios from 'axios';
import type { ProductoRespuestaDTO, RegistrarProductoDTO, ReporteVentasDTO } from '../types/inventory.types';

const API_URL = 'http://localhost:8080/api/inventario';
const REPORT_URL = 'http://localhost:8080/api/reportes';

export const listarProductosAPI = async (): Promise<ProductoRespuestaDTO[]> => {
  const response = await axios.get<ProductoRespuestaDTO[]>(`${API_URL}/productos`);
  return response.data;
};

export const registrarProductoAPI = async (dto: RegistrarProductoDTO): Promise<ProductoRespuestaDTO> => {
  const response = await axios.post<ProductoRespuestaDTO>(`${API_URL}/productos`, dto);
  return response.data;
};

export const obtenerProductosEstrellaAPI = async (): Promise<ReporteVentasDTO[]> => {
  const response = await axios.get<ReporteVentasDTO[]>(`${REPORT_URL}/productos-estrella`);
  return response.data;
};