/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package persitencia.dao;


import persitencia.Mongofactory;
import persitencia.dao.DaoConductor;

/**
 *
 * @author Camilo
 */
public abstract class DaoFactory {
    public static final int MONGODB = 1;
    
    public abstract DaoConductor getConductorDao();
    
    public static DaoFactory getDaoFactory(int tipoBD){
        switch (tipoBD) {
            case MONGODB:
                return new Mongofactory();
            default:
                throw new IllegalArgumentException("Tipo de BD no soportado: " + tipoBD);
        }
    }
}
