package br.com.pw.front_cursos_api.modules.cursos.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateCursoDTO {
    private String category;
    private String nome;
    private String active;
}
