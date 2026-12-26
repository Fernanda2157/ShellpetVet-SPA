export interface AplicarVacunaDTO {
  mascotaId: number;
  nombreVacuna: string;
  productoId?: number;
  loteId?: number;
  numeroLote?: string;
  fechaProximoRefuerzo?: string;
  veterinarioFirmante?: string;
  observaciones?: string;
}

export interface VacunaRespuestaDTO {
  id: number;
  mascotaId: number;
  vacuna: string;
  numeroLote?: string;
  productoId?: number;
  loteId?: number;
  fechaAplicacion: string;
  fechaProximoRefuerzo?: string;
  veterinarioFirmante?: string;
  observaciones?: string;
}

export interface AplicarDesparasitacionDTO {
  mascotaId: number;
  tipo: 'INTERNA' | 'EXTERNA';
  producto: string;
  pesoAnimal?: number;
  productoId?: number;
  loteId?: number;
  numeroLote?: string;
  fechaProximaDosis?: string;
  veterinarioFirmante?: string;
  observaciones?: string;
}

export interface DesparasitacionRespuestaDTO {
  id: number;
  mascotaId: number;
  tipo: string;
  producto: string;
  pesoAnimal?: number;
  numeroLote?: string;
  fechaAplicacion: string;
  fechaProximaDosis?: string;
  veterinarioFirmante?: string;
  observaciones?: string;
}

export interface AplicarVitaminizacionDTO {
  mascotaId: number;
  producto: string;
  pesoAnimal?: number;
  productoId?: number;
  loteId?: number;
  numeroLote?: string;
  fechaProximaDosis?: string;
  veterinarioFirmante?: string;
  observaciones?: string;
}

export interface VitaminizacionRespuestaDTO {
  id: number;
  mascotaId: number;
  producto: string;
  pesoAnimal?: number;
  numeroLote?: string;
  fechaAplicacion: string;
  fechaProximaDosis?: string;
  veterinarioFirmante?: string;
  observaciones?: string;
}

export interface CarnetItemRespuestaDTO {
  id: number;
  mascotaId: number;
  tipoProcedimiento: string; // "VACUNA", "DESPARASITACION_INTERNA", "DESPARASITACION_EXTERNA", "VITAMINIZACION"
  nombreProducto: string;
  pesoAnimal?: number;
  numeroLote?: string;
  fechaAplicacion: string;
  fechaProximoRefuerzo?: string;
  veterinarioFirmante?: string;
  observaciones?: string;
}