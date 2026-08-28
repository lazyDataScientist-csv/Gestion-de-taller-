package com.taller.controlador;

import com.taller.modelo.Cliente;
import com.taller.servicio.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController; 

/**
 *
 * @author Danie
 */
@Controller // <-- CAMBIAMOS ESTO TEMPORALMENTE
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    /**
     *
     * @param model
     * @return
     */
    @GetMapping("/clientes")
    public String listarClientes(Model model) {
        model.addAttribute("listaClientes", clienteService.listarTodos());
        return "clientes"; 
    }
    
    // Muestra la pantalla con el formulario vacío

    /**
     *
     * @param model
     * @return
     */
    @GetMapping("/clientes/nuevo")
    public String mostrarFormularioDeNuevoCliente(Model model) {
        // Le mandamos un "Cliente" en blanco a la página para que lo llene
        model.addAttribute("cliente", new Cliente()); 
        return "formulario-cliente";
    }

    // Atrapa los datos del formulario y los guarda en la base de datos

    /**
     *
     * @param cliente
     * @return
     */
    @PostMapping("/clientes/guardar")
    public String guardarCliente(@ModelAttribute("cliente") Cliente cliente) {
        clienteService.guardar(cliente);
        return "redirect:/clientes"; // Después de guardar, lo regresa a la tabla
    }
    
    // Carga el formulario con los datos del cliente seleccionado

    /**
     *
     * @param id
     * @param model
     * @return
     */
    @GetMapping("/clientes/editar/{id}")
    public String mostrarFormularioDeEditar(@PathVariable Integer id, Model model) {
        Cliente cliente = clienteService.obtenerPorId(id);
        model.addAttribute("cliente", cliente);
        return "formulario-cliente"; // Reutilizamos el mismo formulario
    }

    // Procesa la eliminación y regresa a la tabla

    /**
     *
     * @param id
     * @return
     */
    @GetMapping("/clientes/eliminar/{id}")
    public String eliminarCliente(@PathVariable Integer id) {
        clienteService.eliminar(id);
        return "redirect:/clientes";
    }
}