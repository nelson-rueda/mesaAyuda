/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ejercito.mesaAyuda.persistence.entity;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
/**
 *
 * @author nelson.rueda
 */
@Entity
@Table(name = "FUNCIONALIDAD_X_ROL")

public class FuncionalidadXRol implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @GeneratedValue(generator = "SEC_FUNCIONALIDADXROL", strategy = GenerationType.SEQUENCE)
    @SequenceGenerator(name="SEC_FUNCIONALIDADXROL",sequenceName = "SEC_FUNCIONALIDADXROL",allocationSize = 1)
    @Column(name = "ID")
    private Integer id;
    @Column(name = "CONSULTAR")
    private BigInteger consultar;
    @Column(name = "EDITAR")
    private BigInteger editar;
    @Column(name = "CREAR")
    private BigInteger crear;
    @Column(name = "ELIMINAR")
    private BigInteger eliminar;
    @Column(name = "EDITAR2")
    private BigInteger editar2;
    @Column(name = "EDITAR3")
    private BigInteger editar3;
    @Column(name = "USUARIO_CREA")
    private String usuarioCrea;
    @Column(name = "USUARIO_MODIFICA")
    private String usuarioModifica;
    @Column(name = "FECHA_CREA")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaCrea;
    @Column(name = "FECHA_MODIFICA")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaModifica;
    @Column(name = "IP")
    private String ip;
    @JoinColumn(name = "FUNCIONALIDAD_FK", referencedColumnName = "ID")
    @ManyToOne(optional = false)
    private Funcionalidad funcionalidadFk;
    @JoinColumn(name = "ROL_FK", referencedColumnName = "CODIGO")
    @ManyToOne(optional = false)
    private Rol rolFk;

    public FuncionalidadXRol() {
    }

    public FuncionalidadXRol(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public BigInteger getConsultar() {
        return consultar;
    }

    public void setConsultar(BigInteger consultar) {
        this.consultar = consultar;
    }

    public BigInteger getEditar() {
        return editar;
    }

    public void setEditar(BigInteger editar) {
        this.editar = editar;
    }

    public BigInteger getCrear() {
        return crear;
    }

    public void setCrear(BigInteger crear) {
        this.crear = crear;
    }

    public BigInteger getEliminar() {
        return eliminar;
    }

    public void setEliminar(BigInteger eliminar) {
        this.eliminar = eliminar;
    }

    public BigInteger getEditar2() {
        return editar2;
    }

    public void setEditar2(BigInteger editar2) {
        this.editar2 = editar2;
    }

    public BigInteger getEditar3() {
        return editar3;
    }

    public void setEditar3(BigInteger editar3) {
        this.editar3 = editar3;
    }

    public String getUsuarioCrea() {
        return usuarioCrea;
    }

    public void setUsuarioCrea(String usuarioCrea) {
        this.usuarioCrea = usuarioCrea;
    }

    public String getUsuarioModifica() {
        return usuarioModifica;
    }

    public void setUsuarioModifica(String usuarioModifica) {
        this.usuarioModifica = usuarioModifica;
    }

    public Date getFechaCrea() {
        return fechaCrea;
    }

    public void setFechaCrea(Date fechaCrea) {
        this.fechaCrea = fechaCrea;
    }

    public Date getFechaModifica() {
        return fechaModifica;
    }

    public void setFechaModifica(Date fechaModifica) {
        this.fechaModifica = fechaModifica;
    }

    public String getIp() {
        return ip;
    }

    public void setIp(String ip) {
        this.ip = ip;
    }

    public Funcionalidad getFuncionalidadFk() {
        return funcionalidadFk;
    }

    public void setFuncionalidadFk(Funcionalidad funcionalidadFk) {
        this.funcionalidadFk = funcionalidadFk;
    }

    public Rol getRolFk() {
        return rolFk;
    }

    public void setRolFk(Rol rolFk) {
        this.rolFk = rolFk;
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
        if (!(object instanceof FuncionalidadXRol)) {
            return false;
        }
        FuncionalidadXRol other = (FuncionalidadXRol) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.mil.ejercito.getde.mesa.entidades.FuncionalidadXRol[ id=" + id + " ]";
    }
    
}
