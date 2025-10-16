
package com.ejercito.mesaAyuda.persistence.entity;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import javax.persistence.*;

/**
 *
 * @author nelson.rueda
 */
@Data
@Entity
@Table(name = "TEMAS")
public class Tema implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(generator = "SEC_TEMA", strategy = GenerationType.SEQUENCE)
    @SequenceGenerator(name = "SEC_TEMA", sequenceName = "SEC_TEMA", allocationSize = 1)
    @Column(name = "ID")
    private BigDecimal id;
    @Column(name = "NOMBRE")
    private String nombre;
    @Column(name = "IP_CREA")
    private String ipCrea;
    @Column(name = "ACTIVO")
    private boolean activo;
    @Column(name = "QUIEN_CREA")
    private String quienCrea;
    @Column(name = "IP_ACTUALIZA")
    private String ipActualiza;
    @Column(name = "QUIEN_ACTUALIZA")
    private String quienActualiza;
    @Column(name = "FECHA_CREA")
    private Date fechaCrea;
    @Column(name = "DESCRIPCION")
    private String descripcion;
    @Column(name = "FECHA_ACTUALIZA")
    private Date fechaActualiza;
    @JoinColumn(name = "AREA_DEP_FK", referencedColumnName = "ID")
    @ManyToOne
    private AreaDepen areaDepFk;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "temaFk")
    private List<TemaSoporte> temaSoporteList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "temaFk")
    private List<SubTema> SubTemaList;

}
