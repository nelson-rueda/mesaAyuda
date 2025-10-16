package com.ejercito.mesaAyuda.web.util;

import org.jasypt.util.password.StrongPasswordEncryptor;

public class UtilPassword {

    public static String incriptarContrasenia(String contrasenia) {
        StrongPasswordEncryptor passwordEncryptor = new StrongPasswordEncryptor();
        return passwordEncryptor.encryptPassword(contrasenia);
    }

    /**
     * @since 10/Junio/2019
     * @Autor SS. Mora Armesto Ciro
     * @return boolean false si no son iguales verdadero si son iguales
     * @param password string que digita el usuario
     * @param passwIncritado dato incriptado en base datos. Metodo que valida si
     * la contraseña incriptada es correcta.
     */
    public static boolean compararContrasenia(String password, String passwIncritado) {
        StrongPasswordEncryptor passwordEncryptor = new StrongPasswordEncryptor();
        return passwordEncryptor.checkPassword(password, passwIncritado);
    }
}
