/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entornos3t2;

/**
 * Esto es un comentario genérico de pakemons, esta clase es un pakemon.
 * Puedes encontrar el proyecto en
 * @see "https://github.com/PacoIESJM/ExamDistancia.git"
 * @author Guillermo González
 * @version 0.1v
 */
public class Pakemon {

    /**
     * estas son unas variables de pakemons. Te dan su nombre, si te pasaste el juego y los pokemon y pakeballs que tienes.
     */
    private String nombreJugador; //nombre del jugador, se pide al crear el juego
    private boolean juegoPasado; //indica si se ha pasado el juego o aún no
    private int pakemonCapturados; //indica los pakemon que tiene el jugador en su poder
    private int pakeballs; //disponibles para capturar pakemons

    /**
     * Este es nuestro constructor, se pasa el nombre aquí y te pone "Vago" también.
     * Pone los pokemon capturados a 0 y el juego aún nos e ha pasado.
     * @param nombreIn 
     */
    public Pakemon(String nombreIn) {
        if (nombreIn.equals("")) {
            this.nombreJugador = "Vago/a";
        } else {
            this.nombreJugador = nombreIn;
        }
        this.juegoPasado = false;
        this.pakemonCapturados = 0;
    }

    /**
     * Este método captura a un pakemon, no deja capturar si no hay pakeballs.
     * Mew no es capturable
     * @param nombrePakemon
     * @return 
     */
    public boolean capturarPakemon(String nombrePakemon) {
        if (this.pakeballs == 0) {
            System.out.println("No se puede capturar");
            return false;
        } else if (nombrePakemon.equals("Mew")) {
            System.out.println("Casi imposible, majo");
            return false;
        } else {
            System.out.println("¡Capturado!");
            this.pakeballs--;
            return true;

        }
    }
    /**
     * Coge 1 pakeball
     */
    public void cogerPakeball() {
        this.pakeballs++;
        System.out.println("Se ha encontrado una Pakeball");
    }
    /**
     * Comprueba la clave.
     * @param claveFin
     * @return 
     */
    public String decirClaveFinal(int claveFin) {
        if (claveFin == 1223424345) {
            return "¡Has ganado!";
        } else {
            return "¡Chicos, hay que estudiar más!";
        }
    }

    /**
     * Getter del nombre.
     * @return 
     */
    public String getNombreJugador() {
        return nombreJugador;
    }
    /**
     * Setter del nombre.
     * @param nombreJugador 
     */
    public void setNombreJugador(String nombreJugador) {
        this.nombreJugador = nombreJugador;
    }
    /**
     * booleano que comprueba ganar o perder.
     * @return 
     */
    public boolean isJuegoPasado() {
        return juegoPasado;
    }

    /**
     * Setter de ganar el juego.
     * @param juegoPasado 
     */
    public void setJuegoPasado(boolean juegoPasado) {
        this.juegoPasado = juegoPasado;
    }
    /**
     * Getter de ganar el juego.
     * @return 
     */
    public int getPakemonCapturados() {
        return pakemonCapturados;
    }

    /**
     * Setter de tus pakemons.
     * @param pakemonCapturados 
     */
    public void setPakemonCapturados(int pakemonCapturados) {
        this.pakemonCapturados = pakemonCapturados;
    }
    /**
     * Develve tus pakeballs.
     * @return 
     */
    public int getPakeballs() {
        return pakeballs;
    }
    /**
     * Actualiza tus pakeballs.
     * @param pakeballs 
     */
    public void setPakeballs(int pakeballs) {
        this.pakeballs = pakeballs;
    }

}
