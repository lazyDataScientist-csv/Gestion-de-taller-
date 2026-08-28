package com.taller.controlador;

import com.taller.modelo.Repuesto;
import com.taller.modelo.UsoRepuesto;
import com.taller.servicio.UsoRepuestoService;
import com.taller.servicio.RepuestoService;
import com.taller.servicio.MantenimientoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes; // <-- Importante para los Mensajes Flash

/**
 *
 * @author Danie
 */
@Controller
public class UsoRepuestoController {

    @Autowired
    private UsoRepuestoService usoRepuestoService;

    @Autowired
    private RepuestoService repuestoService;

    @Autowired
    private MantenimientoService mantenimientoService;

    /**
     *
     * @param model
     * @return
     */
    @GetMapping("/uso-repuestos")
    public String listarUsoRepuestos(Model model) {
        model.addAttribute("listaUsos", usoRepuestoService.listarTodos());
        return "uso-repuestos";
    }

    /**
     *
     * @param model
     * @return
     */
    @GetMapping("/uso-repuestos/nuevo")
    public String mostrarFormulario(Model model) {
        // Si no viene un objeto rebotado con error, creamos uno nuevo
        if (!model.containsAttribute("usoRepuesto")) {
            model.addAttribute("usoRepuesto", new UsoRepuesto());
        }
        model.addAttribute("listaMantenimientos", mantenimientoService.listarTodos());
        model.addAttribute("listaRepuestos", repuestoService.listarTodos());
        return "formulario-uso-repuesto";
    }

    /**
     *
     * @param usoRepuesto
     * @param redirectAttributes
     * @return
     */
    @PostMapping("/uso-repuestos/guardar")
    public String guardar(@ModelAttribute("usoRepuesto") UsoRepuesto usoRepuesto, RedirectAttributes redirectAttributes) {
        try {
            // 1. VALIDACIÓN INTELIGENTE DE STOCK
            // Obtenemos el repuesto real de la base de datos para ver su stock actual
            Repuesto repuestoBD = repuestoService.obtenerPorId(usoRepuesto.getRepuesto().getRepuestoId());
            
            // Si es un registro nuevo y la cantidad solicitada es mayor al stock disponible
            if (usoRepuesto.getUsoId() == null && usoRepuesto.getCantidad() > repuestoBD.getStock()) {
                redirectAttributes.addFlashAttribute("error", "Stock insuficiente. Solo quedan " + repuestoBD.getStock() + " unidades de " + repuestoBD.getNombre() + ".");
                redirectAttributes.addFlashAttribute("usoRepuesto", usoRepuesto); // Devolvemos los datos para no borrar el formulario
                return "redirect:/uso-repuestos/nuevo";
            }

            // 2. Si pasa la validación, guardamos normalmente
            usoRepuestoService.guardar(usoRepuesto);
            redirectAttributes.addFlashAttribute("exito", "El repuesto ha sido asignado al mantenimiento correctamente.");
            return "redirect:/uso-repuestos";
            
        } catch (Exception e) {
            // Atrapa cualquier otro error (ej. base de datos rechaza la operación)
            redirectAttributes.addFlashAttribute("error", "Error al procesar la solicitud. Verifique los datos e intente de nuevo.");
            redirectAttributes.addFlashAttribute("usoRepuesto", usoRepuesto);
            
            if (usoRepuesto.getUsoId() != null) {
                return "redirect:/uso-repuestos/editar/" + usoRepuesto.getUsoId();
            }
            return "redirect:/uso-repuestos/nuevo";
        }
    }

    /**
     *
     * @param id
     * @param model
     * @return
     */
    @GetMapping("/uso-repuestos/editar/{id}")
    public String editar(@PathVariable Integer id, Model model) {
        if (!model.containsAttribute("usoRepuesto")) {
            model.addAttribute("usoRepuesto", usoRepuestoService.obtenerPorId(id));
        }
        model.addAttribute("listaMantenimientos", mantenimientoService.listarTodos());
        model.addAttribute("listaRepuestos", repuestoService.listarTodos());
        return "formulario-uso-repuesto";
    }

    /**
     *
     * @param id
     * @param redirectAttributes
     * @return
     */
    @GetMapping("/uso-repuestos/eliminar/{id}")
    public String eliminar(@PathVariable Integer id, RedirectAttributes redirectAttributes) {
        try {
            usoRepuestoService.eliminar(id);
            redirectAttributes.addFlashAttribute("exito", "Registro eliminado correctamente.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "No se pudo eliminar el registro. Puede que existan dependencias asociadas.");
        }
        return "redirect:/uso-repuestos";
    }
}