/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ejercito.mesaAyuda.persistence.entity;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;;
import javax.persistence.OneToMany;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Transient;

/**
 *
 * @author nelson.rueda
 */
@Data
@Entity
@Table(name = "TICKET")
public class Ticket implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @Basic(optional = false)
    @GeneratedValue(generator = "SEC_TICKETS", strategy = GenerationType.SEQUENCE)
    @SequenceGenerator(name = "SEC_TICKETS", sequenceName = "SEC_TICKETS", allocationSize = 1)
    @Column(name = "ID")
    private BigDecimal id;
    @Column(name = "CODIGO_TICKET")
    private String codigoTicket;
    @Column(name = "FECHA_CREA_TICK")
    private Date fechaCreaTick;
    @Column(name = "FECHA_VENCE_TICK")
    private Date fechaVenceTick;
    @Column(name = "ACCIONES")
    private String acciones;
    @Column(name = "ESTADO_TICKET")
    private String estadoTicket;
    @Column(name = "SITIO_TRABAJO")
    private String sitioTrabajo;
    @Column(name = "DEPARTAMENTO")
    private String departamento;
    @Column(name = "DIRECCION_DEPENDENCIA")
    private String direccionDependencia;
    @Column(name = "OFICINA")
    private String oficina;
    @Column(name = "TELEFONO_ADICIONAL")
    private String telefonoAdicional;
    @Column(name = "FECHA_CIERRE")
    private Date fechaCierre;
    @Column(name = "FECHA_EVALUACION")
    private Date fechaEvaluacion;
    @Column(name = "ASUNTO")
    private String asunto;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "ticketFk")
    private List<MsjTicket> msjTicketList;
    @JoinColumn(name = "ACUERDO_N_S_FK", referencedColumnName = "ID")
    @ManyToOne
    private AcuerdoNivelServicio acuerdoNSFk;
    @JoinColumn(name = "EMP_CREA_FK", referencedColumnName = "ID")
    @ManyToOne
    private Empleado empCreaFk;
    @JoinColumn(name = "EMP_TEC_ASIGNADO_FK", referencedColumnName = "ID")
    @ManyToOne
    private Empleado empTecnicoAsignadoFk;
    @JoinColumn(name = "EQUIPO_SOP_FK", referencedColumnName = "ID")
    @ManyToOne
    private EquipoSop equipoSopFk;
    @JoinColumn(name = "TEMA_SOPORTE_FK", referencedColumnName = "ID")
    @ManyToOne
    private TemaSoporte temaSoporteFk;
    @JoinColumn(name = "EVAL_SERVICIO_FK", referencedColumnName = "ID")
    @ManyToOne
    private EvalServicio evalServicoFk;
    @JoinColumns({
        @JoinColumn(name = "FUERZA_ORIGE", referencedColumnName = "FUERZA")
        , @JoinColumn(name = "UNIDAD_ORIGEN", referencedColumnName = "CONSECUTIVO")})
    @ManyToOne
    private VmwUnidadesSth unidadOrigen;
    @JoinColumn(name = "SUBTEMA_FK", referencedColumnName = "ID")
    @ManyToOne
    private SubTema subTemaFk;


    @Transient
    public String getDescripcionAsignado() {
        if (this.equipoSopFk != null && this.empTecnicoAsignadoFk == null) {
            return "Equipo ".concat(this.equipoSopFk.getNombreEquipo());
        } else if (this.equipoSopFk == null && this.empTecnicoAsignadoFk != null) {
            return this.empTecnicoAsignadoFk.getPostFirma();
        } else if (this.equipoSopFk == null && this.empTecnicoAsignadoFk == null) {
            return "Error no esta asignado";

        } else {
            return this.empTecnicoAsignadoFk.getPostFirma();
        }

    }

//    @Transient
//    public String getDescripcionEstado() {
//        if (this.estadoTicket != null) {
//            if (this.estadoTicket.equals(EstadosTicketsEnum.TICK_ABIERTO.getEstado())) {
//                return EstadosTicketsEnum.TICK_ABIERTO.getDescripcion();
//            } else if (this.estadoTicket.equals(EstadosTicketsEnum.TICK_PROCESO.getEstado())) {
//                return EstadosTicketsEnum.TICK_PROCESO.getDescripcion();
//            } else if (this.estadoTicket.equals(EstadosTicketsEnum.TICK_PEN_CALIFICAR.getEstado())) {
//                return EstadosTicketsEnum.TICK_PEN_CALIFICAR.getDescripcion();
//            } else if (this.estadoTicket.equals(EstadosTicketsEnum.TICK_VENCIDO.getEstado())) {
//                return EstadosTicketsEnum.TICK_VENCIDO.getDescripcion();
//            } else if (this.estadoTicket.equals(EstadosTicketsEnum.TICK_RECHAZADO.getEstado())) {
//                return EstadosTicketsEnum.TICK_RECHAZADO.getDescripcion();
//            } else {
//                return EstadosTicketsEnum.TICK_CERRADO.getDescripcion();
//            }
//        } else {
//            return "Error";
//        }
//
//    }

}
