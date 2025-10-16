
package com.ejercito.mesaAyuda.persistence.entity;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 *
 * @author nelson.rueda
 */
@Data
@Entity
@Table(name = "VMW_LUGARES_STH")
public class VmwLugaresSth implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Column(name = "CODIGO")
    private BigDecimal codigo;
    @Column(name = "DESCRIPCION")
    private String descripcion;
    @Column(name = "TIPO")
    private String tipo;
    @Column(name = "LUGE_PAPA")
    private Integer lugePapa;

}
