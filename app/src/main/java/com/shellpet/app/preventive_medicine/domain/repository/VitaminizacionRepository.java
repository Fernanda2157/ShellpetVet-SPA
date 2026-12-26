package com.shellpet.app.preventive_medicine.domain.repository;

import com.shellpet.app.preventive_medicine.domain.model.Vitaminizacion;
import java.util.List;

public interface VitaminizacionRepository {
    Vitaminizacion guardar(Vitaminizacion vitaminizacion);
    List<Vitaminizacion> obtenerPorMascota(Long mascotaId);
}