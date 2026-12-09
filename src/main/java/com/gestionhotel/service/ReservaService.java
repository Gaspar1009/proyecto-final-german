package com.gestionhotel.service;

import com.gestionhotel.model.Reserva;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ReservaService {

    @PersistenceContext
    private EntityManager entityManager;

    @Transactional
    public Reserva crearReserva(Reserva reserva) {
        if (reserva.getFechaFin().isBefore(reserva.getFechaInicio())) {
            throw new IllegalArgumentException("La fecha de fin no puede ser anterior a la fecha de inicio");
        }
        entityManager.persist(reserva);
        return reserva;
    }

    public List<Reserva> listarReservas() {
        return entityManager.createQuery("SELECT r FROM Reserva r", Reserva.class).getResultList();
    }

    public Reserva buscarPorId(Long id) {
        return entityManager.find(Reserva.class, id);
    }

    @Transactional
    public Reserva actualizarReserva(Long id, Reserva datosActualizados) {
        Reserva existente = entityManager.find(Reserva.class, id);
        if (existente == null) {
            return null;
        }
        existente.setNombreCliente(datosActualizados.getNombreCliente());
        existente.setHabitacion(datosActualizados.getHabitacion());
        existente.setFechaInicio(datosActualizados.getFechaInicio());
        existente.setFechaFin(datosActualizados.getFechaFin());
        existente.setPrecioTotal(datosActualizados.getPrecioTotal());
        existente.setEstado(datosActualizados.getEstado());
        return entityManager.merge(existente);
    }

    @Transactional
    public boolean eliminarReserva(Long id) {
        Reserva existente = entityManager.find(Reserva.class, id);
        if (existente == null) {
            return false;
        }
        entityManager.remove(existente);
        return true;
    }
}
