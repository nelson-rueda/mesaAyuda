
package com.ejercito.mesaAyuda.persistence.entity;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

/**
 *
 * @author nelson.rueda
 */
@Data
@Entity
@Table(name = "EMPLEADO_X_DEPEN_UNIDAD")
public class EmpleadoXDepenUnidad implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(generator = "SEC_EMPLEADO_X_DEP_UNIDAD", strategy = GenerationType.SEQUENCE)
    @SequenceGenerator(name = "SEC_EMPLEADO_X_DEP_UNIDAD", sequenceName = "SEC_EMPLEADO_X_DEP_UNIDAD", allocationSize = 1)
    @Column(name = "ID")
    private BigDecimal id;
    @Column(name = "FECHA_CREA")
    private Date fechaCrea;
    @Column(name = "QUIEN_CREA")
    private String quienCrea;
    @Column(name = "FECHA_MODIFICA")
    private Date fechaModifica;
    @Column(name = "QUIEN_MODIFICA")
    private String quienModifica;
    @JoinColumn(name = "EMPLEADO_FK", referencedColumnName = "ID")
    @ManyToOne
    private Empleado empleadoFk;
    @JoinColumn(name = "AREA_DEP_X_UNI_FK", referencedColumnName = "ID")
    @ManyToOne
    private AreaDepenXUnidad areadepenXUnidadFk;

}
