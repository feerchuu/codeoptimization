/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.dam.codeoptimization.fantasy;

import es.dam.codeoptimization.PlayerStats;

/**
 * THE CLASS YOU HAVE TO MODIFY
 *
 * @author Your Name
 */
public class FantasyCalculator {

    // Method to calculate the points
    public static int calculatePoints(PlayerStats s) {
        int resultado = 0;
        int puntos = 0;

        int minutos = s.minutes;
        int goles = s.goals;
        int asistencias = s.assists;
        boolean tarjetaAmarilla = s.yellowCard;
        boolean tarjetaRoja = s.redCard;
        int paradas = s.saves;
        int golesEnContra = s.goalsAgainst;
        char resultadoPartido = s.matchResult;
        String posicion = s.position;

// --- GOALKEEPER LOGIC ---
        if (posicion.equals("PORTERO")) {
            resultado = PORTERO(minutos, resultado, goles, asistencias, paradas, golesEnContra, tarjetaAmarilla, tarjetaRoja, resultadoPartido);
        } else if (posicion.equals("DEFENSA")) {
            resultado = DEFENSA(minutos, resultado, goles, asistencias, golesEnContra, tarjetaAmarilla, tarjetaRoja, resultadoPartido);
        } else if (posicion.equals("MEDIO")) {
            resultado = MEDIO(minutos, resultado, goles, asistencias, tarjetaAmarilla, tarjetaRoja, resultadoPartido);
        } else if (posicion.equals("DELANTERO")) {
            resultado = DELANERO(minutos, resultado, goles, asistencias, tarjetaAmarilla, tarjetaRoja, resultadoPartido);
        }

        return resultado;
    }

    private static int DELANERO(int minutos, int resultado, int goles, int asistencias, boolean tarjetaAmarilla, boolean tarjetaRoja, char resultadoPartido) {
        if (minutos > 0 && minutos < 60) {
            resultado = resultado + 3;
        } else if (minutos >= 60) {
            resultado = resultado + 5;
        }
        resultado += 6 * goles;
        resultado = resultado + (asistencias * 5);
        if (tarjetaAmarilla) {
            resultado = resultado - 3;
        }
        if (tarjetaRoja) {
            resultado = resultado - 5;
        }
        if (resultadoPartido == 'G') {
            resultado = resultado + 5;
        } else if (resultadoPartido == 'E') {
            resultado = resultado + 2;
        }
        return resultado;
    }

    private static int MEDIO(int minutos, int resultado, int goles, int asistencias, boolean tarjetaAmarilla, boolean tarjetaRoja, char resultadoPartido) {
        if (minutos > 0 && minutos < 60) {
            resultado = resultado + 3;
        } else if (minutos >= 60) {
            resultado = resultado + 5;
        }
        resultado += 5 * goles;
        resultado = resultado + (asistencias * 6);
        if (tarjetaAmarilla) {
            resultado = resultado - 3;
        }
        if (tarjetaRoja) {
            resultado = resultado - 5;
        }
        if (resultadoPartido == 'G') {
            resultado = resultado + 5;
        } else if (resultadoPartido == 'E') {
            resultado = resultado + 2;
        }

// --- FORWARD LOGIC ---
        return resultado;
    }

    private static int PORTERO(int minutos, int resultado, int goles, int asistencias, int paradas, int golesEnContra, boolean tarjetaAmarilla, boolean tarjetaRoja, char resultadoPartido) {
        if (minutos > 0 && minutos < 60) {
            resultado = resultado + 3;
        } else if (minutos >= 60) {
            resultado = resultado + 5;
        }
        resultado += 5 * goles;
        resultado = resultado + (asistencias * 6);
// 1 point per save
        resultado = resultado + paradas;
        if(golesEnContra == 0) {
            resultado = resultado + 5;
        } else if (golesEnContra == 1) {
            resultado = resultado + 3;
        } else if (golesEnContra == 2) {
            resultado = resultado + 1;
        }
        if (tarjetaAmarilla) {
            resultado = resultado - 3;
        }
        if (tarjetaRoja) {
            resultado = resultado - 5;
        }
        if (resultadoPartido == 'G') {
            resultado = resultado + 5;
        } else if (resultadoPartido == 'E') {
            resultado = resultado + 2;
        }

        // --- DEFENDER LOGIC ---
        return resultado;
    }

    private static int DEFENSA(int minutos, int resultado, int goles, int asistencias, int golesEnContra, boolean tarjetaAmarilla, boolean tarjetaRoja, char resultadoPartido) {
        if (minutos > 0 && minutos < 60) {
            resultado = resultado + 3;
        } else if (minutos >= 60) {
            resultado = resultado + 5;
        }
        resultado += 5 * goles;
        resultado = resultado + (asistencias * 6);
        if (golesEnContra == 0) {
            resultado = resultado + 5;
        } else if (golesEnContra == 1) {
            resultado = resultado + 3;
        } else if (golesEnContra == 2) {
            resultado = resultado + 1;
        }
        if (tarjetaAmarilla) {
            resultado = resultado - 3;
        }
        if (tarjetaRoja) {
            resultado = resultado - 5;
        }
        if (resultadoPartido == 'G') {
            resultado = resultado + 5;
        } else if (resultadoPartido == 'E') {
            resultado = resultado + 2;
        }

    // --- MIDFIELDER LOGIC ---
        return resultado;
    }
}
