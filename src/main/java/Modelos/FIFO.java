
package Modelos;

public class FIFO extends Thread{
    
    private int aciertos; 
    private int fallos; 

    private int[] referencias; 
    private int[] marcos; 

    private int posicionCambio; 

    public FIFO(int[] referencias, int NumeroDeMarcos) {
        this.referencias = referencias;
        this.marcos = new int[NumeroDeMarcos];
        
        this.aciertos = 0;
        this.fallos = 0;
        this.posicionCambio = 0;
        
        for(int i = 0; i<marcos.length; i++){
            marcos[i] = -1;
        } // el menos 1 sirve para establecer que ese marco esta vacio
    }

    public boolean buscarPag(int pagina){
        for(int i = 0; i< marcos.length; i++){
            if(marcos[i] == pagina){
                return true; 
            }
        }
        return false; 
    }
    
    public void verificacionDato(int pagina){
        boolean verificacion = buscarPag(pagina);
        if(verificacion){
            aciertos = aciertos+1;
        }else{
            fallos = fallos+1; 
            
            marcos[posicionCambio]= pagina;   // almacena la pagina en el marco
            posicionCambio = posicionCambio+1;  // indica cual es el siguiente marco
            
            if(posicionCambio == marcos.length){
                posicionCambio=0; 
            }
        }
    }
}
