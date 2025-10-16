/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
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

/**
 *
 * @author nelson.rueda
 */
@Data
@Entity
@Table(name = "PARAMETRO")

public class Parametro implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(generator = "SEC_PARAMETRO", strategy = GenerationType.SEQUENCE)
    @SequenceGenerator(name="SEC_PARAMETRO",sequenceName = "SEC_PARAMETRO",allocationSize = 1)
    @Column(name = "ID")
    private Long id;
    @Column(name = "NOMBRE")
    private String nombre;
    @Column(name = "GRUPO")
    private String grupo;
    @Column(name = "VALOR")
    private String valor;
    @Column(name = "DESCRIPCION")
    private String descripcion;
    @Column(name = "VALOR_MAXIMO")
    private String valorMaximo;
    @Column(name = "SIGLA")
    private String sigla;
    @Column(name = "USUARIO_CREA")
    private String usuarioCrea;
    @Column(name = "FECHA_CREA")
    private Date fechaCrea;
    @Column(name = "USUARIO_MODIFICA")
    private String usuarioModifica;
    @Column(name = "FECHA_MODIFICA")
    private Date fechaModifica;

}
