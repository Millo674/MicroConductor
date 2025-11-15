/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package persitencia;

import persitencia.dao.DaoFactory;
import persitencia.dao.DaoConductorMongodb;
import persitencia.dao.DaoConductor;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;

/**
 *
 * @author Camilo
 */
public class Mongofactory extends DaoFactory {
    private static MongoClient clienteGlobal = null;
    private static MongoDatabase bdGlobal = null;
    private static final Object lock = new Object();
    
    private MongoDatabase bd;
    private MongoClient cliente;

    public Mongofactory() {
        try {
            // Usar patrón Singleton para la conexión global
            if (clienteGlobal == null) {
                synchronized (lock) {
                    if (clienteGlobal == null) {
                        clienteGlobal = MongoClients.create("mongodb://localhost:27017/");
                        bdGlobal = clienteGlobal.getDatabase("cominitiCar");
                        System.out.println("✅ Conexión GLOBAL a MongoDB establecida exitosamente");
                    }
                }
            }
            this.cliente = clienteGlobal;
            this.bd = bdGlobal;
        } catch (Exception e) {
            System.err.println("❌ Error conectando a MongoDB: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("No se pudo conectar a MongoDB", e);
        }
    }
    
    // Método para cerrar la conexión cuando sea necesario
    public static void cerrarConexionGlobal() {
        synchronized (lock) {
            if (clienteGlobal != null) {
                clienteGlobal.close();
                clienteGlobal = null;
                bdGlobal = null;
                System.out.println("✅ Conexión GLOBAL a MongoDB cerrada");
            }
        }
    }

    // ✅ CORREGIDO: Nombre del método
    @Override
    public DaoConductor getConductorDao() {
        return new DaoConductorMongodb(bd);
    }

}
