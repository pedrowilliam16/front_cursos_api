package br.com.pw.front_cursos_api.modules.cursos.services;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class DeleteCursosService {
    @Value("${host.api.cursos.api}")
    private String hostAPICursos;

    public void execute(String id) {
        RestTemplate rt = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        String url = hostAPICursos.concat("/cursos/").concat(id);

        HttpEntity<Void> request = new HttpEntity<>(headers);

        ResponseEntity<String> response = rt.exchange(
            url,
            HttpMethod.DELETE,
            request,
            String.class
        );

        System.out.println("Resposta do DELETE: " + response.getBody());
    }
}
