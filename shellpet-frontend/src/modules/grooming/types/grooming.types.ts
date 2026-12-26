export interface RegistrarFichaGroomingDTO {
  mascotaId: number;
  fechaIngreso?: string;
  servicios: string[];
  estadoPiel?: string;
  estadoPelo?: string;
  tieneParasitos?: boolean;
  temperamento?: string;
  observaciones?: string;
  indicacionesCliente?: string;
  accesoriosIngreso?: string;
  groomerAsignado?: string; // <-- Agrégalo aquí
  precio?: number;
}

export interface FichaGroomingRespuestaDTO {
  id: number;
  mascotaId: number;
  fechaIngreso: string;
  servicios: string[];
  estadoPiel?: string;
  estadoPelo?: string;
  tieneParasitos: boolean;
  temperamento?: string;
  observaciones?: string;
  indicacionesCliente?: string;
  accesoriosIngreso?: string;
  groomerAsignado?: string;
  precio: number;
  estado: string;
}