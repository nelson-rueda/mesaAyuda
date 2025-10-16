
package com.ejercito.mesaAyuda.persistence.entity;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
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
import javax.persistence.Transient;

@Data
@Entity
@Table(name = "TEMA_SOPORTE")
public class TemaSoporte implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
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
    private Date fechaCrea;
    @Column(name = "FECHA_ACTUALIZA")
    private Date fechaActualiza;
    @Column(name = "NOMBRE_DOC_OBLIG")
    private String nombreDocumentosObligatorios;
    @Column(name = "AJUNTO_OBLIGATORIO")
    private boolean ajuntoObligatorio;
    @Column(name = "ACTIVO")
    private boolean activo;
    @Column(name = "NACIONAL")
    private boolean nacional;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "temaSoporteFk")
    private List<Ticket> ticketList;
    @JoinColumn(name = "AREADEPEN_X_UNIDAD_FK", referencedColumnName = "ID")
    @ManyToOne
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

//    @Transient
//    public String getEstado() {
//        return (this.activo) ? "Si" : "No";
//    }
//
//    @Transient
//    public String getDescripcionAsignacion() {
//        return (this.empTecAsignadoFk != null) ? this.empTecAsignadoFk.getPostFirma() : "Equipo ".concat(this.equipoSopFk.getNombreEquipo());
//    }
//
//    @Transient
//    public String getAdjunto() {
//        return (this.ajuntoObligatorio == true) ? "Si" : "No";
//    }
//
//    @Transient
//    public String getDescripcionEsNacional() {
//        return (this.nacional) ? "Si" : "No";
//    }

}
