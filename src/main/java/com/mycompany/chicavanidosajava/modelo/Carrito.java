
package com.mycompany.chicavanidosajava.modelo;

import java.util.ArrayList;

public class Carrito {

    private final ArrayList<ItemCarrito> items;

    public Carrito() {
        items = new ArrayList<>();
    }

    // Agregar un producto al carrito
    public boolean agregarProducto(Producto producto) {

        if (producto == null || producto.getStock() <= 0) {
            return false;
        }

        for (ItemCarrito item : items) {

            if (item.getProducto().getReferencia()
                    .equals(producto.getReferencia())) {

                int nuevaCantidad = item.getCantidad() + 1;

                if (nuevaCantidad > producto.getStock()
                        || nuevaCantidad > item.getProducto().getStock()) {
                    return false;
                }

                item.setCantidad(nuevaCantidad);
                return true;
            }
        }

        items.add(new ItemCarrito(producto, 1));

        return true;
    }

    // Eliminar un producto del carrito
    public boolean eliminarProducto(String referencia) {

        return items.removeIf(item ->
                item.getProducto().getReferencia()
                        .equals(referencia));
    }

    // Modificar la cantidad de un producto
    public boolean actualizarCantidad(
            String referencia, int cantidad) {

        for (ItemCarrito item : items) {

            if (item.getProducto().getReferencia()
                    .equals(referencia)) {

                if (cantidad <= 0
                        || cantidad > item.getProducto().getStock()) {

                    return false;
                }

                item.setCantidad(cantidad);
                return true;
            }
        }

        return false;
    }

    // Obtener los productos del carrito
    public ArrayList<ItemCarrito> getItems() {
        return new ArrayList<>(items);
    }

    // Calcular el total de la compra
    public double calcularTotal() {

        double total = 0;

        for (ItemCarrito item : items) {
            total += item.getSubtotal();
        }

        return total;
    }

    // Calcular la cantidad total de unidades
    public int calcularCantidadTotal() {

        int cantidad = 0;

        for (ItemCarrito item : items) {
            cantidad += item.getCantidad();
        }

        return cantidad;
    }

    // Comprobar si el carrito esta vacio
    public boolean estaVacio() {
        return items.isEmpty();
    }

    // Vaciar el carrito
    public void vaciarCarrito() {
        items.clear();
    }
}
