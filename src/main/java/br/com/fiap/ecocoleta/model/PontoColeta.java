package br.com.fiap.ecocoleta.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "PONTO_COLETA")
public class PontoColeta {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "ponto_coleta_seq")
    @SequenceGenerator(
            name = "ponto_coleta_seq",
            sequenceName = "PONTO_COLETA_SEQ",
            allocationSize = 1
    )
    @Column(name = "ID_PONTO_COLETA")
    private Long idPontoColeta;

    @NotBlank(message = "O nome do ponto é obrigatório")
    @Size(max = 100, message = "O nome do ponto deve ter no máximo 100 caracteres")
    @Column(name = "NOME_PONTO", nullable = false, length = 100)
    private String nomePonto;

    @Size(max = 100, message = "A localização deve ter no máximo 100 caracteres")
    @Column(name = "LOCALIZACAO", length = 100)
    private String localizacao;

    @NotNull(message = "A capacidade máxima é obrigatória")
    @Positive(message = "A capacidade máxima deve ser maior que zero")
    @Column(name = "CAPACIDADE_MAXIMA", nullable = false)
    private Integer capacidadeMaxima;

    @NotBlank(message = "O status do ponto é obrigatório")
    @Size(max = 20, message = "O status deve ter no máximo 20 caracteres")
    @Column(name = "STATUS_PONTO", length = 20)
    private String statusPonto;

    public Long getIdPontoColeta() {
        return idPontoColeta;
    }

    public void setIdPontoColeta(Long idPontoColeta) {
        this.idPontoColeta = idPontoColeta;
    }

    public String getNomePonto() {
        return nomePonto;
    }

    public void setNomePonto(String nomePonto) {
        this.nomePonto = nomePonto;
    }

    public String getLocalizacao() {
        return localizacao;
    }

    public void setLocalizacao(String localizacao) {
        this.localizacao = localizacao;
    }

    public Integer getCapacidadeMaxima() {
        return capacidadeMaxima;
    }

    public void setCapacidadeMaxima(Integer capacidadeMaxima) {
        this.capacidadeMaxima = capacidadeMaxima;
    }

    public String getStatusPonto() {
        return statusPonto;
    }

    public void setStatusPonto(String statusPonto) {
        this.statusPonto = statusPonto;
    }
}