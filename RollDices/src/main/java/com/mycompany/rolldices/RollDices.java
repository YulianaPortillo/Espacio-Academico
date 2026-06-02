package com.mycompany.rolldices;

import java.util.Scanner;
import java.util.Random;

public class RollDices {

    /*
     ANALISIS DEL PROBLEMA:

     El programa lanza dos dados.
     El jugador inicia con 5 vidas.
     Cada dado tiene valores entre 1 y 6.

     Si la suma es impar, pierde una vida.
     Si la suma es par, el juego continua.
     Si saca dos dados con valor 6, gana una vida.
     Si saca dados iguales 3 veces seguidas, gana.
     Si se queda sin vidas, pierde.
     Al final se muestra un informe.
    */

    // VARIABLES DEL JUEGO
    int vidas = 5;
    int numeroLanzamientos = 0;
    int lanzamientoActual = 1;

    // VARIABLES PARA EL INFORME
    int totalLanzamientos = 0;
    int totalPares = 0;
    int totalImpares = 0;
    int totalDadosIguales = 0;

    // VARIABLE PARA CONTAR DADOS IGUALES SEGUIDOS
    int dadosIgualesSeguidos = 0;

    // VARIABLE PARA CONTROLAR EL JUEGO
    boolean seguirJuego = true;

    // HERRAMIENTAS
    Scanner leer = new Scanner(System.in);
    Random aleatorio = new Random();

    // FUNCION CON RETURN PARA LANZAR UN DADO
    public int lanzarDado() {

        int dado;

        dado = aleatorio.nextInt(6);
        dado = dado + 1;

        return dado;
    }

    public void jugar() {

        System.out.print("Digite el numero de lanzamientos: ");
        numeroLanzamientos = leer.nextInt();

        while (seguirJuego == true) {

            if (lanzamientoActual > numeroLanzamientos) {

                seguirJuego = false;

            } else {

                int dice1;
                int dice2;
                int suma;

                dice1 = lanzarDado();
                dice2 = lanzarDado();

                suma = dice1 + dice2;

                totalLanzamientos = totalLanzamientos + 1;

                System.out.println("-----------------------------");
                System.out.println("L" + lanzamientoActual);
                System.out.println("Dice1: " + dice1);
                System.out.println("Dice2: " + dice2);
                System.out.println("Suma: " + suma);

                if (suma % 2 == 0) {

                    totalPares = totalPares + 1;
                    System.out.println("La suma es par. El juego continua.");

                } else {

                    totalImpares = totalImpares + 1;
                    vidas = vidas - 1;
                    System.out.println("La suma es impar. Pierde una vida.");
                }

                if (dice1 == dice2) {

                    totalDadosIguales = totalDadosIguales + 1;
                    dadosIgualesSeguidos = dadosIgualesSeguidos + 1;

                    System.out.println("Los dados son iguales.");

                    if (dice1 == 6) {
                        if (dice2 == 6) {

                            vidas = vidas + 1;
                            System.out.println("Saco par de seis. Gana una vida.");
                        }
                    }

                } else {

                    dadosIgualesSeguidos = 0;
                }

                System.out.println("Vidas actuales: " + vidas);

                if (vidas == 0) {

                    System.out.println("GAME OVER");
                    seguirJuego = false;
                }

                if (dadosIgualesSeguidos == 3) {

                    System.out.println("YOU WIN");
                    seguirJuego = false;
                }

                lanzamientoActual = lanzamientoActual + 1;
            }
        }

        System.out.println("-----------------------------");
        System.out.println("INFORME FINAL");
        System.out.println("Numero total de lanzamientos: " + totalLanzamientos);
        System.out.println("Total de tiros con suma par generados: " + totalPares);
        System.out.println("Total de tiros con suma impar generados: " + totalImpares);
        System.out.println("Total de tiros con dados iguales generados: " + totalDadosIguales);
        System.out.println("-----------------------------");

        leer.close();
    }

    public static void main(String[] args) {

        RollDices juego = new RollDices();

        juego.jugar();
    }
}