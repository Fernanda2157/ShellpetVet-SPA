export interface RegistrarMascotaDTO {
  clienteId: number;
  nombre: string;
  especie?: string;
  raza?: string;
  fechaNacimiento?: string; // Se envía como string 'YYYY-MM-DD'
  sexo?: string;
  esterilizado: boolean;
  tipoManto?: string;
  observacionesMedicas?: string;
}

export interface MascotaRespuestaDTO {
  id: number;
  clienteId: number;
  nombre: string;
  especie: string;
  raza: string;
  fechaNacimiento: string;
  sexo: string;
  esterilizado: boolean;
  tipoManto: string;
  observacionesMedicas: string;
  creadoEn: string;
}