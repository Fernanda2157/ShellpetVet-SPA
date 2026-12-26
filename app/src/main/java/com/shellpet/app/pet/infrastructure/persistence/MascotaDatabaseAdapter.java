package com.shellpet.app.pet.infrastructure.persistence;

import com.shellpet.app.pet.domain.model.Mascota;
import com.shellpet.app.pet.domain.repository.MascotaRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class MascotaDatabaseAdapter implements MascotaRepository {

    private final MascotaJpaRepository jpaRepository;

    public MascotaDatabaseAdapter(MascotaJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Mascota guardar(Mascota mascota) {
        MascotaJpaEntity entity = MascotaMapper.toEntity(mascota);
        MascotaJpaEntity guardada = jpaRepository.save(entity);
        return MascotaMapper.toDomain(guardada);
    }

    @Override
    public Optional<Mascota> buscarPorId(Long id) {
        return jpaRepository.findById(id).map(MascotaMapper::toDomain);
    }

    @Override
    public List<Mascota> buscarPorClienteId(Long clienteId) {
        return jpaRepository.findByClienteId(clienteId)
                .stream()
                .map(MascotaMapper::toDomain)
                .collect(Collectors.toList());
    }
@Override
    public List<Mascota> findAll() {
        List<MascotaJpaEntity> entidades = jpaRepository.findAll();
        return entidades.stream()
            .map(MascotaMapper::toDomain)
            .collect(Collectors.toList());
    }
}