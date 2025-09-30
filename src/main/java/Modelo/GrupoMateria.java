 /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author Vero
 */
public class GrupoMateria {
    private int codGrupo;
    private String profesor;
    private double promGrupo;
    private int numEstudiantes;
    private int ganaron;

    public GrupoMateria(int codGrupo, String profesor, double promGrupo, int numEstudiantes, int ganaron) {
        this.codGrupo = codGrupo;
        this.profesor = profesor;
        this.promGrupo = promGrupo;
        this.numEstudiantes = numEstudiantes;
        this.ganaron = ganaron;
    }
   
    //Getters:
    public int getCodGrupo(){
    return codGrupo;
    }
    public String getProfesor (){
    return profesor;
    }
    public double getPromGrupo(){
    return promGrupo;
    }
    public int getNumEstudiantes(){
    return numEstudiantes;
    }
    public int getGanaron(){
    return ganaron;
    }
    //Setters;
    public void setCodGrupo(int codGrupo){
    this.codGrupo= codGrupo;
    }
    public void setProfesor (String profesor){
    this.profesor= profesor;
    }
    public void setNumEstudiantes (int numEstudiantes){
    this.numEstudiantes= numEstudiantes;
    }
    public void setGanaron (int ganaron){
    this.ganaron= ganaron;
    }
    
    // to string
    @Override
    public String toString(){
        return "Grupo Materia: \n"
                + "Codigo del grupo: "+codGrupo+"\n"
                + "Profesor del grupo:"+profesor+"\n"
                + "Número de estudiantes FINALES:"+numEstudiantes+"\n"
                + "Estudiantes que pasaron la materia:"+ganaron+"\n";
    }
    
    public double porcentajeQuePerdio(){
        double perdieron = numEstudiantes - ganaron;
        double porcentaje= ((double)perdieron/numEstudiantes)*100 ;
        return porcentaje;
    }
}
