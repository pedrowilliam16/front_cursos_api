package br.com.pw.front_cursos_api.modules.cursos.services;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import br.com.pw.front_cursos_api.modules.cursos.dto.CreateCursoDTO;

@Service
public class CreateCursosService {
    @Value("${host.api.cursos.api}")
    private String hostAPICursos;

    public void execute (CreateCursoDTO createCursoDTO) {
        RestTemplate rt = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);


        String url = hostAPICursos.concat("/cursos/");

        HttpEntity<CreateCursoDTO> request = new HttpEntity<>(createCursoDTO, headers);
        var result = rt.postForObject(url, request, String.class);
        System.out.println(result);
    }
}
