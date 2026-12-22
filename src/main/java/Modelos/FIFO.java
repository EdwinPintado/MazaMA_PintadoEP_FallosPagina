
package Modelos;

public class FIFO extends Thread{
    
    private int aciertos; 
    private int fallos; 
    
    private int numeroDeReferencias; 
    private int numeroDeMarcos; 
    private int[] referencias; 
    private int[] marcos; 
    private int posicionActual; 
    private int posicionCambio; 
    private int[][] historial; 
    private int[][] colorCasillas; 

    public FIFO(int numeroDeReferencias, int numeroDeMarcos, int[] referencias) {
        aciertos = 0;
        fallos = 0;
        
        this.numeroDeReferencias = numeroDeReferencias;
        this.numeroDeMarcos = numeroDeMarcos;
        this.referencias = referencias;
        marcos = new int[numeroDeMarcos];
        
        posicionActual = 0;
        posicionCambio = 0;
        
        historial = new int[numeroDeReferencias][numeroDeMarcos];
        colorCasillas = new int[numeroDeReferencias][numeroDeMarcos];
    }

    public int getAciertos() {
        return aciertos;
    }

    public void setAciertos(int aciertos) {
        this.aciertos = aciertos;
    }

    public int getFallos() {
        return fallos;
    }

    public void setFallos(int fallos) {
        this.fallos = fallos;
    }

    public int getNumeroDeReferencias() {
        return numeroDeReferencias;
    }

    public void setNumeroDeReferencias(int numeroDeReferencias) {
        this.numeroDeReferencias = numeroDeReferencias;
    }

    public int getNumeroDeMarcos() {
        return numeroDeMarcos;
    }

    public void setNumeroDeMarcos(int numeroDeMarcos) {
        this.numeroDeMarcos = numeroDeMarcos;
    }

    public int[] getReferencias() {
        return referencias;
    }

    public void setReferencias(int[] referencias) {
        this.referencias = referencias;
    }

    public int[] getMarcos() {
        return marcos;
    }

    public void setMarcos(int[] marcos) {
        this.marcos = marcos;
    }

    public int getPosicionActual() {
        return posicionActual;
    }

    public void setPosicionActual(int posicionActual) {
        this.posicionActual = posicionActual;
    }

    public int getPosicionCambio() {
        return posicionCambio;
    }

    public void setPosicionCambio(int posicionCambio) {
        this.posicionCambio = posicionCambio;
    }

    public int[][] getHistorial() {
        return historial;
    }

    public void setHistorial(int[][] historial) {
        this.historial = historial;
    }

    public int[][] getColorCasillas() {
        return colorCasillas;
    }

    public void setColorCasillas(int[][] colorCasillas) {
        this.colorCasillas = colorCasillas;
    }

    
    
    
}
