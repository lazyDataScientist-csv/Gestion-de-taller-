package com.taller.controlador;

import com.taller.modelo.Mantenimiento;
import com.taller.modelo.Pago;
import com.taller.modelo.Repuesto;
import com.taller.servicio.MantenimientoService;
import com.taller.servicio.PagoService;
import com.taller.servicio.RepuestoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

/**
 *
 * @author Danie
 */
@Controller
public class HomeController {

    @Autowired
    private MantenimientoService mantenimientoService;

    @Autowired
    private PagoService pagoService;

    @Autowired
    private RepuestoService repuestoService;

    /**
     *
     * @param model
     * @return
     */
    @GetMapping("/")
    public String mostrarDashboard(Model model) {
        // 1. Calcular Mantenimientos Activos (Pendientes o En Proceso)
        List<Mantenimiento> mantenimientos = mantenimientoService.listarTodos();
        long mantenimientosActivos = mantenimientos.stream()
                .filter(m -> "PENDIENTE".equals(m.getEstado()) || "EN PROCESO".equals(m.getEstado()))
                .count();

        // 2. Calcular Pagos Pendientes
        List<Pago> pagos = pagoService.listarTodos();
        long pagosPendientes = pagos.stream()
                .filter(p -> "PENDIENTE".equals(p.getEstado()))
                .count();

        // 3. Calcular Alertas de Stock (Repuestos con 5 o menos unidades)
        List<Repuesto> repuestos = repuestoService.listarTodos();
        long alertasStock = repuestos.stream()
                .filter(r -> r.getStock() <= 5)
                .count();

        // Enviamos los datos a la página
        model.addAttribute("mantenimientosActivos", mantenimientosActivos);
        model.addAttribute("pagosPendientes", pagosPendientes);
        model.addAttribute("alertasStock", alertasStock);

        return "index"; // Apunta al archivo index.html
    }
}