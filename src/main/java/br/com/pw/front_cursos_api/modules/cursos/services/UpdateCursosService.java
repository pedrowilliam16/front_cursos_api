package br.com.pw.front_cursos_api.modules.cursos.services;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import br.com.pw.front_cursos_api.modules.cursos.dto.CreateCursoDTO;

@Service
public class UpdateCursosService {
    
    @Value("${host.api.cursos.api}")
    private String hostAPICursos;

    public void executeUpdate(String id, CreateCursoDTO createCursoDTO) {
    RestTemplate rt = new RestTemplate();
    HttpHeaders headers = new HttpHeaders();
    headers.setContentType(MediaType.APPLICATION_JSON);

    String url = hostAPICursos.concat("/cursos/").concat(id);

    HttpEntity<CreateCursoDTO> request = new HttpEntity<>(createCursoDTO, headers);

    ResponseEntity<String> response = rt.exchange(
        url,
        HttpMethod.PUT,
        request,
        String.class
    );

    System.out.println(response.getBody());
}
}
