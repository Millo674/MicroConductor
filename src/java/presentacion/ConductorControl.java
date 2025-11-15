/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package presentacion;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import servicio.ConductorServicio;
import com.google.gson.Gson;
import dto.conductorDto;
import jakarta.servlet.annotation.*;
import modelo.Conductor;


@WebServlet("/conductor")
public class ConductorControl extends HttpServlet{
    private ConductorServicio service = new ConductorServicio();
    private Gson gson = new Gson();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("application/json; charset=UTF-8");
        
        try {
            // Establecer charset correcto
            req.setCharacterEncoding("UTF-8");
            
            // Obtener el content-length (puede ser -1 si la petición usa chunked)
            int contentLength = req.getContentLength();
            System.out.println("📊 Content-Length: " + contentLength);
            System.out.println("📊 Content-Type: " + req.getContentType());

            // Leer JSON del body de forma robusta. No rechazamos por contentLength <= 0
            // porque algunos clientes (Postman, curl con chunked) envían contentLength = -1.
            StringBuilder jsonBuilder = new StringBuilder();
            java.io.InputStream inputStream = req.getInputStream();
            byte[] buffer = new byte[1024];
            int bytesRead;
            while ((bytesRead = inputStream.read(buffer)) != -1) {
                jsonBuilder.append(new String(buffer, 0, bytesRead, "UTF-8"));
            }

            String jsonStr = jsonBuilder.toString().trim();
            System.out.println("📥 JSON recibido: " + jsonStr);
            
            // Validar que el JSON no esté vacío
            if (jsonStr.isEmpty()) {
                resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                resp.getWriter().write("{\"error\":\"El cuerpo de la petición está vacío\"}");
                return;
            }
            
            // Convertir JSON a DTO
            conductorDto dto = gson.fromJson(jsonStr, conductorDto.class);
            
            // Validar que el DTO no sea nulo
            if (dto == null) {
                resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                resp.getWriter().write("{\"error\":\"Datos inválidos\"}");
                return;
            }

            service.registrarConductor(dto);

            // Respuesta JSON de éxito
            resp.setStatus(HttpServletResponse.SC_CREATED);
            resp.getWriter().write("{\"mensaje\":\"Conductor registrado exitosamente\"}");
            System.out.println("✅ Respuesta enviada correctamente");
            
        } catch (Exception e) {
            // Manejo de errores
            System.err.println("❌ Error en doPost: " + e.getMessage());
            e.printStackTrace();
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            resp.getWriter().write("{\"error\":\"" + e.getMessage() + "\"}");
        }
    }
    
    // ✅ Agregar método GET para buscar conductores
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        
        String idParam = req.getParameter("id");
        if (idParam != null) {
            try {
                int id = Integer.parseInt(idParam);
                Conductor conductor = service.buscarConductor(id);
                
                resp.setContentType("application/json");
                if (conductor != null) {
                    // Convertir a JSON
                    resp.getWriter().write(gson.toJson(conductor));
                } else {
                    resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
                    resp.getWriter().write("{\"error\":\"Conductor no encontrado\"}");
                }
            } catch (NumberFormatException e) {
                resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                resp.getWriter().write("{\"error\":\"ID inválido\"}");
            }
        }
    }
}
