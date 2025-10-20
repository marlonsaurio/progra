/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.veterinaria;

import javax.swing.JOptionPane;

/**
 *
 * @author marlon
 */
public class Gym {

    public static void main(String[] args) {
        // Variables para los contadores y cálculos
        int contadorVarones = 0;
        int contadorMujeres = 0;
        double mayorPesoVarones = 0;
        double sumaTallas = 0;
        int totalAsistentes = 0;
        
        boolean continuar = true;
        
        JOptionPane.showMessageDialog(null, """
                                            SISTEMA DE REGISTRO DEL GIMNASIO
                                            
                                            Este programa registrar\u00e1:
                                            \u2022 Peso, talla y g\u00e9nero de cada asistente
                                            \u2022 Cantidad de varones y mujeres
                                            \u2022 Mayor peso de los varones
                                            \u2022 Promedio de tallas""",
            "Bienvenido al Gimnasio", 
            JOptionPane.INFORMATION_MESSAGE);
        
        // Procesar asistentes hasta que el usuario decida terminar
        while (continuar) {
            totalAsistentes++;
            
            // Solicitar género
            String[] opcionesGenero = {"Varón", "Mujer"};
            int genero = JOptionPane.showOptionDialog(null,
                "Seleccione el género del asistente #" + totalAsistentes + ":",
                "Registro de Género",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                opcionesGenero,
                opcionesGenero[0]);
            
            // Si el usuario cierra la ventana, salir
            if (genero == -1) {
                break;
            }
            
            // Solicitar peso
            String inputPeso = JOptionPane.showInputDialog(null,
                "Ingrese el peso del asistente #" + totalAsistentes + " (kg):",
                "Registro de Peso",
                JOptionPane.QUESTION_MESSAGE);
            
            if (inputPeso == null) {
                break;
            }
            
            double peso = Double.parseDouble(inputPeso);
            
            // Validar peso
            while (peso <= 0 || peso > 300) {
                inputPeso = JOptionPane.showInputDialog(null,
                    "Peso inválido. Ingrese un peso válido (0-300 kg) para el asistente #" + totalAsistentes + ":",
                    "Error - Peso Inválido",
                    JOptionPane.WARNING_MESSAGE);
                
                if (inputPeso == null) {
                    break;
                }
                peso = Double.parseDouble(inputPeso);
            }
            
            // Solicitar talla
            String inputTalla = JOptionPane.showInputDialog(null,
                "Ingrese la talla del asistente #" + totalAsistentes + " (metros):",
                "Registro de Talla",
                JOptionPane.QUESTION_MESSAGE);
            
            if (inputTalla == null) {
                break;
            }
            
            double talla = Double.parseDouble(inputTalla);
            
            // Validar talla
            while (talla <= 0 || talla > 3) {
                inputTalla = JOptionPane.showInputDialog(null,
                    "Talla inválida. Ingrese una talla válida (0-3 m) para el asistente #" + totalAsistentes + ":",
                    "Error - Talla Inválida",
                    JOptionPane.WARNING_MESSAGE);
                
                if (inputTalla == null) {
                    break;
                }
                talla = Double.parseDouble(inputTalla);
            }
            
            // Procesar datos del asistente
            if (genero == 0) { // Varón
                contadorVarones++;
                // Actualizar mayor peso de varones
                if (peso > mayorPesoVarones) {
                    mayorPesoVarones = peso;
                }
            } else { // Mujer
                contadorMujeres++;
            }
            
            // Acumular talla para el promedio
            sumaTallas += talla;
            
            // Preguntar si desea continuar
            int opcion = JOptionPane.showConfirmDialog(null,
                "¿Desea registrar al siguiente asistente?",
                "Continuar Registro",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);
            
            continuar = (opcion == JOptionPane.YES_OPTION);
        }
        
        // Calcular resultados solo si hay asistentes registrados
        if (totalAsistentes > 0) {
            double promedioTallas = sumaTallas / totalAsistentes;
            
            // Crear mensaje de resultados
            String mensajeResultados = "<html><body style='width: 350px;'>" +
                "<h2>REPORTE DEL GIMNASIO</h2>" +
                "<hr>" +
                "<b>Total de asistentes registrados:</b> " + totalAsistentes + "<br><br>" +
                "<b>CANTIDAD POR GÉNERO:</b><br>" +
                "• Varones: " + contadorVarones + "<br>" +
                "• Mujeres: " + contadorMujeres + "<br><br>" +
                "<b>ESTADÍSTICAS:</b><br>" +
                "• Mayor peso de varones: " + String.format("%.2f", mayorPesoVarones) + " kg<br>" +
                "• Promedio de tallas: " + String.format("%.2f", promedioTallas) + " metros<br><br>" +
                "<b>PORCENTAJES:</b><br>" +
                "• Varones: " + String.format("%.1f", (double)contadorVarones/totalAsistentes*100) + "%<br>" +
                "• Mujeres: " + String.format("%.1f", (double)contadorMujeres/totalAsistentes*100) + "%" +
                "</body></html>";
            
            // Mostrar resultados
            JOptionPane.showMessageDialog(null,
                mensajeResultados,
                "Resultados Finales del Gimnasio",
                JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null,
                "No se registraron asistentes.",
                "Sin Datos",
                JOptionPane.INFORMATION_MESSAGE);
        }
    }
}