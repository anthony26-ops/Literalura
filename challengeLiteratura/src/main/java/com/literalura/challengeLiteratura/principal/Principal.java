package com.literalura.challengeLiteratura.principal;

import com.literalura.challengeLiteratura.model.Datos;
import com.literalura.challengeLiteratura.model.DatosLibros;
import com.literalura.challengeLiteratura.service.ConsumoAPI;
import com.literalura.challengeLiteratura.service.ConvierteDatos;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Principal {
    private Scanner teclado = new Scanner(System.in);
    private final String URL_BASE = "http://gutendex.com/books/";
    private ConsumoAPI consumoAPI = new ConsumoAPI();
    private ConvierteDatos conversor = new ConvierteDatos();

    public void muestraMenu() {
        var json = consumoAPI.obtenerDatos(URL_BASE);
        var datos = conversor.obtenerDatos(json, Datos.class);
        System.out.println(json);
        System.out.println(datos);

        System.out.println("Ingrese el nombre del libro");
        var tituloLibro = teclado.nextLine();
        json = consumoAPI.obtenerDatos(URL_BASE + "?search=" + tituloLibro.replace(" ", "+"));
        var datosBusqueda = conversor.obtenerDatos(json, Datos.class);

        System.out.println(json);
        System.out.println(datos);

    }
}