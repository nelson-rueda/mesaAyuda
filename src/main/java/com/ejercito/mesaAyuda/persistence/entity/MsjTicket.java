/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ejercito.mesaAyuda.persistence.entity;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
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
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author nelson.rueda
 */
@Data
@Entity
@Table(name = "MSJ_TICKET")

public class MsjTicket implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(generator = "SEC_MSJ_TICKET", strategy = GenerationType.SEQUENCE)
    @SequenceGenerator(name = "SEC_MSJ_TICKET", sequenceName = "SEC_MSJ_TICKET", allocationSize = 1)
    @Column(name = "ID")
    private BigDecimal id;
    @Column(name = "DETALLE_MENSAJE")
    private String detalleMensaje;
    @Column(name = "FECHA_ENVIO")
    private Date fechaEnvio;
    @Column(name = "TIPO_MENSAJE")
    private String tipoMensaje;
    @JoinColumn(name = "EMPLEADO_ENVIA_FK", referencedColumnName = "ID")
    @ManyToOne
    private Empleado empleadoEnviaFk;
    @JoinColumn(name = "TICKET_FK", referencedColumnName = "ID")
    @ManyToOne
    private Ticket ticketFk;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "msjTicketFk")
    private List<ArchivoTicket> archivoTicketList;

}
