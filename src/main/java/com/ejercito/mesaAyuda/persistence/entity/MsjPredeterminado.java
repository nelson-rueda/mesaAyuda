package com.ejercito.mesaAyuda.persistence.entity;

import lombok.Data;

import java.io.Serializable;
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
@Table(name = "MENSAJE_PREDETERMINADO")

public class MsjPredeterminado implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(generator = "SEC_MENSAJE_PREDETERMINADO", strategy = GenerationType.SEQUENCE)
    @SequenceGenerator(name = "SEC_MENSAJE_PREDETERMINADO", sequenceName = "SEC_MENSAJE_PREDETERMINADO", allocationSize = 1)
    @Column(name = "ID")
    private Long id;
    @Column(name = "CATEGORIA")
    private String categoria;
    @Column(name = "TIPO")
    private boolean tipo;
    @Column(name = "NOMBRE")
    private String nombre;
    @Column(name = "DESCRIPCION")
    private String descripcion;
    @JoinColumn(name = "EMPLEADO_FK", referencedColumnName = "ID")
    @ManyToOne
    private Empleado empleadoFk;
    @Column(name = "QUIEN_CREA")
    private String quienCrear;
    @Column(name = "QUIEN_ACTUALIZA")
    private String quienActualiza;
    @Column(name = "FECHA_CREA")
    private Date fechaCrea;
    @Column(name = "FECHA_ACTUALIZA")
    private Date fechaActualiza;
    @Column(name = "ESTADO")
    private boolean estado;

}
