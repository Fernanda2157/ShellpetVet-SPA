import axios from 'axios';
import type { RegistrarMascotaDTO, MascotaRespuestaDTO } from '../types/pet.types';

const API_URL = 'http://localhost:8080/api/mascotas';

export const registrarMascotaAPI = async (mascota: RegistrarMascotaDTO): Promise<MascotaRespuestaDTO> => {
  const response = await axios.post<MascotaRespuestaDTO>(API_URL, mascota);
  return response.data;
};
export const obtenerMascotasAPI = async (): Promise<MascotaRespuestaDTO[]> => {
  const response = await axios.get<MascotaRespuestaDTO[]>(API_URL);
  return response.data;
};