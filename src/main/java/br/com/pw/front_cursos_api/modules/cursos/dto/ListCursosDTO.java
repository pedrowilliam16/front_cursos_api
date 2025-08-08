package br.com.pw.front_cursos_api.modules.cursos.dto;

import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ListCursosDTO {
    private String id;
    private String category;
    private String nome;
    private String active;
    private Date createdAt;
     private Date updateAt;

}
