export interface ClienteDTO {
  id?: number;
  nombre: string;
  apellido: string;
  telefono: string;
  direccion?: string;
  email?: string;
}

export interface ClienteRespuestaDTO {
  id: number;
  nombre: string;
  apellido: string;
  telefono: string;
  direccion: string;
  email: string;
  creadoEn: string;
}