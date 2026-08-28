package com.taller.controlador;

import com.taller.modelo.Notificacion;
import com.taller.servicio.NotificacionService;
import com.taller.servicio.MantenimientoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

/**
 *
 * @author Danie
 */
@Controller
public class NotificacionController {

    @Autowired
    private NotificacionService notificacionService;

    @Autowired
    private MantenimientoService mantenimientoService;

    /**
     *
     * @param model
     * @return
     */
    @GetMapping("/notificaciones")
    public String listar(Model model) {
        model.addAttribute("listaNotificaciones", notificacionService.listarTodas());
        return "notificaciones";
    }

    /**
     *
     * @param model
     * @return
     */
    @GetMapping("/notificaciones/nueva")
    public String nueva(Model model) {
        model.addAttribute("notificacion", new Notificacion());
        model.addAttribute("listaMantenimientos", mantenimientoService.listarTodos());
        return "formulario-notificacion";
    }

    /**
     *
     * @param notificacion
     * @return
     */
    @PostMapping("/notificaciones/guardar")
    public String guardar(@ModelAttribute("notificacion") Notificacion notificacion) {
        notificacionService.guardar(notificacion);
        return "redirect:/notificaciones";
    }

    /**
     *
     * @param id
     * @param model
     * @return
     */
    @GetMapping("/notificaciones/editar/{id}")
    public String editar(@PathVariable Integer id, Model model) {
        model.addAttribute("notificacion", notificacionService.obtenerPorId(id));
        model.addAttribute("listaMantenimientos", mantenimientoService.listarTodos());
        return "formulario-notificacion";
    }

    /**
     *
     * @param id
     * @return
     */
    @GetMapping("/notificaciones/eliminar/{id}")
    public String eliminar(@PathVariable Integer id) {
        notificacionService.eliminar(id);
        return "redirect:/notificaciones";
    }
}