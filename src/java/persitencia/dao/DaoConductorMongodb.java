/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package persitencia.dao;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import static com.mongodb.client.model.Filters.eq;
import modelo.Conductor;
import org.bson.Document;

/**
 *
 * @author Camilo
 */
public class DaoConductorMongodb implements DaoConductor {
    private final MongoCollection<Document> col;

    public DaoConductorMongodb(MongoDatabase db) {
        col = db.getCollection("conductores");
    }

    @Override
    public Conductor buscar(int id) {
        Document doc = col.find(eq("_id", id)).first();
        if (doc == null) return null;

        // ✅ MANEJO SEGURO: Usar get con valor por defecto
        return new Conductor(
                doc.getInteger("_id", 0), // Valor por defecto
                doc.getString("nombre"),
                doc.getString("apellido"),
                doc.getString("correo"),
                doc.getString("contrasena"),
                doc.getString("telefono"),
                doc.getString("experiencia"),
                doc.getString("licencia")
        );
    }

    @Override
    public void guardar(Conductor c) {
        // ✅ VALIDAR ANTES DE GUARDAR
        if (c == null) {
            throw new IllegalArgumentException("Conductor no puede ser nulo");
        }
        
        try {
            Document doc = new Document("_id", c.getId())
                    .append("nombre", c.getNombre())
                    .append("apellido", c.getApellido())
                    .append("correo", c.getCorreo())
                    .append("contrasena", c.getContrasena())
                    .append("telefono", c.getTelefono())
                    .append("experiencia", c.getExperiencia())
                    .append("licencia", c.getLicencia());

            col.insertOne(doc);
            System.out.println("Conductor guardado exitosamente en MongoDB - ID: " + c.getId());
        } catch (com.mongodb.MongoWriteException e) {
            if (e.getError().getCategory().equals(com.mongodb.ErrorCategory.DUPLICATE_KEY)) {
                System.err.println("El conductor con ID " + c.getId() + " ya existe");
                throw new RuntimeException("Conductor duplicado", e);
            }
            throw new RuntimeException("Error al guardar conductor: " + e.getMessage(), e);
        } catch (Exception e) {
            System.err.println("Error al guardar conductor en MongoDB: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Error al guardar conductor", e);
        }
    }
    
    // You might want to add update and delete methods too
    public void actualizar(Conductor c) {
        Document filter = new Document("_id", c.getId());
        Document update = new Document("$set", 
            new Document("nombre", c.getNombre())
                .append("apellido", c.getApellido())
                .append("correo", c.getCorreo())
                .append("contrasena", c.getContrasena())
                .append("telefono", c.getTelefono())
                .append("experiencia", c.getExperiencia())
                .append("licencia", c.getLicencia()));
        
        col.updateOne(filter, update);
    }
    
    
}
