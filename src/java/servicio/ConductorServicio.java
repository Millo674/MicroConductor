/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servicio;

import dto.conductorDto;
import modelo.Conductor;

import persitencia.dao.DaoConductor;
import persitencia.dao.DaoFactory;

/**
 *
 * @author Camilo
 */
public class ConductorServicio {
    private final DaoConductor daoConductor;
    
    public ConductorServicio(){
        DaoFactory dao = DaoFactory.getDaoFactory(DaoFactory.MONGODB);
        this.daoConductor = dao.getConductorDao(); // ✅ Ahora funciona
    }
    
    // ✅ IMPLEMENTADO: Convierte DTO a Modelo y guarda
    public void registrarConductor(conductorDto dto){
        try {
            System.out.println("🔹 Iniciando registro de conductor: " + dto.correo());
            
            // Convertir DTO a Modelo
            Conductor conductor = new Conductor(
                dto.id(),
                dto.nombre(),
                dto.apellido(),
                dto.correo(),
                dto.contrasena(),
                dto.telefono(),
                dto.experiencia(),
                dto.licencia()
            );
            
            // Validaciones de negocio
            validarConductor(conductor);
            
            // Guardar en BD
            daoConductor.guardar(conductor);
            System.out.println("✅ Conductor registrado: " + conductor.getCorreo());
        } catch (Exception e) {
            System.err.println("❌ Error al registrar conductor: " + e.getMessage());
            throw e;
        }
    }
    
    private void validarConductor(Conductor conductor) {
        if (conductor.getCorreo() == null || conductor.getCorreo().trim().isEmpty()) {
            throw new IllegalArgumentException("El correo es obligatorio");
        }
        // Más validaciones...
    }
    
    // ✅ Agregar más métodos del servicio
    public Conductor buscarConductor(int id) {
        return daoConductor.buscar(id);
    }
}
