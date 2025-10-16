/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ejercito.mesaAyuda.persistence.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;

import java.io.Serializable;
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
import javax.persistence.ManyToOne;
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
@Data
@Entity
@Table(name = "AREA_DEPEN_X_UNIDAD")

public class AreaDepenXUnidad implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(generator = "SEC_AREA_DEPEN_X_UNIDAD", strategy = GenerationType.SEQUENCE)
    @SequenceGenerator(name = "SEC_AREA_DEPEN_X_UNIDAD", sequenceName = "SEC_AREA_DEPEN_X_UNIDAD", allocationSize = 1)   
    @Column(name = "ID")
    private Integer id;
    @Column(name = "FECHA_CREA")
    private Date fechaCrea;
    @Column(name = "FECHA_EDITA")
    private Date fechaEdita;
    @Column(name = "ACTIVO")
    private Integer activo;
    @Column(name = "USUARIO_CREA")
    private String usuarioCrea;
    @Column(name = "USUARIO_MODIFICA")
    private String usuarioModifica;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "areaDepenXunidadFk")
    private List<EquipoSop> equipoSopList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "areadepenXUnidadFk")
    private List<TemaSoporte> temaSoporteList;
    @JoinColumn(name = "AREA_DEPEN_FK", referencedColumnName = "ID")
    @ManyToOne
    private AreaDepen areaDepenFk;
    @JoinColumn(name = "EMPLEADO_JEFE_FK", referencedColumnName = "ID")
    @ManyToOne
    private Empleado empleadoJefeFk;
    @JoinColumns({
        @JoinColumn(name = "UNDE_FUERZA_FK", referencedColumnName = "FUERZA")
        , @JoinColumn(name = "UNDE_CONSECUTIVO_FK", referencedColumnName = "CONSECUTIVO")})
    @ManyToOne
    private VmwUnidadesSth vmwUnidadesSth;

    @Transient
    public String getDescripcionEstado(){
    return (this.activo == 1)?"Si":"No";
    }


}
