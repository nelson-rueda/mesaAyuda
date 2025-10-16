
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
@Table(name = "PLANTILLA_CORREO")

public class PlantillaCorreo implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(generator = "SEC_PLANTILLA_CORREO", strategy = GenerationType.SEQUENCE)
    @SequenceGenerator(name = "SEC_PLANTILLA_CORREO", sequenceName = "SEC_PLANTILLA_CORREO", allocationSize = 1)
    @Column(name = "ID")
    private Long id;
    @Column(name = "NOMBRE")
    private String nombre;
    @Column(name = "DESCRIPCION")
    private String descripcion;
    @Column(name = "ASUNTO")
    private String asunto;
    @Column(name = "CUERPO")
    private String cuerpo;
    @Column(name = "QUIEN_CREA")
    private String quienCrea;
    @Column(name = "FECHA_CREA")
    private Date fechaCrea;
    @Column(name = "QUIEN_ACTUALIZA")
    private String quienActualiza;
    @Column(name = "FECHA_ACTUALIZA")
    private Date fechaActualiza;

}
