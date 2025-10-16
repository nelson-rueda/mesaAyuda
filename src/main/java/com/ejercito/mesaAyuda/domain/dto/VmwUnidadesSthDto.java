package com.ejercito.mesaAyuda.domain.dto;

import com.ejercito.mesaAyuda.persistence.entity.VmwUnidadesSthPK;
import lombok.Data;

import java.math.BigDecimal;
@Data
public class VmwUnidadesSthDto {

    protected VmwUnidadesSthPK vmwUnidadesSthPK;
    private String descripcionDependencia;
    private String sigla;
    private String vigente;
    private BigDecimal undeConsecutivo;
}
