
package com.mycompany.chicavanidosajava.controlador;

import com.mycompany.chicavanidosajava.modelo.Producto;
import com.mycompany.chicavanidosajava.repositorio.ProductoRepositorio;

import java.util.ArrayList;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import javax.imageio.ImageIO;

/**
 * Controlador de productos de Chica Vanidosa.
 * Valida los datos y las imágenes de los productos.
 */
public class ProductoControlador {

    private ProductoRepositorio repositorio;

    // Tamaño máximo de imagen: 2 MB
    private static final int MAX_IMAGEN = 2 * 1024 * 1024;

    // Constructor del controlador
    public ProductoControlador() {
        repositorio = new ProductoRepositorio();
    }

    // CREATE: registrar un producto sin imagen
    public boolean guardarProducto(String referencia, String nombre,
            String talla, String color, double precio, int stock) {

        return guardarProducto(referencia, nombre,
                talla, color, precio, stock, null);
    }

    // CREATE: registrar un producto con imagen
    public boolean guardarProducto(String referencia, String nombre,
            String talla, String color, double precio, int stock,
            byte[] imagen) {

        if (!validarDatos(referencia, nombre, color, precio, stock)) {
            return false;
        }

        if (!validarImagen(imagen)) {
            return false;
        }

        Producto producto = new Producto(
                referencia, nombre, talla, color,
                precio, stock, imagen
        );

        return repositorio.guardar(producto);
    }

    // READ: buscar un producto
    public Producto buscarProducto(String referencia) {
        return repositorio.buscar(referencia);
    }

    // READ: mostrar todos los productos
    public ArrayList<Producto> listarProductos() {
        return repositorio.listar();
    }

    // UPDATE: actualizar un producto sin cambiar su imagen
    public boolean actualizarProducto(String referencia, String nombre,
            String talla, String color, double precio, int stock) {

        return actualizarProducto(referencia, nombre,
                talla, color, precio, stock, null);
    }

    // UPDATE: actualizar un producto con imagen
    public boolean actualizarProducto(String referencia, String nombre,
            String talla, String color, double precio, int stock,
            byte[] imagen) {

        if (!validarDatos(referencia, nombre, color, precio, stock)) {
            return false;
        }

        if (!validarImagen(imagen)) {
            return false;
        }

        Producto producto = new Producto(
                referencia, nombre, talla, color,
                precio, stock, imagen
        );

        return repositorio.actualizar(producto);
    }

    // DELETE: eliminar un producto
    public boolean eliminarProducto(String referencia) {
        return repositorio.eliminar(referencia);
    }

    // Validar los datos del producto
    private boolean validarDatos(String referencia, String nombre,
            String color, double precio, int stock) {

        return referencia != null
                && !referencia.trim().isEmpty()
                && nombre != null
                && !nombre.trim().isEmpty()
                && color != null
                && !color.trim().isEmpty()
                && Double.isFinite(precio)
                && precio >= 0
                && stock >= 0;
    }

    // Validar la imagen del producto
    public boolean validarImagen(byte[] imagen) {

        // Se permite registrar productos sin fotografía
        if (imagen == null) {
            return true;
        }

        // Validar tamaño
        if (imagen.length == 0 || imagen.length > MAX_IMAGEN) {
            return false;
        }

        // Comprobar formato JPG
        boolean esJPG = imagen.length >= 3
                && (imagen[0] & 0xFF) == 0xFF
                && (imagen[1] & 0xFF) == 0xD8
                && (imagen[2] & 0xFF) == 0xFF;

        // Comprobar formato PNG
        boolean esPNG = imagen.length >= 8
                && (imagen[0] & 0xFF) == 0x89
                && imagen[1] == 0x50
                && imagen[2] == 0x4E
                && imagen[3] == 0x47
                && imagen[4] == 0x0D
                && imagen[5] == 0x0A
                && imagen[6] == 0x1A
                && imagen[7] == 0x0A;

        if (!esJPG && !esPNG) {
            return false;
        }

        // Comprobar que Java pueda leer la imagen
        try {
            return ImageIO.read(
                    new ByteArrayInputStream(imagen)) != null;

        } catch (IOException e) {
            return false;
        }
    }
}
