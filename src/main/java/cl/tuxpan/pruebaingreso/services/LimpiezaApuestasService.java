package cl.tuxpan.pruebaingreso.services;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import cl.tuxpan.pruebaingreso.models.ApuestaModel;
import cl.tuxpan.pruebaingreso.repositories.ApuestaRepository;

import java.util.List;
import java.util.regex.Pattern;

@Service
public class LimpiezaApuestasService {

    private final ApuestaRepository apuestaRepository;

    public LimpiezaApuestasService(ApuestaRepository apuestaRepository) {
        this.apuestaRepository = apuestaRepository;
    }

    @Scheduled(fixedRate = 120000) // cada 2 minutos (120000 ms)
    @Transactional
    public void eliminarApuestasInvalidas() {
        System.out.println("Ejecutando limpieza de apuestas inválidas...");

        List<ApuestaModel> items = apuestaRepository.findItemCorrupto();
        // Eliminar apuestas inválidas
        if (!items.isEmpty()) {
            apuestaRepository.deleteAll(items);
            System.out.println("Eliminadas " + items.size() + " apuestas inválidas.");
        } else {
            System.out.println("No existen apuestas invalidas");
        }
    }
}
