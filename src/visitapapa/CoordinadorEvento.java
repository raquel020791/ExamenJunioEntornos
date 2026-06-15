/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

package visitapapa;

/**
 *
 * @author Pacoep
 */

/**
 * 
 *@author Raquel Gonzalez
 *@version v1.0
 *@see <a> href https://github.com/PacoIESJM/ExamenEntornosPapa.git URL del proyecto de GitHub </a>
 */
public class CoordinadorEvento {

    /** Nombre del coordinador*/
    private String nombre;
    /** Número de id del coordinador */
    private int id;
    /** Especialidad que tiene el coordinador */
    private Especialidad especialidad;

    /**
     * 
     * @param nombre Nombre del coordinador
     * @param id Número de id del coordinador
     * @param especialidad Especialidad que tiene el coordinador
     */
    public CoordinadorEvento(String nombre, int id, Especialidad especialidad) {
        this.nombre = nombre;
        this.id = id;
        this.especialidad = especialidad;
    }

    /**
     * 
     * @return devuelve el id del coordinador.
     */
    public int getId() {
        return id;
    }

    /**
     * 
     * @return devuelve la Especialidad que tiene el coordinador
     */
    public Especialidad getEspecialidad() {
        return especialidad;
    }

    /**
     * 
     * @return Devuelve el nombre del coordinador.
     */
    public String getNombre() {
        return nombre;
    }
}

