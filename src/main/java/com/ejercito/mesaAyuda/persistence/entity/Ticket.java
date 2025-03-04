/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ejercito.mesaAyuda.persistence.entity;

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
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author nelson.rueda
 */
@Entity
@Table(name = "TICKET")
public class Ticket implements Serializable {

    private static final long serialVersionUID = 1L;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation

    @Id
    @Basic(optional = false)
    @GeneratedValue(generator = "SEC_TICKETS", strategy = GenerationType.SEQUENCE)
    @SequenceGenerator(name = "SEC_TICKETS", sequenceName = "SEC_TICKETS", allocationSize = 1)
    @Column(name = "ID")
    private BigDecimal id;

    @Column(name = "CODIGO_TICKET")
    private String codigoTicket;
    
    @Column(name = "FECHA_CREA_TICK")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaCreaTick;
    
    @Column(name = "FECHA_VENCE_TICK")
    @Temporal(TemporalType.TIMESTAMP)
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
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaCierre;
    
    @Column(name = "FECHA_EVALUACION")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaEvaluacion;
    
    @Basic(optional = false)
    @Column(name = "ASUNTO")
    private String asunto;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "ticketFk")
    private List<MsjTicket> msjTicketList;
    @JoinColumn(name = "ACUERDO_N_S_FK", referencedColumnName = "ID")
    @ManyToOne(optional = false)
    private AcuerdoNivelServicio acuerdoNSFk;
    @JoinColumn(name = "EMP_CREA_FK", referencedColumnName = "ID")
    @ManyToOne(optional = false)
    private Empleado empCreaFk;

    @JoinColumn(name = "EMP_TEC_ASIGNADO_FK", referencedColumnName = "ID")
    @ManyToOne(optional = false)
    private Empleado empTecnicoAsignadoFk;

    @JoinColumn(name = "EQUIPO_SOP_FK", referencedColumnName = "ID")
    @ManyToOne
    private EquipoSop equipoSopFk;

    @JoinColumn(name = "TEMA_SOPORTE_FK", referencedColumnName = "ID")
    @ManyToOne(optional = false)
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

    public Ticket() {
    }

    public Ticket(BigDecimal id) {
        this.id = id;
    }

    public Ticket(BigDecimal id, String asunto) {
        this.id = id;
        this.asunto = asunto;
    }

    public BigDecimal getId() {
        return id;
    }

    public void setId(BigDecimal id) {
        this.id = id;
    }

    public String getCodigoTicket() {
        return codigoTicket;
    }

    public void setCodigoTicket(String codigoTicket) {
        this.codigoTicket = codigoTicket;
    }

    public Date getFechaCreaTick() {
        return fechaCreaTick;
    }

    public void setFechaCreaTick(Date fechaCreaTick) {
        this.fechaCreaTick = fechaCreaTick;
    }

    public Date getFechaVenceTick() {
        return fechaVenceTick;
    }

    public void setFechaVenceTick(Date fechaVenceTick) {
        this.fechaVenceTick = fechaVenceTick;
    }

    public String getEstadoTicket() {
        return estadoTicket;
    }

    public void setEstadoTicket(String estadoTicket) {
        this.estadoTicket = estadoTicket;
    }

    public String getSitioTrabajo() {
        return sitioTrabajo;
    }

    public void setSitioTrabajo(String sitioTrabajo) {
        this.sitioTrabajo = sitioTrabajo;
    }

    public Date getFechaCierre() {
        return fechaCierre;
    }

    public void setFechaCierre(Date fechaCierre) {
        this.fechaCierre = fechaCierre;
    }

    public Date getFechaEvaluacion() {
        return fechaEvaluacion;
    }

    public void setFechaEvaluacion(Date fechaEvaluacion) {
        this.fechaEvaluacion = fechaEvaluacion;
    }

    public String getAsunto() {
        return asunto;
    }

    public void setAsunto(String asunto) {
        this.asunto = asunto;
    }

    @XmlTransient
    public List<MsjTicket> getMsjTicketList() {
        return msjTicketList;
    }

    public void setMsjTicketList(List<MsjTicket> msjTicketList) {
        this.msjTicketList = msjTicketList;
    }

    public AcuerdoNivelServicio getAcuerdoNSFk() {
        return acuerdoNSFk;
    }

    public void setAcuerdoNSFk(AcuerdoNivelServicio acuerdoNSFk) {
        this.acuerdoNSFk = acuerdoNSFk;
    }

    public Empleado getEmpCreaFk() {
        return empCreaFk;
    }

    public void setEmpCreaFk(Empleado empCreaFk) {
        this.empCreaFk = empCreaFk;
    }

    public TemaSoporte getTemaSoporteFk() {
        return temaSoporteFk;
    }

    public void setTemaSoporteFk(TemaSoporte temaSoporteFk) {
        this.temaSoporteFk = temaSoporteFk;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public String getDireccionDependencia() {
        return direccionDependencia;
    }

    public void setDireccionDependencia(String direccionDependencia) {
        this.direccionDependencia = direccionDependencia;
    }

    public String getOficina() {
        return oficina;
    }

    public void setOficina(String oficina) {
        this.oficina = oficina;
    }

    public String getTelefonoAdicional() {
        return telefonoAdicional;
    }

    public void setTelefonoAdicional(String telefonoAdicional) {
        this.telefonoAdicional = telefonoAdicional;
    }
    

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Ticket)) {
            return false;
        }
        Ticket other = (Ticket) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.mil.ejercito.getde.mesa.entidades.Ticket[ idTicket=" + id + " ]";
    }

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

    public Empleado getEmpTecnicoAsignadoFk() {
        return empTecnicoAsignadoFk;
    }

    public void setEmpTecnicoAsignadoFk(Empleado empTecnicoAsignadoFk) {
        this.empTecnicoAsignadoFk = empTecnicoAsignadoFk;
    }

    public EquipoSop getEquipoSopFk() {
        return equipoSopFk;
    }

    public void setEquipoSopFk(EquipoSop equipoSopFk) {
        this.equipoSopFk = equipoSopFk;
    }

    public EvalServicio getEvalServicoFk() {
        return evalServicoFk;
    }

    public void setEvalServicoFk(EvalServicio evalServicoFk) {
        this.evalServicoFk = evalServicoFk;
    }

    public VmwUnidadesSth getUnidadOrigen() {
        return unidadOrigen;
    }

    public void setUnidadOrigen(VmwUnidadesSth unidadOrigen) {
        this.unidadOrigen = unidadOrigen;
    }

    public String getAcciones() {
        return acciones;
    }

    public void setAcciones(String acciones) {
        this.acciones = acciones;
    }

    public SubTema getSubTemaFk() {
        return subTemaFk;
    }

    public void setSubTemaFk(SubTema subTemaFk) {
        this.subTemaFk = subTemaFk;
    }

}
