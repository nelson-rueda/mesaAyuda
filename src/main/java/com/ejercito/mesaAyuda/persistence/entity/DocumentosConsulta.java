/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ejercito.mesaAyuda.persistence.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author nelson.rueda
 */
@Entity
@Table(name = "DOCUMENTOS_CONSULTA")

public class DocumentosConsulta implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @GeneratedValue(generator = "SEC_DOCUMENTOS_CONSULTA", strategy = GenerationType.SEQUENCE)
    @SequenceGenerator(name="SEC_DOCUMENTOS_CONSULTA",sequenceName = "SEC_DOCUMENTOS_CONSULTA",allocationSize = 1)
    @Column(name = "FECHA_CREACION")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaCreacion;
    @Column(name = "NOM_ARCHIVO")
    private String nomArchivo;
    @Column(name = "DESCRIPCION")
    private String descripcion;
    @Column(name = "USUARIO_CARGA")
    private String usuarioCarga;
    @Column(name = "DOCUMENTO_URL")
    private String documentoUrl;
    @Column(name = "ID_DOCUMENTO")
    private BigDecimal idDocumento;
    @Column(name = "ARCHIVO_BUSQUEDA")
    private String archivoBusqueda;
    @Column(name = "USUARIO_MODIFICO")
    private String usuarioModifico;
    @Column(name = "FECHA_MODIFICO")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaModifico;

    @Column(name = "OBSERVACION")
    private String observacion;
    
    @JoinColumns({
        @JoinColumn(name = "FUERZA_FK", referencedColumnName = "FUERZA")
        , @JoinColumn(name = "UNIDAD_FK", referencedColumnName = "CONSECUTIVO")})
    @ManyToOne
    private VmwUnidadesSth unidadCrea;
    
    @Column(name = "ESTADO")
    private boolean estado;

    public DocumentosConsulta() {
    }

    public DocumentosConsulta(BigDecimal idDocumento) {
        this.idDocumento = idDocumento;
    }

    public Date getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(Date fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public String getNomArchivo() {
        return nomArchivo;
    }

    public void setNomArchivo(String nomArchivo) {
        this.nomArchivo = nomArchivo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getUsuarioCarga() {
        return usuarioCarga;
    }

    public void setUsuarioCarga(String usuarioCarga) {
        this.usuarioCarga = usuarioCarga;
    }

    public String getDocumentoUrl() {
        return documentoUrl;
    }

    public void setDocumentoUrl(String documentoUrl) {
        this.documentoUrl = documentoUrl;
    }

    public BigDecimal getIdDocumento() {
        return idDocumento;
    }

    public void setIdDocumento(BigDecimal idDocumento) {
        this.idDocumento = idDocumento;
    }

    public String getArchivoBusqueda() {
        return archivoBusqueda;
    }

    public void setArchivoBusqueda(String archivoBusqueda) {
        this.archivoBusqueda = archivoBusqueda;
    }

    public String getUsuarioModifico() {
        return usuarioModifico;
    }

    public void setUsuarioModifico(String usuarioModifico) {
        this.usuarioModifico = usuarioModifico;
    }

    public Date getFechaModifico() {
        return fechaModifico;
    }

    public void setFechaModifico(Date fechaModifico) {
        this.fechaModifico = fechaModifico;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idDocumento != null ? idDocumento.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof DocumentosConsulta)) {
            return false;
        }
        DocumentosConsulta other = (DocumentosConsulta) object;
        if ((this.idDocumento == null && other.idDocumento != null) || (this.idDocumento != null && !this.idDocumento.equals(other.idDocumento))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.mil.ejercito.getde.mesa.entidades.DocumentosConsulta[ idDocumento=" + idDocumento + " ]";
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }
    
    @Transient
    public String getDescripcionEstado(){
    return (this.estado==true)?"PUBLICO":"EN REVISIÓN";
    }

    public VmwUnidadesSth getUnidadCrea() {
        return unidadCrea;
    }

    public void setUnidadCrea(VmwUnidadesSth unidadCrea) {
        this.unidadCrea = unidadCrea;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }
    
}
