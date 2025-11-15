/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package persitencia.dao;

import modelo.Conductor;

/**
 *
 * @author Camilo
 */
public interface DaoConductor {
    Conductor buscar(int id);
    void guardar(Conductor conductor);
}
