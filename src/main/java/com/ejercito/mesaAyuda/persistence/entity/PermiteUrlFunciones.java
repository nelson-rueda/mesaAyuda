
package com.ejercito.mesaAyuda.persistence.entity;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Transient;

/**
 *
 * @author nelson.rueda
 */
@Data
@Entity
@Table(name = "PERMITE_URL_FUNCIONES")

public class PermiteUrlFunciones implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(generator = "SEC_PERMITE_URL_FUNCION", strategy = GenerationType.SEQUENCE)
    @SequenceGenerator(name = "SEC_PERMITE_URL_FUNCION", sequenceName = "SEC_PERMITE_URL_FUNCION", allocationSize = 1)
    @Column(name = "ID")
    private BigDecimal id;
    @Column(name = "URL")
    private String url;
    @Column(name = "ESTADO")
    private boolean estado;
    @JoinColumn(name = "FUNCIONALIDAD_FK", referencedColumnName = "ID")
    @ManyToOne
    private Funcionalidad funcionalidadFk;

    @Transient
    public String getDescripcionEstado() {
        return (this.estado) ? "ACTIVO" : "INACTIVO";

    }

}
