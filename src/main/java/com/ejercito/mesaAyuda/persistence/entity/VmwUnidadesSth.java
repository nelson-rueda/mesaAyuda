/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ejercito.mesaAyuda.persistence.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.List;
import javax.persistence.*;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author nelson.rueda
 */
@Data
@Entity
@Table(name = "VMW_UNIDADES_STH")
public class VmwUnidadesSth implements Serializable {

    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected VmwUnidadesSthPK vmwUnidadesSthPK;
    @Basic(optional = false)
    @Column(name = "DESCRIPCION_DEPENDENCIA")
    private String descripcionDependencia;
    @Basic(optional = false)
    @Column(name = "VIGENTE")
    private String vigente;
    @Basic(optional = false)
    @Column(name = "NIVEL_JERARQUICO")
    private String nivelJerarquico;
    @Basic(optional = false)
    @Column(name = "NIVEL_ORGANIZACIONAL")
    private BigInteger nivelOrganizacional;
    @Basic(optional = false)
    @Column(name = "NIVEL_FUNCIONAL")
    private String nivelFuncional;
    @Column(name = "LUGE_CODIGO")
    private Integer lugeCodigo;
    @Column(name = "UNDE_CONSECUTIVO")
    private BigDecimal undeConsecutivo;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "unidadLaborando")
    private List<Empleado> empleadoList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "vmwUnidadesSth")
    private List<AreaDepenXUnidad> areaDepenXUnidadList;
    @JoinColumn(name = "ID_SIGLA", referencedColumnName = "ID_SIGLA")
    @ManyToOne
    private VmwSiglasSth idSigla;

}
