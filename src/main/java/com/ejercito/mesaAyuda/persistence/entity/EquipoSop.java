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
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

/**
 *
 * @author nelson.rueda
 */
@Data
@Entity
@Table(name = "EQUIPO_SOP")

public class EquipoSop implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(generator = "SEC_EQUIPO_SOP", strategy = GenerationType.SEQUENCE)
    @SequenceGenerator(name = "SEC_EQUIPO_SOP", sequenceName = "SEC_EQUIPO_SOP", allocationSize = 1)
    @Column(name = "ID")
    private Integer id;
    @Column(name = "NOMBRE_EQUIPO")
    private String nombreEquipo;
    @Column(name = "DESCRIPCION_EQUIPO")
    private String descripcionEquipo;
    @Column(name = "IP_CREA_EQUIPO")
    private String ipCreaEquipo;
    @Column(name = "IP_ACTUALIZA_EQUIPO")
    private String ipActualizaEquipo;
    @Column(name = "QUIEN_CREA")
    private String quienCrea;
    @Column(name = "QUIEN_ACTUALIZA")
    private String quienActualiza;
    @Column(name = "FECHA_CREA")
    private Date fechaCrea;
    @Column(name = "FECHA_ACTUALIZA")
    private Date fechaActualiza;
    @Column(name = "ACTIVO")
    private int activo;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "equipoSopFk")
    private List<EmpXEquipo> empXEquipoList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "equipoSopFk")
    private List<TemaSoporte> temaSoporteList;
    @JoinColumn(name = "AREA_DEPEN_X_UNIDAD_FK", referencedColumnName = "ID")
    @ManyToOne
    private AreaDepenXUnidad areaDepenXunidadFk;
    @JoinColumn(name = "LIDER_EQ_EMPLEADO_FK", referencedColumnName = "ID")
    @ManyToOne
    private Empleado liderEqEmpleadoFk;

}
