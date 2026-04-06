package Apuesta;

public class Apuesta {

    private int dinero_disp;
    private int goles_local;
    private int goles_visitante;
    private int apostado;

    /**
     * Constructor por defecto.
     */
    public Apuesta() {
    }

    /**
     * Constructor por parámetros.
     * 
     * @param dinero_disp  Dinero disponible para apostar.
     * @param goles_local  Goles que se espera que marque el equipo local.
     * @param goles_visitante  Goles que se espera que marque el equipo visitante.
     */
    public Apuesta(int dinero_disp, int goles_local, int goles_visitante) {
        this.dinero_disp = dinero_disp;
        this.goles_local = goles_local;
        this.goles_visitante = goles_visitante;
        this.apostado = 0;
    }

    /**
     * Obtiene el valor del atributo dinero_disp.
     * 
     * @return El dinero disponible para apostar.
     */
    public int getDinero_disp() {
        return dinero_disp;
    }

    /**
     * Modifica el valor del atributo dinero_disp.
     * 
     * @param dinero_disp  El nuevo valor del dinero disponible para apostar.
     */
    public void setDinero_disp(int dinero_disp) {
        this.dinero_disp = dinero_disp;
    }

    /**
     * Realiza una apuesta.
     * 
     * @param dinero  La cantidad de dinero a apostar.
     * @throws Exception  Si la cantidad a apostar es inferior a 1 o superior al saldo disponible.
     */
    public void apostar(int dinero) throws Exception {
        if (dinero <= 0) {
            throw new Exception("No se puede apostar menos de 1€");
        }

        if (dinero > getDinero_disp()) {
            throw new Exception("No se puede apostar mas de lo que tienes");
        }
        {
            setDinero_disp(getDinero_disp() - dinero);
            setApostado(dinero);
        }
    }

    /**
     * Comprueba si se ha acertado el resultado del partido.
     * 
     * @param local  Goles marcados por el equipo local.
     * @param visitante  Goles marcados por el equipo visitante.
     * @return True si se ha acertado el resultado, false en caso contrario.
     * @throws Exception  Si se intenta meter menos de 0 goles.
     */
    public boolean comprobar_resultado(int local, int visitante) throws Exception {
        boolean acertado = false;
        if ((local < 0) || (visitante) < 0) {
            throw new Exception("Un equipo no puede meter menos de 0 goles, por malo que sea");
        }

        if (getGoles_local() == local && getGoles_visitante() == visitante) {
            acertado = true;
        }
        return acertado;
    }

    /**
     * Cobra la apuesta.
     * 
     * @param cantidad_goles_local  Goles marcados por el equipo local.
     * @param cantidad_goles_visit  Goles marcados por el equipo visitante.
     * @throws Exception  Si no se ha acertado el resultado del partido.
     */
    void cobrar_apuesta(int cantidad_goles_local, int cantidad_goles_visit) throws Exception {

        if (comprobar_resultado(cantidad_goles_local, cantidad_goles_visit) == false) {
            throw new Exception("No se puede cobrar una apuesta no acertada");
        }
        setDinero_disp(getDinero_disp() + getApostado() * 10);

    }

    /**
     * Obtiene el valor del atributo goles_local.
     * 
     * @return Los goles que se espera que marque el equipo local.
     */
    private int getGoles_local() {
        return goles_local;
    }

    /**
     * Modifica el valor del atributo goles_local.
     * 
     * @param goles_local  Los nuevos goles que se espera que marque el equipo local.
     */
    private void setGoles_local(int goles_local) {
        this.goles_local = goles_local;
    }

    /**
     * Obtiene el valor del atributo goles_visitante.
     * 
     * @return Los goles que se espera que marque el equipo visitante.
     */
    private int getGoles_visitante() {
        return goles_visitante;
    }

    /**
     * Modifica el valor del atributo goles_visitante.
     * 
     * @param goles_visitante  Los nuevos goles que se espera que marque el equipo visitante.
     */
    private void setGoles_visitante(int goles_visitante) {
        this.goles_visitante = goles_visitante;
    }

    /**
     * Obtiene el valor del atributo apostado.
     * 
     * @return La cantidad de dinero apostada.
     */
    private int getApostado() {
        return apostado;
    }

    /**
     * Modifica el valor del atributo apostado.
     * 
     * @param apostado  La nueva cantidad de dinero apostada.
     */
    private void setApostado(int apostado) {
        this.apostado = apostado;
    }
}