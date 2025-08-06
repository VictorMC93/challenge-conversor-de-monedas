package com.aluracursos.conversormonedas.principal;


import com.aluracursos.conversormonedas.modelos.ConversorDeMonedas;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        int ingreso=0;
        String moneda="USD";
        String m2="ARS";
        double monto=0;
        ConversorDeMonedas conversor = new ConversorDeMonedas(moneda, m2, monto);
        String menuDeOpciones= """
                ***************************************************************
                Le damos la bienvenida al conversor de monedas
                
                Elija una opción valida:
                
                1) Dólar =>> Peso argentino
                2) Peso argentino =>> Dólar
                3) Dólar =>> Real brasileño
                4) Real brasileño =>> Dólar
                5) Dólar =>> Peso colombiano
                6) Peso colombiano =>> Dólar
                7) Salir
                ***************************************************************
                """;
        String valor = "Ingrese el monto que desea convertir";
        while (ingreso!=7){
            try {
                System.out.println(menuDeOpciones);
                ingreso = scanner.nextInt();
                switch (ingreso){
                    case 1:
                        System.out.println(valor);
                        monto=scanner.nextDouble();
                        moneda="USD";
                        m2="ARS";
                        conversor = new ConversorDeMonedas(moneda, m2, monto);
                        break;
                    case 2:
                        System.out.println(valor);
                        monto=scanner.nextDouble();
                        moneda="ARS";
                        m2="USD";
                        conversor = new ConversorDeMonedas(moneda, m2, monto);
                        break;
                    case 3:
                        System.out.println(valor);
                        monto=scanner.nextDouble();
                        moneda="USD";
                        m2="BRL";
                        conversor = new ConversorDeMonedas(moneda, m2, monto);
                        break;
                    case 4:
                        System.out.println(valor);
                        monto=scanner.nextDouble();
                        moneda="BRL";
                        m2="USD";
                        conversor = new ConversorDeMonedas(moneda, m2, monto);
                        break;
                    case 5:
                        System.out.println(valor);
                        monto=scanner.nextDouble();
                        moneda="USD";
                        m2="COP";
                        conversor = new ConversorDeMonedas(moneda, m2, monto);
                        break;
                    case 6:
                        System.out.println(valor);
                        monto=scanner.nextDouble();
                        moneda="COP";
                        m2="USD";
                        conversor = new ConversorDeMonedas(moneda, m2, monto);
                        break;
                    case 7:
                        break;
                    default:
                        System.out.println("Error. Ingrese solo códigos de moneda válidos.");
                        break;
                }
                //El valor X [Moneda] corresponde al valor final de =>>> y [moneda2]
                //vuelve al menu
            } catch (InputMismatchException e) {
                System.out.println("Error. Ingrese un valor numérico válido, saliendo del sistema.");
                ingreso=7;
            }
        }
        System.out.println("Gracias por usar este sistema.");
    }
}