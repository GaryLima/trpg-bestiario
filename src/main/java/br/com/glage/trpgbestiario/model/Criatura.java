package br.com.glage.trpgbestiario.model;

import br.com.glage.trpgbestiario.model.enums.Tamanho;
import br.com.glage.trpgbestiario.model.enums.Tendencia;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.MongoId;
import org.w3c.dom.Text;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document
public class Criatura {

    @MongoId
    private String id;

    private String nome;
    private String nd;
    private Citacao citacao;
    private String descricao;
    private List<Classe> classes;
    private Tamanho tamanho;
    private Tendencia tendencia;
    private List<Caracteristica> caracteristicas;
    private String fonte;
}
