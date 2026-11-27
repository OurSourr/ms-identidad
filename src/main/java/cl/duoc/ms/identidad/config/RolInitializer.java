package cl.duoc.ms.identidad.config;

import cl.duoc.ms.identidad.entity.Rol;
import cl.duoc.ms.identidad.repository.RolRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * Inicializa los roles necesarios para el funcionamiento
 * del microservicio de identidad.
 *
 * No modifica ni duplica los roles existentes.
 */
@Component
public class RolInitializer implements CommandLineRunner {

    @Autowired
    private RolRepository rolRepository;

    @Override
    public void run(String... args) {

        crearRolSiNoExiste(
                "ROLE_CLIENTE",
                "Cliente de la aplicación Our Sour"
        );

        crearRolSiNoExiste(
                "ROLE_ADMIN",
                "Administrador de la aplicación Our Sour"
        );
    }

    private void crearRolSiNoExiste(
            String nombre,
            String descripcion) {

        if (rolRepository.findByNombre(nombre).isEmpty()) {

            Rol rol = new Rol();
            rol.setNombre(nombre);
            rol.setDescripcion(descripcion);

            rolRepository.save(rol);
        }
    }
}