import axios from 'axios';
import type { RegistrarFichaGroomingDTO, FichaGroomingRespuestaDTO } from '../types/grooming.types';

const API_URL = 'http://localhost:8080/api/grooming';
const API_PET_URL = 'http://localhost:8080/api/mascotas'; // O la ruta que uses en tu backend para mascotas

export const registrarGroomingAPI = async (dto: RegistrarFichaGroomingDTO): Promise<FichaGroomingRespuestaDTO> => {
  const response = await axios.post<FichaGroomingRespuestaDTO>(`${API_URL}/ingreso`, dto);
  return response.data;
};

export const consultarHistorialGroomingAPI = async (mascotaId: number): Promise<FichaGroomingRespuestaDTO[]> => {
  const response = await axios.get<FichaGroomingRespuestaDTO[]>(`${API_URL}/historial/mascota/${mascotaId}`);
  return response.data;
};

// Agregamos esta para alimentar el select de tu formulario
export const obtenerMascotasAPI = async () => {
  const response = await axios.get(API_PET_URL);
  return response.data;
};
export const cambiarEstadoGroomingAPI = async (id: number, accion: string): Promise<FichaGroomingRespuestaDTO> => {
  const response = await axios.put<FichaGroomingRespuestaDTO>(`${API_URL}/${id}/estado`, null, {
    params: { accion }
  });
  return response.data;
};