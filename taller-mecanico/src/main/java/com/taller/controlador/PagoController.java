package com.taller.controlador;

import com.taller.modelo.Pago;
import com.taller.servicio.PagoService;
import com.taller.servicio.FacturaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

/**
 *
 * @author Danie
 */
@Controller
public class PagoController {

    @Autowired
    private PagoService pagoService;

    @Autowired
    private FacturaService facturaService;

    /**
     *
     * @param model
     * @return
     */
    @GetMapping("/pagos")
    public String listarPagos(Model model) {
        model.addAttribute("listaPagos", pagoService.listarTodos());
        return "pagos";
    }

    /**
     *
     * @param model
     * @return
     */
    @GetMapping("/pagos/nuevo")
    public String mostrarFormulario(Model model) {
        model.addAttribute("pago", new Pago());
        model.addAttribute("listaFacturas", facturaService.listarTodos());
        return "formulario-pago";
    }

    /**
     *
     * @param pago
     * @return
     */
    @PostMapping("/pagos/guardar")
    public String guardarPago(@ModelAttribute("pago") Pago pago) {
        pagoService.guardar(pago);
        return "redirect:/pagos";
    }

    /**
     *
     * @param id
     * @param model
     * @return
     */
    @GetMapping("/pagos/editar/{id}")
    public String editarPago(@PathVariable Integer id, Model model) {
        model.addAttribute("pago", pagoService.obtenerPorId(id));
        model.addAttribute("listaFacturas", facturaService.listarTodos());
        return "formulario-pago";
    }

    /**
     *
     * @param id
     * @return
     */
    @GetMapping("/pagos/eliminar/{id}")
    public String eliminarPago(@PathVariable Integer id) {
        pagoService.eliminar(id);
        return "redirect:/pagos";
    }
}