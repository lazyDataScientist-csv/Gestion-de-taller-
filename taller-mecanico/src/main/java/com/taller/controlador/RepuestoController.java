package com.taller.controlador;

import com.taller.modelo.Repuesto;
import com.taller.servicio.RepuestoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

/**
 *
 * @author Danie
 */
@Controller
public class RepuestoController {

    @Autowired
    private RepuestoService repuestoService;

    /**
     *
     * @param model
     * @return
     */
    @GetMapping("/repuestos")
    public String listarRepuestos(Model model) {
        model.addAttribute("listaRepuestos", repuestoService.listarTodos());
        return "repuestos";
    }

    /**
     *
     * @param model
     * @return
     */
    @GetMapping("/repuestos/nuevo")
    public String mostrarFormulario(Model model) {
        model.addAttribute("repuesto", new Repuesto());
        return "formulario-repuesto";
    }

    /**
     *
     * @param repuesto
     * @return
     */
    @PostMapping("/repuestos/guardar")
    public String guardarRepuesto(@ModelAttribute("repuesto") Repuesto repuesto) {
        repuestoService.guardar(repuesto);
        return "redirect:/repuestos";
    }

    /**
     *
     * @param id
     * @param model
     * @return
     */
    @GetMapping("/repuestos/editar/{id}")
    public String editarRepuesto(@PathVariable Integer id, Model model) {
        model.addAttribute("repuesto", repuestoService.obtenerPorId(id));
        return "formulario-repuesto";
    }

    /**
     *
     * @param id
     * @return
     */
    @GetMapping("/repuestos/eliminar/{id}")
    public String eliminarRepuesto(@PathVariable Integer id) {
        repuestoService.eliminar(id);
        return "redirect:/repuestos";
    }
}