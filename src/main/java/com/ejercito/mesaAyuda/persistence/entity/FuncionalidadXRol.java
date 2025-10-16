
package com.ejercito.mesaAyuda.persistence.entity;

import lombok.Data;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
/**
 *
 * @author nelson.rueda
 */
@Data
@Entity
@Table(name = "FUNCIONALIDAD_X_ROL")

public class FuncionalidadXRol implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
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
    private Date fechaCrea;
    @Column(name = "FECHA_MODIFICA")
    private Date fechaModifica;
    @Column(name = "IP")
    private String ip;
    @JoinColumn(name = "FUNCIONALIDAD_FK", referencedColumnName = "ID")
    @ManyToOne
    private Funcionalidad funcionalidadFk;
    @JoinColumn(name = "ROL_FK", referencedColumnName = "CODIGO")
    @ManyToOne
    private Rol rolFk;

}
