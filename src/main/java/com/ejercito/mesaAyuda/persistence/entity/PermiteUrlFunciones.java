
package com.ejercito.mesaAyuda.persistence.entity;
import java.io.Serializable;
import java.math.BigDecimal;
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
import javax.persistence.Transient;

/**
 *
 * @author nelson.rueda
 */
@Entity
@Table(name = "PERMITE_URL_FUNCIONES")

public class PermiteUrlFunciones implements Serializable {

    private static final long serialVersionUID = 1L;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Id
    @Basic(optional = false)
    @GeneratedValue(generator = "SEC_PERMITE_URL_FUNCION", strategy = GenerationType.SEQUENCE)
    @SequenceGenerator(name = "SEC_PERMITE_URL_FUNCION", sequenceName = "SEC_PERMITE_URL_FUNCION", allocationSize = 1)
    @Column(name = "ID")
    private BigDecimal id;
    @Column(name = "URL")
    private String url;
    @Column(name = "ESTADO")
    private boolean estado;
    @JoinColumn(name = "FUNCIONALIDAD_FK", referencedColumnName = "ID")
    @ManyToOne
    private Funcionalidad funcionalidadFk;

    public PermiteUrlFunciones() {
    }

    public PermiteUrlFunciones(BigDecimal id) {
        this.id = id;
    }

    public BigDecimal getId() {
        return id;
    }

    public void setId(BigDecimal id) {
        this.id = id;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public boolean getEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

    public Funcionalidad getFuncionalidadFk() {
        return funcionalidadFk;
    }

    public void setFuncionalidadFk(Funcionalidad funcionalidadFk) {
        this.funcionalidadFk = funcionalidadFk;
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
        if (!(object instanceof PermiteUrlFunciones)) {
            return false;
        }
        PermiteUrlFunciones other = (PermiteUrlFunciones) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.mil.ejercito.getde.esp.logica.analista.PermiteUrlFunciones[ id=" + id + " ]";
    }

    @Transient
    public String getDescripcionEstado() {
        return (this.estado) ? "ACTIVO" : "INACTIVO";

    }

}
