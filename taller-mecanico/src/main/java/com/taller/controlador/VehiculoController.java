package com.taller.controlador;

import com.taller.modelo.Vehiculo;
import com.taller.servicio.VehiculoService;
import com.taller.servicio.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException; // <-- Importante para interceptar el error de placa duplicada
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes; // <-- Importante para los Mensajes Flash

/**
 *
 * @author Danie
 */
@Controller
public class VehiculoController {

    @Autowired
    private VehiculoService vehiculoService;

    @Autowired
    private ClienteService clienteService;

    /**
     *
     * @param model
     * @return
     */
    @GetMapping("/vehiculos")
    public String listarVehiculos(Model model) {
        model.addAttribute("listaVehiculos", vehiculoService.listarTodos());
        return "vehiculos";
    }

    /**
     *
     * @param model
     * @return
     */
    @GetMapping("/vehiculos/nuevo")
    public String mostrarFormulario(Model model) {
        // Si no viene un vehículo con error desde el redirect, creamos uno nuevo
        if (!model.containsAttribute("vehiculo")) {
            model.addAttribute("vehiculo", new Vehiculo());
        }
        model.addAttribute("listaClientes", clienteService.listarTodos());
        return "formulario-vehiculo";
    }

    /**
     *
     * @param vehiculo
     * @param redirectAttributes
     * @return
     */
    @PostMapping("/vehiculos/guardar")
    public String guardarVehiculo(@ModelAttribute("vehiculo") Vehiculo vehiculo, RedirectAttributes redirectAttributes) {
        try {
            // Intentamos guardar el vehículo
            vehiculoService.guardar(vehiculo);
            redirectAttributes.addFlashAttribute("exito", "El vehículo se ha guardado correctamente.");
            return "redirect:/vehiculos";
            
        } catch (DataIntegrityViolationException e) {
            // Si la base de datos rechaza la placa por estar duplicada, entra aquí
            redirectAttributes.addFlashAttribute("error", "Error: La placa '" + vehiculo.getPlaca() + "' ya existe en el sistema.");
            redirectAttributes.addFlashAttribute("vehiculo", vehiculo); // Devolvemos los datos para no borrar lo que el usuario escribió
            
            // Si estábamos editando, regresamos a la pantalla de edición. Si era nuevo, a la de nuevo.
            if (vehiculo.getVehiculoId() != null) {
                return "redirect:/vehiculos/editar/" + vehiculo.getVehiculoId();
            }
            return "redirect:/vehiculos/nuevo";
            
        } catch (Exception e) {
            // Cualquier otro error desconocido
            redirectAttributes.addFlashAttribute("error", "Ocurrió un error inesperado al intentar guardar.");
            return "redirect:/vehiculos/nuevo";
        }
    }

    /**
     *
     * @param id
     * @param model
     * @return
     */
    @GetMapping("/vehiculos/editar/{id}")
    public String editarVehiculo(@PathVariable Integer id, Model model) {
        if (!model.containsAttribute("vehiculo")) {
            model.addAttribute("vehiculo", vehiculoService.obtenerPorId(id));
        }
        model.addAttribute("listaClientes", clienteService.listarTodos());
        return "formulario-vehiculo";
    }

    /**
     *
     * @param id
     * @param redirectAttributes
     * @return
     */
    @GetMapping("/vehiculos/eliminar/{id}")
    public String eliminarVehiculo(@PathVariable Integer id, RedirectAttributes redirectAttributes) {
        try {
            vehiculoService.eliminar(id);
            redirectAttributes.addFlashAttribute("exito", "Vehículo eliminado correctamente.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "No se puede eliminar este vehículo porque tiene mantenimientos asociados.");
        }
        return "redirect:/vehiculos";
    }
}