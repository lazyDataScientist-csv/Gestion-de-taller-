package com.taller.servicio;

import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import javax.sql.DataSource;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.util.JRLoader;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ReporteService {

    @Autowired
    private DataSource dataSource; // Spring Boot inyecta la conexión a MySQL automáticamente

    public byte[] generarReporte() {
        try {
            // 1. Leer el archivo .jasper que pusimos en resources/reports
            InputStream stream = getClass().getResourceAsStream("/reports/Taller.jasper");
            JasperReport jasperReport = (JasperReport) JRLoader.loadObject(stream);
            
            // 2. Llenar el reporte con los datos de nuestra Base de Datos
            Map<String, Object> params = new HashMap<>(); // Por si luego quieres pasarle fechas o IDs
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params, dataSource.getConnection());
            
            // 3. Exportarlo a PDF
            return JasperExportManager.exportReportToPdf(jasperPrint);
            
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    
    // Nuevo método para generar una factura específica en PDF
    public byte[] generarFacturaPdf(Integer idFactura) {
        try {
            // Asegúrate de que este archivo exista en tu carpeta resources/reports
            java.io.InputStream stream = getClass().getResourceAsStream("/reports/factura_imprimible.jasper");
            net.sf.jasperreports.engine.JasperReport jasperReport = (net.sf.jasperreports.engine.JasperReport) net.sf.jasperreports.engine.util.JRLoader.loadObject(stream);
            
            // Le pasamos el ID_FACTURA al reporte de Jaspersoft
            java.util.Map<String, Object> params = new java.util.HashMap<>();
            params.put("ID_FACTURA", idFactura); 
            
            net.sf.jasperreports.engine.JasperPrint jasperPrint = net.sf.jasperreports.engine.JasperFillManager.fillReport(jasperReport, params, dataSource.getConnection());
            
            return net.sf.jasperreports.engine.JasperExportManager.exportReportToPdf(jasperPrint);
            
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}