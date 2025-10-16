
package com.ejercito.mesaAyuda.persistence.entity;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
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
@Table(name = "ARCHIVO_TICKET")

public class ArchivoTicket implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(generator = "SEC_ARCHIVO_TICKET", strategy = GenerationType.SEQUENCE)
    @SequenceGenerator(name = "SEC_ARCHIVO_TICKET", sequenceName = "SEC_ARCHIVO_TICKET", allocationSize = 1)
    @Column(name = "ID")
    private BigDecimal id;
    @Column(name = "NOMBRE_ARCHIVO")
    private String nombreArchivo;
    @Column(name = "TIPO_ARCHIVO")
    private String tipoArchivo;
    @Column(name = "RUTA_ARCHIVO")
    private String rutaArchivo;
    @JoinColumn(name = "MSJ_TICKET_FK", referencedColumnName = "ID")
    @ManyToOne
    private MsjTicket msjTicketFk;

}
