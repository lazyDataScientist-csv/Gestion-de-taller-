package com.taller.controlador;

import com.taller.modelo.Asignacion;
import com.taller.servicio.AsignacionService;
import com.taller.servicio.MantenimientoService;
import com.taller.servicio.MecanicoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

/**
 *
 * @author Danie
 */
@Controller
public class AsignacionController {

    @Autowired
    private AsignacionService asignacionService;

    @Autowired
    private MantenimientoService mantenimientoService;

    @Autowired
    private MecanicoService mecanicoService;

    /**
     *
     * @param model
     * @return
     */
    @GetMapping("/asignaciones")
    public String listar(Model model) {
        model.addAttribute("listaAsignaciones", asignacionService.listarTodos());
        return "asignaciones";
    }

    /**
     *
     * @param model
     * @return
     */
    @GetMapping("/asignaciones/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("asignacion", new Asignacion());
        model.addAttribute("listaMantenimientos", mantenimientoService.listarTodos());
        model.addAttribute("listaMecanicos", mecanicoService.listarTodos());
        return "formulario-asignacion";
    }

    /**
     *
     * @param asignacion
     * @return
     */
    @PostMapping("/asignaciones/guardar")
    public String guardar(@ModelAttribute("asignacion") Asignacion asignacion) {
        asignacionService.guardar(asignacion);
        return "redirect:/asignaciones";
    }

    /**
     *
     * @param id
     * @param model
     * @return
     */
    @GetMapping("/asignaciones/editar/{id}")
    public String editar(@PathVariable Integer id, Model model) {
        model.addAttribute("asignacion", asignacionService.obtenerPorId(id));
        model.addAttribute("listaMantenimientos", mantenimientoService.listarTodos());
        model.addAttribute("listaMecanicos", mecanicoService.listarTodos());
        return "formulario-asignacion";
    }

    /**
     *
     * @param id
     * @return
     */
    @GetMapping("/asignaciones/eliminar/{id}")
    public String eliminar(@PathVariable Integer id) {
        asignacionService.eliminar(id);
        return "redirect:/asignaciones";
    }
}