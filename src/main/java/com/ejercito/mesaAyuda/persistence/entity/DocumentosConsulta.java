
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
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

/**
 *
 * @author nelson.rueda
 */
@Data
@Entity
@Table(name = "DOCUMENTOS_CONSULTA")

public class DocumentosConsulta implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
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

    @Transient
    public String getDescripcionEstado(){
    return (this.estado==true)?"PUBLICO":"EN REVISIÓN";
    }

}
