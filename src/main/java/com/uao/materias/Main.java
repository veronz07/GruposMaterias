/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.uao.materias;

import javax.swing.JOptionPane;
import Modelo.Materia;
import Modelo.GrupoMateria;

/**
 *
 * @author Vero
 */

public class Main {
    public static void main(String[] args) {
        // ==== CREAR MATERIA ====
        String codMat;
        do {
            codMat = JOptionPane.showInputDialog("Ingrese el código de la materia (3 a 5 caracteres):");
            if (codMat == null || codMat.trim().isEmpty() || codMat.length() < 3 || codMat.length() > 5) {
                JOptionPane.showMessageDialog(null, "❌ Código inválido (debe tener entre 3 y 5 caracteres).");
                codMat = null;
            }
        } while (codMat == null);

        String nomMat;
        do {
            nomMat = JOptionPane.showInputDialog("Ingrese el nombre de la materia:");
            if (nomMat == null || nomMat.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "❌ El nombre no puede estar vacío.");
                nomMat = null;
            }
        } while (nomMat == null);

        int numGrupos;
        do {
            numGrupos = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el número de grupos (1 a 12):"));
            if (numGrupos < 1 || numGrupos > 12) {
                JOptionPane.showMessageDialog(null, "❌ Número inválido, debe estar entre 1 y 12.");
            }
        } while (numGrupos < 1 || numGrupos > 12);

        Materia materia = new Materia(codMat, nomMat, numGrupos, null, 0);

        // ==== CREAR TODOS LOS GRUPOS ====
        for (int i = 0; i < numGrupos; i++) {
            JOptionPane.showMessageDialog(null, "Creando grupo " + (i + 1) + " de " + numGrupos);

            int codGrupo;
            do {
                codGrupo = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el código del grupo (1 a 60):"));
                if (codGrupo < 1 || codGrupo > 60 || materia.buscarGrupo(codGrupo) != "No existe un grupo con este código de grupo") {
                    JOptionPane.showMessageDialog(null, "❌ Código inválido o ya existe. Intente de nuevo.");
                    codGrupo = -1;
                }
            } while (codGrupo == -1);

            String profesor;
            do {
                profesor = JOptionPane.showInputDialog("Ingrese el nombre del profesor:");
                if (profesor == null || profesor.trim().isEmpty()) {
                    JOptionPane.showMessageDialog(null, "❌ El nombre no puede estar vacío.");
                    profesor = null;
                }
            } while (profesor == null);

            double promGrupo;
            do {
                promGrupo = Double.parseDouble(JOptionPane.showInputDialog("Ingrese el promedio del grupo (0.0 a 5.0):"));
                if (promGrupo < 0.0 || promGrupo > 5.0) {
                    JOptionPane.showMessageDialog(null, "❌ Promedio inválido, debe estar entre 0.0 y 5.0.");
                }
            } while (promGrupo < 0.0 || promGrupo > 5.0);

            int numEstudiantes;
            do {
                numEstudiantes = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el número FINAL de estudiantes (0 a 25):"));
                if (numEstudiantes < 0 || numEstudiantes > 25) {
                    JOptionPane.showMessageDialog(null, "❌ Número inválido, debe estar entre 0 y 25.");
                }
            } while (numEstudiantes < 0 || numEstudiantes > 25);

            int ganaron;
            do {
                ganaron = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el número de estudiantes que GANARON (0 a " + numEstudiantes + "):"));
                if (ganaron < 0 || ganaron > numEstudiantes) {
                    JOptionPane.showMessageDialog(null, "❌ Valor inválido, debe estar entre 0 y " + numEstudiantes);
                }
            } while (ganaron < 0 || ganaron > numEstudiantes);

            GrupoMateria grupo = new GrupoMateria(codGrupo, profesor, promGrupo, numEstudiantes, ganaron);
            materia.agregarGrupo(grupo);
        }

        // ==== MENÚ DE OPCIONES ====
        int opcion = 0;
        do {
            opcion = Integer.parseInt(JOptionPane.showInputDialog(
                    "=== MENÚ ===\n"
                    + "1. Mostrar reporte completo\n"
                    + "2. Calcular porcentaje que perdió un grupo\n"
                    + "3. Buscar grupo por código\n"
                    + "4. Obtener mayor promedio de grupo\n"
                    + "5. Modificar profesor de un grupo\n"
                    + "6. Salir\n"
                    + "Seleccione una opción:"));

            switch (opcion) {
                case 1:
                    JOptionPane.showMessageDialog(null, materia.toString());
                    break;

                case 2:
                    int codGrupoPerdio = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el código del grupo:"));
                    String grupoInfo = materia.buscarGrupo(codGrupoPerdio);
                    if (!grupoInfo.contains("No existe")) {
                        for (int i = 0; i < materia.getIndice(); i++) {
                            if (materia.buscarGrupo(codGrupoPerdio).contains("Codigo del grupo: " + codGrupoPerdio)) {
                                double porcentaje = materia.grupoMateria[i].porcentajeQuePerdio();
                                JOptionPane.showMessageDialog(null, "El " + porcentaje + "% de estudiantes PERDIÓ en el grupo " + codGrupoPerdio);
                                break;
                            }
                        }
                    } else {
                        JOptionPane.showMessageDialog(null, grupoInfo);
                    }
                    break;

                case 3:
                    int codGrupoBuscar = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el código del grupo:"));
                    JOptionPane.showMessageDialog(null, materia.buscarGrupo(codGrupoBuscar));
                    break;

                case 4:
                    JOptionPane.showMessageDialog(null, "El mayor promedio de grupo es: " + materia.mayorPromedioDeGrupo());
                    break;

                case 5:
                    int codGrupoMod = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el código del grupo:"));
                    String nuevoProfesor;
                    do {
                        nuevoProfesor = JOptionPane.showInputDialog("Ingrese el nuevo nombre del profesor:");
                        if (nuevoProfesor == null || nuevoProfesor.trim().isEmpty()) {
                            JOptionPane.showMessageDialog(null, "❌ El nombre no puede estar vacío.");
                            nuevoProfesor = null;
                        }
                    } while (nuevoProfesor == null);
                    materia.modificarProfesor(codGrupoMod, nuevoProfesor);
                    break;

                case 6:
                    JOptionPane.showMessageDialog(null, "👋 Saliendo...");
                    break;

                default:
                    JOptionPane.showMessageDialog(null, "❌ Opción inválida.");
            }

        } while (opcion != 6);
    }
}

