package br.com.pw.front_cursos_api.modules.cursos.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import br.com.pw.front_cursos_api.modules.cursos.dto.ListCursosDTO;

@Service
public class ListCursosService {
        @Value("${host.api.cursos.api}")
        private String hostAPICursos;

        public List<ListCursosDTO> execute() {
        RestTemplate rt = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();

        HttpEntity<Object> request = new HttpEntity<>(headers);

        ParameterizedTypeReference<List<ListCursosDTO>> responseType = new ParameterizedTypeReference<>() {};

        String url = hostAPICursos.concat("/cursos/");

        var result = rt.exchange(url, HttpMethod.GET, request, responseType);

        return result.getBody();
    }
}
