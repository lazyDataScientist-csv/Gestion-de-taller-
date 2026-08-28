package com.taller.servicio;

import com.taller.modelo.Notificacion;
import com.taller.repositorio.NotificacionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class NotificacionService {

    @Autowired
    private NotificacionRepository notificacionRepository;

    public List<Notificacion> listarTodas() {
        return notificacionRepository.findAll();
    }

    public void guardar(Notificacion notificacion) {
        if (notificacion.getNotificacionId() == null) {
            // Se asigna la fecha y hora de envío actual automáticamente
            notificacion.setFechaEnvio(LocalDateTime.now());
        }
        notificacionRepository.save(notificacion);
    }

    public Notificacion obtenerPorId(Integer id) {
        return notificacionRepository.findById(id).orElse(null);
    }

    public void eliminar(Integer id) {
        notificacionRepository.deleteById(id);
    }
}