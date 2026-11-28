
package com.mycompany.chicavanidosajava.util;

import java.security.SecureRandom;
import java.security.MessageDigest;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public class SeguridadContrasena {

    private static final int ITERACIONES = 600000;
    private static final int LONGITUD_CLAVE = 256;
    private static final int LONGITUD_SAL = 16;

    // Generar hash de la contraseña
    public static String generarHash(char[] contrasena) {

        byte[] sal = new byte[LONGITUD_SAL];

        SecureRandom random = new SecureRandom();
        random.nextBytes(sal);

        byte[] hash = calcularHash(
                contrasena, sal, ITERACIONES
        );

        return ITERACIONES + ":"
                + Base64.getEncoder().encodeToString(sal)
                + ":"
                + Base64.getEncoder().encodeToString(hash);
    }

    // Verificar contraseña ingresada
    public static boolean verificarContrasena(
            char[] contrasena, String hashGuardado) {

        if (hashGuardado == null) {
            return false;
        }

        try {
            String[] partes = hashGuardado.split(":");

            if (partes.length != 3) {
                return false;
            }

            int iteraciones = Integer.parseInt(partes[0]);

            if (iteraciones < 1 || iteraciones > 2000000) {
                return false;
            }

            byte[] sal = Base64.getDecoder()
                    .decode(partes[1]);

            byte[] hashOriginal = Base64.getDecoder()
                    .decode(partes[2]);

            byte[] hashIngresado = calcularHash(
                    contrasena, sal, iteraciones
            );

            return MessageDigest.isEqual(
                    hashOriginal, hashIngresado
            );

        } catch (IllegalArgumentException e) {
            return false;
        }
    }

    // Aplicar algoritmo PBKDF2
    private static byte[] calcularHash(
            char[] contrasena, byte[] sal,
            int iteraciones) {

        PBEKeySpec especificacion = new PBEKeySpec(
                contrasena,
                sal,
                iteraciones,
                LONGITUD_CLAVE
        );

        try {
            SecretKeyFactory fabrica =
                    SecretKeyFactory.getInstance(
                            "PBKDF2WithHmacSHA256"
                    );

            return fabrica.generateSecret(
                    especificacion
            ).getEncoded();

        } catch (Exception e) {
            throw new IllegalStateException(
                    "Error al proteger la contraseña", e
            );
        } finally {
            especificacion.clearPassword();
        }
    }
}
