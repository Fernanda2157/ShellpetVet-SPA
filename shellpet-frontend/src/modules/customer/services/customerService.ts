import axios from 'axios';
import type { ClienteDTO, ClienteRespuestaDTO } from '../types/customer.types';
const API_URL = 'http://localhost:8080/api/clientes';

export const registrarClienteAPI = async (cliente: ClienteDTO): Promise<ClienteRespuestaDTO> => {
  const response = await axios.post<ClienteRespuestaDTO>(API_URL, cliente);
  return response.data;
};

// Agrega y exporta esta función:
export const obtenerClientesAPI = async (): Promise<ClienteRespuestaDTO[]> => {
  const response = await axios.get<ClienteRespuestaDTO[]>(API_URL);
  return response.data;
};