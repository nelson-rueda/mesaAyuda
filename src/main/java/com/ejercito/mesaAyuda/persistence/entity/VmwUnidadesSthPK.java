/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ejercito.mesaAyuda.persistence.entity;

import lombok.Data;

import java.io.Serializable;
import java.math.BigInteger;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Embeddable;

/**
 *
 * @author nelson.rueda
 */
@Data
@Embeddable
public class VmwUnidadesSthPK implements Serializable {

    @Column(name = "FUERZA")
    private Integer fuerza;
    @Column(name = "CONSECUTIVO")
    private BigInteger consecutivo;




}
