/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ejercito.mesaAyuda.persistence.entity;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;

/**
 *
 * @author nelson.rueda
 */
@Data
@Entity
@Table(name = "VMW_SIGLAS_STH")

public class VmwSiglasSth implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id

    @Column(name = "ID_SIGLA")
    private BigDecimal idSigla;
    @Column(name = "SIGLA")
    private String sigla;
    @OneToMany(mappedBy = "idSigla")
    private List<VmwUnidadesSth> vmwUnidadesSthList;

    public VmwSiglasSth() {
    }

    public VmwSiglasSth(BigDecimal idSigla) {
        this.idSigla = idSigla;
    }

    public VmwSiglasSth(BigDecimal idSigla, String sigla) {
        this.idSigla = idSigla;
        this.sigla = sigla;
    }


}
