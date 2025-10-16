
package com.ejercito.mesaAyuda.persistence.entity;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

/**
 *
 * @author nelson.rueda
 */
@Data
@Entity
@Table(name = "HISTORICO_ADMIN_UNIDAD")

public class HistoricoAdminUnidad implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(generator = "SEC_HISTORICO_ADMIN_UNIDAD", strategy = GenerationType.SEQUENCE)
    @SequenceGenerator(name = "SEC_HISTORICO_ADMIN_UNIDAD", sequenceName = "SEC_HISTORICO_ADMIN_UNIDAD", allocationSize = 1)
    @Column(name = "ID")
    private BigDecimal id;
    @Column(name = "ID_UNIDAD")
    private BigInteger idUnidad;
    @Column(name = "SIGLA_UNIDAD")
    private String siglaUnidad;
    @Column(name = "USUARIO_QUITA")
    private String usuarioQuita;
    @Column(name = "USUARIO_ASIGNA")
    private String usuarioAsigna;
    @Column(name = "NOMBRES_ADMIN")
    private String nombresAdmin;
    @Column(name = "CEDULA")
    private String cedula;
    @Column(name = "FECHA_DESDE")
    private Date fechaDesde;
    @Column(name = "FECHA_HASTA")
    private Date fechaHasta;

}
