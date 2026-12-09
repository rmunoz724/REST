package com.example.cliente_spring.servicio;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.example.cliente_spring.modelo.Producto;

@Service
public class ProductoServicio {
    private final RestClient cliente;

    public ProductoServicio(
        @Value("${django.api.url}") String url,
        @Value("${django.api.usuario}") String usuario,
        @Value("${django.api.clave}") String clave){

        cliente = RestClient.builder().baseUrl(url).defaultHeaders(headers -> 
                headers.setBasicAuth(usuario,clave)).build();
    }
 
    public List<Producto> obtenerProductos()
    {
        Producto[] productos = cliente.get().uri("/api/productos").retrieve().body(Producto[].class);
        if (productos == null)
        {
            return List.of();
        }

        return Arrays.asList(productos);
    }
}
