package com.taller.controlador;

import com.taller.modelo.Mantenimiento;
import com.taller.servicio.MantenimientoService;
import com.taller.servicio.VehiculoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

/**
 *
 * @author Danie
 */
@Controller
public class MantenimientoController {

    @Autowired
    private MantenimientoService mantenimientoService;

    @Autowired
    private VehiculoService vehiculoService;

    /**
     *
     * @param model
     * @return
     */
    @GetMapping("/mantenimientos")
    public String listar(Model model) {
        model.addAttribute("listaMantenimientos", mantenimientoService.listarTodos());
        return "mantenimientos";
    }

    /**
     *
     * @param model
     * @return
     */
    @GetMapping("/mantenimientos/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("mantenimiento", new Mantenimiento());
        model.addAttribute("listaVehiculos", vehiculoService.listarTodos());
        return "formulario-mantenimiento";
    }

    /**
     *
     * @param mantenimiento
     * @return
     */
    @PostMapping("/mantenimientos/guardar")
    public String guardar(@ModelAttribute("mantenimiento") Mantenimiento mantenimiento) {
        mantenimientoService.guardar(mantenimiento);
        return "redirect:/mantenimientos";
    }

    /**
     *
     * @param id
     * @param model
     * @return
     */
    @GetMapping("/mantenimientos/editar/{id}")
    public String editar(@PathVariable Integer id, Model model) {
        model.addAttribute("mantenimiento", mantenimientoService.obtenerPorId(id));
        model.addAttribute("listaVehiculos", vehiculoService.listarTodos());
        return "formulario-mantenimiento";
    }

    /**
     *
     * @param id
     * @return
     */
    @GetMapping("/mantenimientos/eliminar/{id}")
    public String eliminar(@PathVariable Integer id) {
        mantenimientoService.eliminar(id);
        return "redirect:/mantenimientos";
    }
}