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
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlTransient;

@Entity
@Table(name = "TEMA_SOPORTE")
public class TemaSoporte implements Serializable {

    private static final long serialVersionUID = 1L;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Id
    @Basic(optional = false)
    @GeneratedValue(generator = "SEC_TEMA_SOPORTE", strategy = GenerationType.SEQUENCE)
    @SequenceGenerator(name = "SEC_TEMA_SOPORTE", sequenceName = "SEC_TEMA_SOPORTE", allocationSize = 1)
    @Column(name = "ID")
    private BigDecimal id;
    @Column(name = "IP_CREA")
    private String ipCrea;
    @Column(name = "IP_ACTUALIZA")
    private String ipActualiza;
    @Column(name = "QUIEN_ACTUALIZA")
    private String quienActualiza;
    @Column(name = "QUIEN_CREA")
    private String quienCrea;
    @Column(name = "FECHA_CREA")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaCrea;
    @Column(name = "FECHA_ACTUALIZA")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaActualiza;
    @Column(name = "NOMBRE_DOC_OBLIG")
    private String nombreDocumentosObligatorios;
    @Column(name = "AJUNTO_OBLIGATORIO")
    private boolean ajuntoObligatorio;
    @Column(name = "ACTIVO")
    private boolean activo;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "temaSoporteFk")
    private List<Ticket> ticketList;
    @JoinColumn(name = "AREADEPEN_X_UNIDAD_FK", referencedColumnName = "ID")
    @ManyToOne(optional = false)
    private AreaDepenXUnidad areadepenXUnidadFk;
    @JoinColumn(name = "EMP_TEC_ASIGNADO_FK", referencedColumnName = "ID")
    @ManyToOne
    private Empleado empTecAsignadoFk;
    @JoinColumn(name = "EQUIPO_SOP_FK", referencedColumnName = "ID")
    @ManyToOne
    private EquipoSop equipoSopFk;
    @JoinColumn(name = "ANS_FK", referencedColumnName = "ID")
    @ManyToOne
    private AcuerdoNivelServicio ansFk;
    @JoinColumn(name = "TEMA_FK", referencedColumnName = "ID")
    @ManyToOne
    private Tema temaFk;

    @Column(name = "NACIONAL")
    private boolean nacional;

    public TemaSoporte() {
    }

    public TemaSoporte(BigDecimal id) {
        this.id = id;
    }

    public BigDecimal getId() {
        return id;
    }

    public void setId(BigDecimal id) {
        this.id = id;
    }

    public String getIpCrea() {
        return ipCrea;
    }

    public void setIpCrea(String ipCrea) {
        this.ipCrea = ipCrea;
    }

    public String getIpActualiza() {
        return ipActualiza;
    }

    public void setIpActualiza(String ipActualiza) {
        this.ipActualiza = ipActualiza;
    }

    public String getQuienActualiza() {
        return quienActualiza;
    }

    public void setQuienActualiza(String quienActualiza) {
        this.quienActualiza = quienActualiza;
    }

    public String getQuienCrea() {
        return quienCrea;
    }

    public void setQuienCrea(String quienCrea) {
        this.quienCrea = quienCrea;
    }

    public Date getFechaCrea() {
        return fechaCrea;
    }

    public void setFechaCrea(Date fechaCrea) {
        this.fechaCrea = fechaCrea;
    }

    public Date getFechaActualiza() {
        return fechaActualiza;
    }

    public void setFechaActualiza(Date fechaActualiza) {
        this.fechaActualiza = fechaActualiza;
    }

    public Boolean getAjuntoObligatorio() {
        return ajuntoObligatorio;
    }

    public void setAjuntoObligatorio(Boolean ajuntoObligatorio) {
        this.ajuntoObligatorio = ajuntoObligatorio;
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
        if (!(object instanceof TemaSoporte)) {
            return false;
        }
        TemaSoporte other = (TemaSoporte) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.mil.ejercito.getde.mesa.entidades.TemaSoporte[ id=" + id + " ]";
    }

    public AreaDepenXUnidad getAreadepenXUnidadFk() {
        return areadepenXUnidadFk;
    }

    public void setAreadepenXUnidadFk(AreaDepenXUnidad areadepenXUnidadFk) {
        this.areadepenXUnidadFk = areadepenXUnidadFk;
    }

    public Empleado getEmpTecAsignadoFk() {
        return empTecAsignadoFk;
    }

    public void setEmpTecAsignadoFk(Empleado empTecAsignadoFk) {
        this.empTecAsignadoFk = empTecAsignadoFk;
    }

    public EquipoSop getEquipoSopFk() {
        return equipoSopFk;
    }

    public void setEquipoSopFk(EquipoSop equipoSopFk) {
        this.equipoSopFk = equipoSopFk;
    }

    public AcuerdoNivelServicio getAnsFk() {
        return ansFk;
    }

    public void setAnsFk(AcuerdoNivelServicio ansFk) {
        this.ansFk = ansFk;
    }

    @Transient
    public String getEstado() {
        return (this.activo) ? "Si" : "No";
    }

    @Transient
    public String getDescripcionAsignacion() {
        return (this.empTecAsignadoFk != null) ? this.empTecAsignadoFk.getPostFirma() : "Equipo ".concat(this.equipoSopFk.getNombreEquipo());
    }

    @Transient
    public String getAdjunto() {
        return (this.ajuntoObligatorio == true) ? "Si" : "No";
    }

    @Transient
    public String getDescripcionEsNacional() {
        return (this.nacional) ? "Si" : "No";
    }

    public Tema getTemaFk() {
        return temaFk;
    }

    public void setTemaFk(Tema temaFk) {
        this.temaFk = temaFk;
    }

    public String getNombreDocumentosObligatorios() {
        return nombreDocumentosObligatorios;
    }

    public void setNombreDocumentosObligatorios(String nombreDocumentosObligatorios) {
        this.nombreDocumentosObligatorios = nombreDocumentosObligatorios;
    }

    @XmlTransient
    public List<Ticket> getTicketList() {
        return ticketList;
    }

    public void setTicketList(List<Ticket> ticketList) {
        this.ticketList = ticketList;
    }

    public boolean isAjuntoObligatorio() {
        return ajuntoObligatorio;
    }

    public void setAjuntoObligatorio(boolean ajuntoObligatorio) {
        this.ajuntoObligatorio = ajuntoObligatorio;
    }

    

    public boolean isNacional() {
        return nacional;
    }

    public void setNacional(boolean nacional) {
        this.nacional = nacional;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

}
