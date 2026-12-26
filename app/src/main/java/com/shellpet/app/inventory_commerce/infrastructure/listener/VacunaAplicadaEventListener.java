// infrastructure/listener/VacunaAplicadaEventListener.java
package com.shellpet.app.inventory_commerce.infrastructure.listener;

import com.shellpet.app.inventory_commerce.application.usecase.DescontarStockPorVacunaUseCase;
import com.shellpet.app.preventive_medicine.domain.event.VacunaAplicadaEvent;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Component
public class VacunaAplicadaEventListener {

    private final DescontarStockPorVacunaUseCase descontarStockUseCase;

    public VacunaAplicadaEventListener(DescontarStockPorVacunaUseCase descontarStockUseCase) {
        this.descontarStockUseCase = descontarStockUseCase;
    }

    @EventListener
    public void manejarVacunaAplicada(VacunaAplicadaEvent evento) {
        if (evento.productoId() != null && evento.loteId() != null) {
            descontarStockUseCase.ejecutar(evento.productoId(), evento.loteId(), 1);
        }
    }
}