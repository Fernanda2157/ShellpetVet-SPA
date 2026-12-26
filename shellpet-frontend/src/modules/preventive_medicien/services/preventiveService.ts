import axios from 'axios';
import type { 
  AplicarVacunaDTO, 
  VacunaRespuestaDTO, 
  AplicarDesparasitacionDTO, 
  DesparasitacionRespuestaDTO, 
  AplicarVitaminizacionDTO, 
  VitaminizacionRespuestaDTO, 
  CarnetItemRespuestaDTO 
} from '../types/preventive.types';

const API_URL = 'http://localhost:8080/api/medicina-preventiva';
const API_PET_URL = 'http://localhost:8080/api/mascotas';

export const aplicarVacunaAPI = async (dto: AplicarVacunaDTO): Promise<VacunaRespuestaDTO> => {
  const response = await axios.post<VacunaRespuestaDTO>(`${API_URL}/vacunas`, dto);
  return response.data;
};

export const aplicarDesparasitacionAPI = async (dto: AplicarDesparasitacionDTO): Promise<DesparasitacionRespuestaDTO> => {
  const response = await axios.post<DesparasitacionRespuestaDTO>(`${API_URL}/desparasitaciones`, dto);
  return response.data;
};

export const aplicarVitaminizacionAPI = async (dto: AplicarVitaminizacionDTO): Promise<VitaminizacionRespuestaDTO> => {
  const response = await axios.post<VitaminizacionRespuestaDTO>(`${API_URL}/vitaminizaciones`, dto);
  return response.data;
};

export const consultarCarnetIntegralAPI = async (mascotaId: number): Promise<CarnetItemRespuestaDTO[]> => {
  const response = await axios.get<CarnetItemRespuestaDTO[]>(`${API_URL}/carnet-integral/mascota/${mascotaId}`);
  return response.data;
};

export const obtenerMascotasAPI = async () => {
  const response = await axios.get(API_PET_URL);
  return response.data;
};