/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ejercito.mesaAyuda.persistence.entity;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Date;
import java.util.List;
import javax.persistence.Basic;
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
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author nelson.rueda
 */
@Entity
@Table(name = "USUARIO")
public class Usuario implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @GeneratedValue(generator = "SEC_USUARIO", strategy = GenerationType.SEQUENCE)
    @SequenceGenerator(name = "SEC_USUARIO", sequenceName = "SEC_USUARIO", allocationSize = 1)
    @Column(name = "ID")
    private Long id;
    @Column(name = "NOMBRE_USUARIO")
    private String nombreUsuario;
    @Column(name = "PASS")
    private String pass;
    @Column(name = "INTENTOS_ACTIVACION")
    private int intentosActivacion;
    @Column(name = "INTENTOS_LOGIN")
    private Short intentosLogin;
    @Column(name = "CODIGO_ACTIVACION")
    private String codigoActivacion;
    @Column(name = "ACTIVO")
    private BigInteger activo;
    @Column(name = "REGISTRADO_OPENLDAP")
    private int registradoOpenldap;
    @Column(name = "FECHA_REGISTRO_OPENLDAP")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistroOpenldap;
    @OneToMany(mappedBy = "usuarioFk")
    private List<UsuarioXRol> usuarioXRolList;
    
    @JoinColumn(name = "EMPLEADO_FK", referencedColumnName = "ID")
    @ManyToOne
    private Empleado empleadoFk;

    public Usuario() {
    }

    public Usuario(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public String getPass() {
        return pass;
    }

    public void setPass(String pass) {
        this.pass = pass;
    }

    public int getIntentosActivacion() {
        return intentosActivacion;
    }

    public void setIntentosActivacion(int intentosActivacion) {
        this.intentosActivacion = intentosActivacion;
    }

    public Short getIntentosLogin() {
        return intentosLogin;
    }

    public void setIntentosLogin(Short intentosLogin) {
        this.intentosLogin = intentosLogin;
    }

    public String getCodigoActivacion() {
        return codigoActivacion;
    }

    public void setCodigoActivacion(String codigoActivacion) {
        this.codigoActivacion = codigoActivacion;
    }

    public BigInteger getActivo() {
        return activo;
    }

    public void setActivo(BigInteger activo) {
        this.activo = activo;
    }

    public int getRegistradoOpenldap() {
        return registradoOpenldap;
    }

    public void setRegistradoOpenldap(int registradoOpenldap) {
        this.registradoOpenldap = registradoOpenldap;
    }

    public Date getFechaRegistroOpenldap() {
        return fechaRegistroOpenldap;
    }

    public void setFechaRegistroOpenldap(Date fechaRegistroOpenldap) {
        this.fechaRegistroOpenldap = fechaRegistroOpenldap;
    }

    @XmlTransient
    public List<UsuarioXRol> getUsuarioXRolList() {
        return usuarioXRolList;
    }

    public void setUsuarioXRolList(List<UsuarioXRol> usuarioXRolList) {
        this.usuarioXRolList = usuarioXRolList;
    }

    public Empleado getEmpleadoFk() {
        return empleadoFk;
    }

    public void setEmpleadoFk(Empleado empleadoFk) {
        this.empleadoFk = empleadoFk;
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
        if (!(object instanceof Usuario)) {
            return false;
        }
        Usuario other = (Usuario) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.mil.ejercito.getde.mesa.entidades.Usuario[ id=" + id + " ]";
    }

}
