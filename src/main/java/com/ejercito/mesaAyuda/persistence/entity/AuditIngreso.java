
package com.ejercito.mesaAyuda.persistence.entity;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

/**
 *
 * @author nelson.rueda
 */
@Data
@Entity
@Table(name = "AUDIT_INGRESO")

public class AuditIngreso implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(generator = "SEQ_AUDIT_INGRESO", strategy = GenerationType.SEQUENCE)
    @SequenceGenerator(name="SEQ_AUDIT_INGRESO",sequenceName = "SEQ_AUDIT_INGRESO",allocationSize = 1)
    @Column(name = "ID")
    private Long id;
    @Column(name = "FECHA")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecha;
    @Column(name = "USUARIO")
    private String usuario;
    @Column(name = "IP")
    private String ip;
    @Column(name = "MAC")
    private String mac;
    @Column(name = "IDENTIFICACION_USUARIO")
    private String identificacionUsuario;
    @Column(name = "UNDE_SIGLA")
    private String undeSigla;
    @Column(name = "UNDE_NOMBRE")
    private String undeNombre;

}
