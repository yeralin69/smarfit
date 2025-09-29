package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("menbresia smarfit🏃‍♀️‍➡️🏋️‍♀️💪");
        System.out.println("**************************");


        // objetivo:crear un software que permita
        //el ingreso de un usuario con nombre y contraseña
        //que solo permita hasta 3 intentos
        // y si no logra ingresar correctamente lo bloquee

        // 1.simulando los datos de BD
        String nombreguardadoBD = "yeralscorpion28";
        String contraseguardadaBD = "leagotty28";


        //capturando los datos del usuario:


        //3. comparar si los datos coinciden o no

        // contador de opciones(intentos)
        Integer contador=0;
        while (contador<3){
            Scanner leerteclado = new Scanner(System.in);
            System.out.println("1. digita tu usuario😒");
            String nombredigitado = leerteclado.nextLine();
            System.out.println("2.  digita tu contraseña😏");
            String contraseñadigitada = leerteclado.nextLine();
            if (nombreguardadoBD.equals(nombredigitado)&& contraseguardadaBD.equals(contraseñadigitada)) {
                System.out.println("bievenido ");
                break;
            } else {
                System.out.println(" sapa no podes entrar ");
                contador++;


        }

        }
    }
}