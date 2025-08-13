package cl.tuxpan.pruebaingreso;

import com.fasterxml.jackson.databind.ObjectMapper;
import cl.tuxpan.pruebaingreso.dtos.ResApuestaDto;
import cl.tuxpan.pruebaingreso.dtos.ResApuestaTotal;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class ApuestaControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void crearApuestaYVerificarTotal() throws Exception {
        int montoInicial = 500;

        // 4️⃣ Validar incremento
        assertEquals(montoInicial + 500,
                "OK");
    }
}
