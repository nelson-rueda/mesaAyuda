package com.ejercito.mesaAyuda.persistence.entity;

import java.io.Serializable;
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
import javax.persistence.Transient;

/**
 *
 * @author nelson.rueda
 */
@Entity
@Table(name = "SUBTEMAS")

public class SubTema implements Serializable {

    private static final long serialVersionUID = 1L;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation

    @Id
    @Basic(optional = false)
    @GeneratedValue(generator = "SEC_SUBTEMAS", strategy = GenerationType.SEQUENCE)
    @SequenceGenerator(name = "SEC_SUBTEMAS", sequenceName = "SEC_SUBTEMAS", allocationSize = 1)
    @Column(name = "ID")
    private Long id;

    @Column(name = "NOMBRE")
    private String nombre;

    @Column(name = "DESCRIPCION")
    private String descripcion;

    @Column(name = "DOCUMENTO_OBLIGAOTRIO")
    private boolean documentoObligatorio;

    @Column(name = "DESCRIPCION_DOCUMENTO")
    private String descripcionDocumento;

    @Column(name = "ESTADO")
    private boolean estado;
    
    @Column(name = "ES_OTRO")
    private boolean esOtro;

    @Column(name = "QUIEN_CREA")
    private String quienCrea;

    @Column(name = "QUIEN_ACTUALIZA")
    private String quienActualiza;

    @Column(name = "FECHA_CREA")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaCrea;

    @Column(name = "FECHA_ACTUALIZA")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaActualiza;

    @JoinColumn(name = "TEMA_FK", referencedColumnName = "ID")
    @ManyToOne(optional = false)
    private Tema temaFk;
    
   @OneToMany(mappedBy = "subTemaFk")
    private List<Ticket> listaTickets;

    public SubTema() {
    }

    public SubTema(Long id) {
        this.id = id;
    }

    @Transient
    public String getDescripcionEstadoActivo() {
        return (this.estado) ? "SI" : "NO";
    }
    
    @Transient
    public String getDescripcionDocumObligatorio() {
        return (this.documentoObligatorio) ? "SI" : "NO";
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
        if (!(object instanceof SubTema)) {
            return false;
        }
        SubTema other = (SubTema) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.mil.ejercito.getde.mesa.entidades.SubTema[ idSubTema=" + id + " ]";
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public boolean isDocumentoObligatorio() {
        return documentoObligatorio;
    }

    public void setDocumentoObligatorio(boolean documentoObligatorio) {
        this.documentoObligatorio = documentoObligatorio;
    }

    public String getDescripcionDocumento() {
        return descripcionDocumento;
    }

    public void setDescripcionDocumento(String descripcionDocumento) {
        this.descripcionDocumento = descripcionDocumento;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

    public String getQuienCrea() {
        return quienCrea;
    }

    public void setQuienCrea(String quienCrea) {
        this.quienCrea = quienCrea;
    }

    public String getQuienActualiza() {
        return quienActualiza;
    }

    public void setQuienActualiza(String quienActualiza) {
        this.quienActualiza = quienActualiza;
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

    public Tema getTemaFk() {
        return temaFk;
    }

    public void setTemaFk(Tema temaFk) {
        this.temaFk = temaFk;
    }

    public List<Ticket> getListaTickets() {
        return listaTickets;
    }

    public void setListaTickets(List<Ticket> listaTickets) {
        this.listaTickets = listaTickets;
    }

    public boolean isEsOtro() {
        return esOtro;
    }

    public void setEsOtro(boolean esOtro) {
        this.esOtro = esOtro;
    }

}
