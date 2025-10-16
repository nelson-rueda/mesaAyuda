
package com.ejercito.mesaAyuda.persistence.entity;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

/**
 *
 * @author nelson.rueda
 */
@Data
@Entity
@Table(name = "AREA_DEPEN")

public class AreaDepen implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(generator = "SEC_AREA_DEPENDENCIA", strategy = GenerationType.SEQUENCE)
    @SequenceGenerator(name = "SEC_AREA_DEPENDENCIA", sequenceName = "SEC_AREA_DEPENDENCIA", allocationSize = 1)
    @Column(name = "ID")
    private Integer id;
    @Column(name = "ACTIVO")
    private boolean activo;
    @Column(name = "NOMBRE_AREA_DEP")
    private String nombreAreaDep;
    @Column(name = "DESCRIPCION_AREA_DEP")
    private String descripcionAreaDep;
    @Column(name = "QUIEN_CREA")
    private String quienCrea;
    @Column(name = "QUIEN_ACTUALIZA")
    private String quienActualiza;
    @Column(name = "IP_ACTUALIZA")
    private String ipActualiza;
    @Column(name = "IP_CREA")
    private String ipCrea;
    @Column(name = "FECHA_CREA")
    private Date fechaCrea;
    @Column(name = "FECHA_ACTUALIZA")
    private Date fechaActualiza;
    @Column(name = "SECCION")
    private String seccion;
    @OneToMany(cascade = CascadeType.ALL,mappedBy = "areaDepenFk")
    private List<AreaDepenXUnidad> areaDepenXUnidadList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "areaDepFk")
    private List<Tema> listaTemas;

}