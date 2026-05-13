package br.com.fiap.ecocoleta.model;

import jakarta.persistence.*;

import java.time.LocalDate;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

@Entity
@Table(name = "COLETA_RESIDUO")
public class ColetaResiduo {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "coleta_residuo_seq")
    @SequenceGenerator(
            name = "coleta_residuo_seq",
            sequenceName = "COLETA_RESIDUO_SEQ",
            allocationSize = 1
    )
    @Column(name = "ID_COLETA")
    private Long idColeta;

    @NotNull(message = "A data da coleta é obrigatória")
    @Column(name = "DATA_COLETA", nullable = false)
    private LocalDate dataColeta;

    @NotNull(message = "A quantidade é obrigatória")
    @Positive(message = "A quantidade deve ser maior que zero")
    @Column(name = "QUANTIDADE", nullable = false)
    private Integer quantidade;

    @NotNull(message = "O ID do ponto de coleta é obrigatório")
    @Column(name = "ID_PONTO_COLETA", nullable = false)
    private Long idPontoColeta;

    @NotNull(message = "O ID do tipo de resíduo é obrigatório")
    @Column(name = "ID_TIPO_RESIDUO", nullable = false)
    private Long idTipoResiduo;

    public Long getIdColeta() {
        return idColeta;
    }

    public void setIdColeta(Long idColeta) {
        this.idColeta = idColeta;
    }

    public LocalDate getDataColeta() {
        return dataColeta;
    }

    public void setDataColeta(LocalDate dataColeta) {
        this.dataColeta = dataColeta;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }

    public Long getIdPontoColeta() {
        return idPontoColeta;
    }

    public void setIdPontoColeta(Long idPontoColeta) {
        this.idPontoColeta = idPontoColeta;
    }

    public Long getIdTipoResiduo() {
        return idTipoResiduo;
    }

    public void setIdTipoResiduo(Long idTipoResiduo) {
        this.idTipoResiduo = idTipoResiduo;
    }
}