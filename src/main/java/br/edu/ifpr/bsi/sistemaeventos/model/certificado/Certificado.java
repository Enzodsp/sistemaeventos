package br.edu.ifpr.bsi.sistemaeventos.model.certificado;

import br.edu.ifpr.bsi.sistemaeventos.model.GenericModel;
import br.edu.ifpr.bsi.sistemaeventos.model.inscricao.Inscricao;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "tb_certificado")
public class Certificado extends GenericModel {


    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "inscricao_id", nullable = false, unique = true)
    private Inscricao inscricao;

    @Column(name = "url_certificado")
    private String urlCertificado;

    @Column(name = "codigo_validacao", nullable = false, unique = true)
    private String codigoValidacao;

    @Column(name = "data_emissao")
    private LocalDateTime dataEmissao;

    @Column(nullable = false)
    private boolean emitido = false;
}
