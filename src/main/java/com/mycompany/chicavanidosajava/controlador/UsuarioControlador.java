
package com.mycompany.chicavanidosajava.controlador;

import com.mycompany.chicavanidosajava.modelo.Cliente;
import com.mycompany.chicavanidosajava.modelo.Usuario;
import com.mycompany.chicavanidosajava.repositorio.UsuarioRepositorio;
import com.mycompany.chicavanidosajava.repositorio.RegistroRepositorio;
import com.mycompany.chicavanidosajava.util.SeguridadContrasena;

import java.sql.SQLException;
import java.util.Arrays;

public class UsuarioControlador {

    private final UsuarioRepositorio repositorio;
    private final RegistroRepositorio registroRepositorio;

    // Constructor
    public UsuarioControlador() {

        repositorio = new UsuarioRepositorio();
        registroRepositorio = new RegistroRepositorio();
    }

    // Registrar un cliente con su cuenta de usuario
    public boolean registrarCliente(
            Cliente cliente,
            String nombreUsuario,
            char[] contrasena) throws SQLException {

        // Validar datos personales
        if (cliente == null || cliente.getId() <= 0) {
            throw new IllegalArgumentException(
                    "El documento no es valido"
            );
        }

        validarCampo(cliente.getNombre(), "nombre", 100);
        validarCampo(cliente.getApellido(), "apellido", 100);
        validarCampo(cliente.getTelefono(), "telefono", 20);
        validarCampo(cliente.getCorreo(), "correo", 100);
        validarCampo(cliente.getDireccion(), "direccion", 200);

        // Validar correo
        if (!cliente.getCorreo().matches(
                "^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {

            throw new IllegalArgumentException(
                    "Ingrese un correo valido"
            );
        }

        // Validar usuario
        validarCampo(nombreUsuario, "usuario", 50);

        nombreUsuario = nombreUsuario.trim();

        // Reservar el usuario del administrador
        if ("admin".equalsIgnoreCase(nombreUsuario)) {

            throw new IllegalArgumentException(
                    "Este nombre de usuario no esta disponible"
            );
        }

        // Validar contraseña
        if (contrasena == null
                || contrasena.length < 8) {

            throw new IllegalArgumentException(
                    "La contraseña debe tener minimo 8 caracteres"
            );
        }

        // Verificar usuario duplicado
        if (repositorio.existeUsuario(nombreUsuario)) {

            throw new IllegalArgumentException(
                    "El nombre de usuario ya existe"
            );
        }

        // Proteger contraseña
        String hash = SeguridadContrasena.generarHash(
                contrasena
        );

        // Crear cuenta del cliente
        Usuario usuario = new Usuario();

        usuario.setUsuario(nombreUsuario);
        usuario.setContrasenaHash(hash);
        usuario.setRol("CLIENTE");
        usuario.setClienteId(cliente.getId());
        usuario.setActivo(true);

        // Guardar cliente y usuario en una transaccion
        return registroRepositorio.registrar(
                cliente, usuario
        );
    }

    // Validar campos obligatorios
    private void validarCampo(
            String valor, String campo, int maximo) {

        if (valor == null || valor.trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Debe ingresar el campo: " + campo
            );
        }

        if (valor.length() > maximo) {

            throw new IllegalArgumentException(
                    "El campo " + campo
                    + " no puede superar "
                    + maximo + " caracteres"
            );
        }
    }

    // Iniciar sesion
    public Usuario iniciarSesion(
            String nombreUsuario,
            char[] contrasena) throws SQLException {

        if (nombreUsuario == null
                || nombreUsuario.trim().isEmpty()
                || contrasena == null
                || contrasena.length == 0) {

            return null;
        }

        Usuario usuario = repositorio.buscarPorUsuario(
                nombreUsuario.trim()
        );

        if (usuario == null || !usuario.isActivo()) {
            return null;
        }

        boolean claveCorrecta =
                SeguridadContrasena.verificarContrasena(
                        contrasena,
                        usuario.getContrasenaHash()
                );

        if (!claveCorrecta) {
            return null;
        }

        // No entregar el hash a la interfaz
        usuario.setContrasenaHash(null);

        return usuario;
    }

    // Comprobar si es administrador
    public boolean esAdministrador(Usuario usuario) {

        return usuario != null
                && usuario.isActivo()
                && "ADMIN".equals(usuario.getRol());
    }

    // Comprobar si es cliente
    public boolean esCliente(Usuario usuario) {

        return usuario != null
                && usuario.isActivo()
                && "CLIENTE".equals(usuario.getRol())
                && usuario.getClienteId() != null;
    }
    
    public boolean cambiarContrasena(
        Usuario usuarioActual,
        char[] contrasenaActual,
        char[] nuevaContrasena,
        char[] confirmacion) throws SQLException {

    if (!esCliente(usuarioActual)) {

        throw new IllegalArgumentException(
                "Debe iniciar sesion primero");
    }

    if (contrasenaActual == null
            || contrasenaActual.length == 0) {

        throw new IllegalArgumentException(
                "Ingrese la contraseña actual");
    }

    if (nuevaContrasena == null
            || nuevaContrasena.length < 8) {

        throw new IllegalArgumentException(
                "La nueva contraseña debe tener minimo 8 caracteres");
    }

    if (!Arrays.equals(
            nuevaContrasena, confirmacion)) {

        throw new IllegalArgumentException(
                "Las contraseñas nuevas no coinciden");
    }

    Usuario usuarioBD = repositorio.buscarPorUsuario(
            usuarioActual.getUsuario());

    if (!esCliente(usuarioBD)
            || usuarioBD.getIdUsuario()
            != usuarioActual.getIdUsuario()) {

        throw new IllegalArgumentException(
                "El usuario no es valido");
    }

    String hashActual =
            usuarioBD.getContrasenaHash();

    if (!SeguridadContrasena.verificarContrasena(
            contrasenaActual, hashActual)) {

        throw new IllegalArgumentException(
                "La contraseña actual es incorrecta");
    }

    if (Arrays.equals(
            contrasenaActual, nuevaContrasena)) {

        throw new IllegalArgumentException(
                "La nueva contraseña debe ser diferente a la actual");
    }

    String nuevoHash =
            SeguridadContrasena.generarHash(
                    nuevaContrasena);

    return repositorio.actualizarContrasena(
            usuarioBD.getIdUsuario(),
            hashActual,
            nuevoHash);
}
}
