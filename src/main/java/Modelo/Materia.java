/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import javax.swing.JOptionPane;

/**
 *
 * @author Vero
 */
public class Materia {

    private String codMat;
    private String nomMat;
    private int numGrupos;
    public GrupoMateria[] grupoMateria;
    private int indice;

    public Materia(String codMat, String nomMat, int numGrupos, GrupoMateria[] grupos, int indice) {
        this.codMat = codMat;
        this.nomMat = nomMat;
        this.numGrupos = numGrupos;
        this.grupoMateria = new GrupoMateria[numGrupos];
        this.indice = 0;
    }

    public void agregarGrupo(GrupoMateria grupo) {
        if (indice < numGrupos) {
            grupoMateria[indice] = grupo;
            indice++;
        } else {
            JOptionPane.showMessageDialog(null, "No se pueden agregar más grupos a esta materia: ");
        }
    }

    // getters
    public String getCodMat() {
        return codMat;
    }

    public String getNomMat() {
        return nomMat;
    }

    public int getNumGrupos() {
        return numGrupos;
    }

    public int getIndice() {
        return indice;
    }

    //setters
    public void setCodMat(String codMat) {
        this.codMat = codMat;
    }

    public void setNomMat(String nomMat) {
        this.nomMat = nomMat;
    }

    @Override
    public String toString() {
        String info = "Materia:" + nomMat + ".\n"
                + "Codigo de la materia: " + codMat + "\n"
                + "Número de grupos: " + numGrupos + "\n";
        for (int i = 0; i < indice; i++) {
            info += grupoMateria[i].toString() + "\n";
        }
        return info;
    }

    public String buscarGrupo(int codGrupo) {
        for (int i = 0; i < indice; i++) {
            if (grupoMateria[i].getCodGrupo() == codGrupo) {
                return grupoMateria[i].toString();
            }
        }
        return "No existe un grupo con este código de grupo";
    }

    public double mayorPromedioDeGrupo() {
        if (indice == 0) {
            return 0;
        }
        double mayor = grupoMateria[0].getPromGrupo();
        for (int i = 0; i < indice; i++) {
            if (grupoMateria[i].getPromGrupo() > mayor) {
                mayor = grupoMateria[i].getPromGrupo();
            }
        }
        return mayor;
    }

    public void modificarProfesor(int codGrupo, String otroProfesor) {
        
        for (int i = 0; i < indice; i++) {
            if (grupoMateria[i].getCodGrupo() == codGrupo) {
                
                grupoMateria[i].setProfesor(otroProfesor);
                JOptionPane.showMessageDialog(null, "El profesor ha sido modificado correctamente");
                return;
            }
        }JOptionPane.showMessageDialog(null,"El grupo con codigo: "+ codGrupo+", No se ha encontrado.");
        

    }

}
