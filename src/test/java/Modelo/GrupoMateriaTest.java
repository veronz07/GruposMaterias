/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package Modelo;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Vero
 */
public class GrupoMateriaTest {

    @Test
    public void testAgregarYBuscarGrupo() {
        Materia materia = new Materia("PROG1", "Programación", 2, null, 0);
        GrupoMateria grupo1 = new GrupoMateria(25, "Ing. López", 4.2, 18, 15);

        materia.agregarGrupo(grupo1);
        String resultado = materia.buscarGrupo(25);

        // Verifica que se encuentre el grupo y los datos correctos
        assertTrue(resultado.contains("Codigo del grupo: 25"));
        assertTrue(resultado.contains("Profesor del grupo:Ing. López"));
    }

    @Test
    public void testMayorPromedioDeGrupo() {
        Materia materia = new Materia("HIS01", "Historia", 3, null, 0);

        GrupoMateria g1 = new GrupoMateria(5, "Dra. Ruiz", 3.7, 20, 14);
        GrupoMateria g2 = new GrupoMateria(6, "Dr. Gómez", 4.9, 22, 20);
        GrupoMateria g3 = new GrupoMateria(7, "Lic. Torres", 3.1, 12, 8);

        materia.agregarGrupo(g1);
        materia.agregarGrupo(g2);
        materia.agregarGrupo(g3);

        double mayorProm = materia.mayorPromedioDeGrupo();

        assertEquals(4.9, mayorProm, 0.01);
    }

    @Test
    public void testModificarProfesor() {
        Materia materia = new Materia("BIO02", "Biología", 1, null, 0);
        GrupoMateria grupo = new GrupoMateria(12, "Mtra. Salazar", 3.4, 16, 12);

        materia.agregarGrupo(grupo);
        materia.modificarProfesor(12, "Mtro. Andrade");

        String resultado = materia.buscarGrupo(12);
        assertTrue(resultado.contains("Profesor del grupo:Mtro. Andrade"));
    }

    @Test
    public void testPorcentajeQuePerdio() {
        GrupoMateria grupo = new GrupoMateria(40, "Ing. Herrera", 2.8, 10, 6);
        double porcentaje = grupo.porcentajeQuePerdio();
        assertEquals(40.0, porcentaje, 0.01); // 4 de 10 perdieron
    }
}

