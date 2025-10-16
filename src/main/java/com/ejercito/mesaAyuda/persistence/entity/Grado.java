
package com.ejercito.mesaAyuda.persistence.entity;

import lombok.Data;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.List;
import javax.persistence.*;

/**
 *
 * @author nelson.rueda
 */
@Data
@Entity
@Table(name = "GRADO")
public class Grado implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "ID")
    private Long id;
    @Column(name = "NOMBRE")
    private String nombre;
    @Column(name = "DESCRIPCION")
    private String descripcion;
    @Column(name = "ID_SIATH")
    private String idSiath;
    @Column(name = "CATEGORIA")
    private String categoria;
    @Column(name = "ID_CATEGORIA_SIATH")
    private Long idCategoriaSiath;
    @Column(name = "ORDEN")
    private Long orden;
    @Column(name = "FUERZA_SIATH")
    private Integer fuerzaSiath;
    @Column(name = "PERIODICIDAD_CONCEPTOS")
    private BigInteger periodicidadConceptos;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "gradoFk")
    private List<Empleado> empleadoList;

}
