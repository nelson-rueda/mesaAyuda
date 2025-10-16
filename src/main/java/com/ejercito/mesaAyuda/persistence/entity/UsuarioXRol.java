package com.ejercito.mesaAyuda.persistence.entity;

import lombok.Data;

import java.io.Serializable;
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
@Table(name = "USUARIO_X_ROL")
public class UsuarioXRol implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(generator = "SEC_USUARIO_X_ROL", strategy = GenerationType.SEQUENCE)
    @SequenceGenerator(name="SEC_USUARIO_X_ROL",sequenceName = "SEC_USUARIO_X_ROL",allocationSize = 1)
    @Column(name = "ID")
    private Long id;
    @Column(name = "IP")
    private String ip;
    @Column(name = "USUARIO_CREA")
    private String usuarioCrea;
    @Column(name = "FECHA_MODIFICA")
    private Date fechaModifica;
    @Column(name = "FECHA_CREA")
    private Date fechaCrea;
    @Column(name = "USUARIO_MODIFICA")
    private String usuarioModifica;
    @ManyToOne
    @JoinColumn(name = "ROL_FK", referencedColumnName = "CODIGO")
    private Rol rolFk;
    @ManyToOne
    @JoinColumn(name = "USUARIO_FK", referencedColumnName = "ID")
    private Usuario usuarioFk;

}
