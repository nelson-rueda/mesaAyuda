package com.ejercito.mesaAyuda.domain.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class VmwSiglasSthDto{


	private BigDecimal idSigla;
	private String sigla;
	private List<VmwUnidadesSthDto> vmwUnidadesSiathList;
	
}
