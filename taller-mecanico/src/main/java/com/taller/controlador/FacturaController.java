package com.taller.controlador;

import com.taller.modelo.Factura;
import com.taller.servicio.FacturaService;
import com.taller.servicio.VehiculoService;
import com.taller.servicio.MantenimientoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 *
 * @author Danie
 */
@Controller
public class FacturaController {

    @Autowired
    private FacturaService facturaService;

    @Autowired
    private VehiculoService vehiculoService;

    @Autowired
    private MantenimientoService mantenimientoService;
    
    @Autowired
    private com.taller.servicio.ReporteService reporteService;

    /**
     *
     * @param model
     * @return
     */
    @GetMapping("/facturas")
    public String listarFacturas(Model model) {
        model.addAttribute("listaFacturas", facturaService.listarTodos());
        return "facturas";
    }

    // AQUI ESTÁ LA MAGIA: Agregamos el @RequestParam

    /**
     *
     * @param mantenimientoId
     * @param model
     * @return
     */
    @GetMapping("/facturas/nuevo")
    public String mostrarFormulario(@RequestParam(value = "mantenimientoId", required = false) Integer mantenimientoId, Model model) {
        Factura factura = new Factura();
        
        // Si el usuario presionó el botón "Facturar" desde la tabla de Mantenimientos
        if (mantenimientoId != null) {
            factura.setMantenimiento(mantenimientoService.obtenerPorId(mantenimientoId));
        }
        
        model.addAttribute("factura", factura);
        model.addAttribute("listaVehiculos", vehiculoService.listarTodos());
        model.addAttribute("listaMantenimientos", mantenimientoService.listarTodos());
        return "formulario-factura";
    }

    /**
     *
     * @param factura
     * @param redirectAttributes
     * @return
     */
    @PostMapping("/facturas/guardar")
    public String guardarFactura(@ModelAttribute("factura") Factura factura, RedirectAttributes redirectAttributes) {
        try {
            facturaService.guardar(factura);
            redirectAttributes.addFlashAttribute("exito", "La factura se ha guardado correctamente. Ya puedes descargar el PDF.");
            
            // EL CAMBIO: En lugar de redirigir a /facturas, redirigimos de vuelta a la pantalla de EDICIÓN de esta misma factura.
            return "redirect:/facturas/editar/" + factura.getFacturaId();
            
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error al procesar la factura. Verifique los datos.");
            return "redirect:/facturas";
        }
    }

    /**
     *
     * @param id
     * @param model
     * @return
     */
    @GetMapping("/facturas/editar/{id}")
    public String editarFactura(@PathVariable Integer id, Model model) {
        model.addAttribute("factura", facturaService.obtenerPorId(id));
        model.addAttribute("listaVehiculos", vehiculoService.listarTodos());
        model.addAttribute("listaMantenimientos", mantenimientoService.listarTodos());
        return "formulario-factura";
    }

    /**
     *
     * @param id
     * @param redirectAttributes
     * @return
     */
    @GetMapping("/facturas/eliminar/{id}")
    public String eliminarFactura(@PathVariable Integer id, RedirectAttributes redirectAttributes) {
        try {
            facturaService.eliminar(id);
            redirectAttributes.addFlashAttribute("exito", "Factura anulada/eliminada correctamente.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "No se puede eliminar la factura por reglas de integridad.");
        }
        return "redirect:/facturas";
    }
    
    // 1. DESCARGAR PDF DIRECTO (Para el formulario o la tabla de facturas)

    /**
     *
     * @param id
     * @return
     */
    @GetMapping("/facturas/pdf/{id}")
    public org.springframework.http.ResponseEntity<byte[]> descargarFacturaPdf(@PathVariable Integer id) {
        byte[] pdfBytes = reporteService.generarFacturaPdf(id);
        
        if (pdfBytes == null) {
            return new org.springframework.http.ResponseEntity<>(org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR);
        }
        
        org.springframework.http.HttpHeaders headers = new org.springframework.http.HttpHeaders();
        headers.setContentType(org.springframework.http.MediaType.APPLICATION_PDF);
        headers.add("Content-Disposition", "inline; filename=Factura_" + id + ".pdf"); 
        
        return new org.springframework.http.ResponseEntity<>(pdfBytes, headers, org.springframework.http.HttpStatus.OK);
    }

    // 2. AUTO-GENERAR FACTURA DESDE MANTENIMIENTO Y DESCARGAR PDF

    /**
     *
     * @param mantenimientoId
     * @return
     */
    @GetMapping("/facturas/autogenerar/{mantenimientoId}")
    public org.springframework.http.ResponseEntity<byte[]> autoGenerarYDescargar(@PathVariable Integer mantenimientoId) {
        try {
            // A. Obtenemos el mantenimiento
            com.taller.modelo.Mantenimiento mant = mantenimientoService.obtenerPorId(mantenimientoId);
            
            // B. Creamos la factura automáticamente
            Factura nuevaFactura = new Factura();
            nuevaFactura.setMantenimiento(mant);
            
            // --- AQUÍ ESTÁ LA NUEVA SOLUCIÓN ---
            // Le asignamos el vehículo que ya está asociado a este mantenimiento
            nuevaFactura.setVehiculo(mant.getVehiculo()); 
            
            // Le asignamos un total por defecto para que la BD no explote (como hicimos antes)
            nuevaFactura.setTotal(java.math.BigDecimal.ZERO); 
            
            // C. Guardamos en la base de datos
            facturaService.guardar(nuevaFactura);;
            
            // D. Generamos el PDF con el ID recién creado
            byte[] pdfBytes = reporteService.generarFacturaPdf(nuevaFactura.getFacturaId());
            
            if (pdfBytes == null) {
                return new org.springframework.http.ResponseEntity<>(org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR);
            }
            
            org.springframework.http.HttpHeaders headers = new org.springframework.http.HttpHeaders();
            headers.setContentType(org.springframework.http.MediaType.APPLICATION_PDF);
            headers.add("Content-Disposition", "inline; filename=Factura_Auto_" + nuevaFactura.getFacturaId() + ".pdf"); 
            
            return new org.springframework.http.ResponseEntity<>(pdfBytes, headers, org.springframework.http.HttpStatus.OK);
            
        } catch (Exception e) {
            e.printStackTrace(); // Esto imprimirá cualquier otro error en la consola
            return new org.springframework.http.ResponseEntity<>(org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}