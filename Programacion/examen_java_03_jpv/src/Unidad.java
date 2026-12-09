
public class Unidad {

public static int posicion [] [];
public static String nombre;
public static int maxImpacto ;
public static int impactoRecibido;
public static char Hundido;

public Unidad(int posicion, String nombre, int maxImpacto, int impactoRecibido, char Hundido){
    this.posicion = posicion;
    this.nombre = nombre;
    this.maxImpacto = maxImpacto;
    this.impactoRecibido = 0;
    this.Hundido = Hundido;

}

public static void recibirImpacto(){
    int impacto [][];
    int i = 0;
    int j = 0;
    do{
        i++;
        j++;
    }while (impacto[i][j] != Jugador.Disparo || (i > Tablero.maxTamanio || j > Tablero.maxTamanio))
        if (impacto[i][j] == this.posicion){
            Tablero.Casilla[i][j] = Tablero.Hit;
            this.impactoRecibido ++;
        }else{
            Tablero.Casilla[i][j] = Tablero.Miss;
        }
}


}
