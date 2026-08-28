package com.taller.controlador;

import com.taller.servicio.ReporteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 *
 * @author Danie
 */
@Controller
public class ReporteController {

    @Autowired
    private ReporteService reporteService;

    /**
     *
     * @return
     */
    @GetMapping("/reportes/descargar")
    public ResponseEntity<byte[]> descargarReporte() {
        byte[] pdfBytes = reporteService.generarReporte();
        
        // Si el reporte falló, devolvemos un error en lugar de un archivo roto
        if (pdfBytes == null) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
        
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        // La palabra "inline" es la clave mágica para que se abra en el navegador
        headers.add("Content-Disposition", "inline; filename=Reporte_AutoSys.pdf"); 
        
        return new ResponseEntity<>(pdfBytes, headers, HttpStatus.OK);
    }
}