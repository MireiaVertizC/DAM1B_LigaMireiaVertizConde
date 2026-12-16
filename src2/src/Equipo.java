public class Equipo {
    public static final int NUM_MAX_JUGADORES = 22;
    private String ciudad;
    private String nombre;
    private Jugador[] listaJugadores;


    public Equipo(String ciudad, String nombre) {
        this.ciudad = ciudad;
        this.nombre = nombre;
        this.listaJugadores = new Jugador[NUM_MAX_JUGADORES];
    }

    public String getCiudad() {
        return ciudad;
    }

    public String getNombre() {
        return nombre;
    }

    public Jugador[] getListaJugadores() {
        return listaJugadores;
    }

    public int getNumJugadores(){
        for (int i=0;i<listaJugadores.length; i++){
            if(listaJugadores[i] == null){
                return i;
            }
        }
        return NUM_MAX_JUGADORES;
    }

    public void mostrarListaJugadores(){
        for(Jugador jugador: listaJugadores){
            if(jugador != null){
                System.out.println(jugador.getNombre()+
                        jugador.getPosicion()+ jugador.getEdad()+
                        jugador.getNacionalidad()+jugador.isLesionado());
            }
        }
    }

    public void adquirirJugador(Jugador jugador){
        int indice = getNumJugadores();
        if(indice==NUM_MAX_JUGADORES){
            System.out.println("El equipo está lleno");
        } else {
            listaJugadores[indice] = jugador;
        }
    }

    public void venderJugador(String nombreJugador){
        //int indice = getNumJugadores();
        for(int i = 0; i < listaJugadores.length;i++){
            if(listaJugadores[i].getNombre().equalsIgnoreCase(nombreJugador)){
                listaJugadores[i] = null;
                for(int j = i; j< listaJugadores.length-1; j++){
                    listaJugadores[j] = listaJugadores[j+1];
                }
                listaJugadores[NUM_MAX_JUGADORES-1] = null;
            } else if (listaJugadores[i] == null) {
                System.out.println("Jugador no encontrado");
            }
        }
    }
}
