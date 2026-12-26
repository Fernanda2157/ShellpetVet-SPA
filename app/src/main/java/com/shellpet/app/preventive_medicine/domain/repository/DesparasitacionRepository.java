package com.shellpet.app.preventive_medicine.domain.repository;

import com.shellpet.app.preventive_medicine.domain.model.Desparasitacion;
import java.util.List;

public interface DesparasitacionRepository {
    Desparasitacion guardar(Desparasitacion desparasitacion);
    List<Desparasitacion> obtenerPorMascota(Long mascotaId);
}