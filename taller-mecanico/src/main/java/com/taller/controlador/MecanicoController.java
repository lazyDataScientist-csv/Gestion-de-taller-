package com.taller.controlador;

import com.taller.modelo.Mecanico;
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
public class MecanicoController {

    @Autowired
    private MecanicoService mecanicoService;

    /**
     *
     * @param model
     * @return
     */
    @GetMapping("/mecanicos")
    public String listarMecanicos(Model model) {
        model.addAttribute("listaMecanicos", mecanicoService.listarTodos());
        return "mecanicos";
    }

    /**
     *
     * @param model
     * @return
     */
    @GetMapping("/mecanicos/nuevo")
    public String mostrarFormulario(Model model) {
        model.addAttribute("mecanico", new Mecanico());
        return "formulario-mecanico";
    }

    /**
     *
     * @param mecanico
     * @return
     */
    @PostMapping("/mecanicos/guardar")
    public String guardarMecanico(@ModelAttribute("mecanico") Mecanico mecanico) {
        mecanicoService.guardar(mecanico);
        return "redirect:/mecanicos";
    }

    /**
     *
     * @param id
     * @param model
     * @return
     */
    @GetMapping("/mecanicos/editar/{id}")
    public String editarMecanico(@PathVariable Integer id, Model model) {
        model.addAttribute("mecanico", mecanicoService.obtenerPorId(id));
        return "formulario-mecanico";
    }

    /**
     *
     * @param id
     * @return
     */
    @GetMapping("/mecanicos/eliminar/{id}")
    public String eliminarMecanico(@PathVariable Integer id) {
        mecanicoService.eliminar(id);
        return "redirect:/mecanicos";
    }
}