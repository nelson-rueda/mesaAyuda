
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
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
/**
 *
 * @author nelson.rueda
 */
@Data
@Entity
@Table(name = "EVAL_SERVICIO")

public class EvalServicio implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(generator = "SEC_EVAL_SERVICIO", strategy = GenerationType.SEQUENCE)
    @SequenceGenerator(name = "SEC_EVAL_SERVICIO", sequenceName = "SEC_EVAL_SERVICIO", allocationSize = 1)
    @Column(name = "ID")
    private BigDecimal id;
    @Column(name = "ACEPTA_ACTIVIDADES")
    private String aceptaActividades;
    @Column(name = "OBSERVACIONES")
    private String observaciones;
    @Column(name = "FECHA_EVALUACION")
    private Date fechaEvaluacion;
    @Column(name = "ACTITUD_TECNICO")
    private Short actitudTecnico;
    @Column(name = "TIEMPO_ATEN_SOLU")
    private Short tiempoAtenSolu;
    @Column(name = "INFORMACION_AVANCE")
    private Short informacionAvance;
    @Column(name = "EVALUACION_TOTAL")
    private Short evaluacionTotal;
    @Column(name = "EVALUACION_APP")
    private Short evaluacionApp;
    @Column(name = "OBSERVACION_APP")
    private String observacionApp;

}
