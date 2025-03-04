package com.ejercito.mesaAyuda.persistence.entity;

import java.io.Serializable;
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
@Table(name = "MENSAJE_PREDETERMINADO")

public class MsjPredeterminado implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @GeneratedValue(generator = "SEC_MENSAJE_PREDETERMINADO", strategy = GenerationType.SEQUENCE)
    @SequenceGenerator(name = "SEC_MENSAJE_PREDETERMINADO", sequenceName = "SEC_MENSAJE_PREDETERMINADO", allocationSize = 1)
    @Column(name = "ID")
    private Long id;

    @Column(name = "CATEGORIA")
    private String categoria;

    @Column(name = "TIPO")
    private boolean tipo;

    @Column(name = "NOMBRE")
    private String nombre;

    @Column(name = "DESCRIPCION")
    private String descripcion;

    @JoinColumn(name = "EMPLEADO_FK", referencedColumnName = "ID")
    @ManyToOne
    private Empleado empleadoFk;

    @Column(name = "QUIEN_CREA")
    private String quienCrear;

    @Column(name = "QUIEN_ACTUALIZA")
    private String quienActualiza;

    @Column(name = "FECHA_CREA")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaCrea;

    @Column(name = "FECHA_ACTUALIZA")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaActualiza;

    @Column(name = "ESTADO")
    private boolean estado;

    public MsjPredeterminado() {
    }

    public MsjPredeterminado(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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
        if (!(object instanceof MsjPredeterminado)) {
            return false;
        }
        MsjPredeterminado other = (MsjPredeterminado) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.mil.ejercito.getde.mesa.entidades.MsjPredeterminado[ id=" + id + " ]";
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public boolean isTipo() {
        return tipo;
    }

    public void setTipo(boolean tipo) {
        this.tipo = tipo;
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

    public Empleado getEmpleadoFk() {
        return empleadoFk;
    }

    public void setEmpleadoFk(Empleado empleadoFk) {
        this.empleadoFk = empleadoFk;
    }

    public String getQuienCrear() {
        return quienCrear;
    }

    public void setQuienCrear(String quienCrear) {
        this.quienCrear = quienCrear;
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

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

}
