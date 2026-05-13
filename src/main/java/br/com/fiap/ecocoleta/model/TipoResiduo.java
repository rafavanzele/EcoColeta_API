package br.com.fiap.ecocoleta.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;


@Entity
@Table(name = "ECO_TIPO_RESIDUO")
public class TipoResiduo {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "tipo_residuo_seq")
    @SequenceGenerator(
            name = "tipo_residuo_seq",
            sequenceName = "SEQ_ECO_TIPO_RESIDUO",
            allocationSize = 1
    )
    @Column(name = "ID_TIPO_RESIDUO")
    private Long idTipoResiduo;

    @NotBlank(message = "O nome do tipo é obrigatório")
    @Size(max = 50, message = "O nome deve ter no máximo 50 caracteres")
    @Column(name = "NOME_TIPO", nullable = false)
    private String nomeTipo;

    @Size(max = 100, message = "A descrição deve ter no máximo 100 caracteres")
    @Column(name = "DESCRICAO")
    private String descricao;

    @NotNull(message = "O campo reciclável é obrigatório")
    @Column(name = "RECICLAVEL", columnDefinition = "CHAR(1)")
    private String reciclavel;

    public Long getIdTipoResiduo() {
        return idTipoResiduo;
    }

    public void setIdTipoResiduo(Long idTipoResiduo) {
        this.idTipoResiduo = idTipoResiduo;
    }

    public String getNomeTipo() {
        return nomeTipo;
    }

    public void setNomeTipo(String nomeTipo) {
        this.nomeTipo = nomeTipo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getReciclavel() {
        return reciclavel;
    }

    public void setReciclavel(String reciclavel) {
        this.reciclavel = reciclavel;
    }
}