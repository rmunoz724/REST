package com.example.cliente_spring.controlador;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.client.RestClientException;

import com.example.cliente_spring.servicio.ProductoServicio;


@Controller 
public class ProductoControlador {
    private final ProductoServicio servicio;
    public ProductoControlador(ProductoServicio servicio)
    {
        this.servicio = servicio;
    }

    @GetMapping("/productos")
    public String Listar(Model model) {
        try
        {
            model.addAttribute("productos", servicio.obtenerProductos());
        }catch(RestClientException error)
        {
            
            model.addAttribute("productos",java.util.List.of());

            model.addAttribute("error","No se pudo conectar con Django");
        }

        return "productos";
    }
    
}
