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
public class Veterinaria {

    public static void main(String[] args) {
        // Variables para los contadores
        int contadorPerros = 0;
        int contadorGatos = 0;
        int menorEdad = Integer.MAX_VALUE;
        int totalAnimalitos = 0;
        
        boolean continuar = true;
        
        JOptionPane.showMessageDialog(null, """
                                            CAMPA\u00d1A DE VACUNACI\u00d3N VETERINARIA
                                            
                                            Este programa registrar\u00e1:
                                            \u2022 Tipo de animal (perro o gato)
                                            \u2022 Edad de cada animalito
                                            \u2022 Calcular\u00e1 porcentajes y estad\u00edsticas""",
            "Veterinaria - Campaña de Vacunación", 
            JOptionPane.INFORMATION_MESSAGE);
        
        // Procesar animalitos hasta que el usuario decida terminar
        while (continuar) {
            totalAnimalitos++;
            
            // Solicitar tipo de animal
            String[] opcionesAnimal = {"Perro", "Gato"};
            int tipo = JOptionPane.showOptionDialog(null,
                "Seleccione el tipo del animalito #" + totalAnimalitos + ":",
                "Tipo de Animal",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                opcionesAnimal,
                opcionesAnimal[0]);
            
            // Si el usuario cierra la ventana, salir
            if (tipo == -1) {
                break;
            }
            
            // Solicitar edad
            String inputEdad = JOptionPane.showInputDialog(null,
                "Ingrese la edad del animalito #" + totalAnimalitos + " (en meses):",
                "Edad del Animalito",
                JOptionPane.QUESTION_MESSAGE);
            
            if (inputEdad == null) {
                break;
            }
            
            int edad = Integer.parseInt(inputEdad);
            
            // Validar edad
            while (edad < 0 || edad > 300) {
                inputEdad = JOptionPane.showInputDialog(null,
                    "Edad inválida. Ingrese una edad válida (0-300 meses) para el animalito #" + totalAnimalitos + ":",
                    "Error - Edad Inválida",
                    JOptionPane.WARNING_MESSAGE);
                
                if (inputEdad == null) {
                    break;
                }
                edad = Integer.parseInt(inputEdad);
            }
            
            // Contar por tipo
            if (tipo == 0) { // Perro
                contadorPerros++;
            } else { // Gato
                contadorGatos++;
            }
            
            // Actualizar menor edad
            if (edad < menorEdad) {
                menorEdad = edad;
            }
            
            // Preguntar si desea continuar
            int opcion = JOptionPane.showConfirmDialog(null,
                "¿Desea registrar al siguiente animalito?",
                "Continuar Registro",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);
            
            continuar = (opcion == JOptionPane.YES_OPTION);
        }
        
        // Calcular resultados solo si hay animalitos registrados
        if (totalAnimalitos > 0) {
            double porcentajePerros = (double) contadorPerros / totalAnimalitos * 100;
            double porcentajeGatos = (double) contadorGatos / totalAnimalitos * 100;
            
            // Crear mensaje de resultados
            String mensajeResultados = "<html><body style='width: 350px;'>" +
                "<h2>RESULTADOS DE LA CAMPAÑA DE VACUNACIÓN</h2>" +
                "<hr>" +
                "<b>Total de animalitos atendidos:</b> " + totalAnimalitos + "<br><br>" +
                "<b>a) PORCENTAJES DE ATENCIÓN:</b><br>" +
                "• Perritos: " + String.format("%.2f", porcentajePerros) + "%<br>" +
                "• Gatitos: " + String.format("%.2f", porcentajeGatos) + "%<br><br>" +
                "<b>b) CANTIDAD POR TIPO:</b><br>" +
                "• Perritos: " + contadorPerros + "<br>" +
                "• Gatitos: " + contadorGatos + "<br><br>" +
                "<b>c) Menor edad registrada:</b> " + menorEdad + " meses<br>" +
                "</body></html>";
            
            // Mostrar resultados
            JOptionPane.showMessageDialog(null,
                mensajeResultados,
                "Resultados Finales - Veterinaria",
                JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null,
                "No se registraron animalitos.",
                "Sin Datos",
                JOptionPane.INFORMATION_MESSAGE);
        }
    }
}