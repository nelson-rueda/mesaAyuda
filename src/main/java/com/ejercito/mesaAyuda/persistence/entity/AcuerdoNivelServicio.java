
package com.ejercito.mesaAyuda.persistence.entity;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Transient;


@Data
@Entity
@Table(name = "ACUERDO_N_S")
public class AcuerdoNivelServicio implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(generator = "SEC_ANS", strategy = GenerationType.SEQUENCE)
    @SequenceGenerator(name = "SEC_ANS", sequenceName = "SEC_ANS", allocationSize = 1)
    @Column(name = "ID")
    private Integer id;
    @Column(name = "NOMBRE")
    private String nombre;
    @Column(name = "DESCRIPCION")
    private String descripcion;
    @Column(name = "IP_CREA")
    private String ipCrea;
    @Column(name = "IP_ACTUALIZA")
    private String ipActualiza;
    @Column(name = "QUIEN_CREA")
    private String quienCrea;
    @Column(name = "QUIEN_ACTUALIZA")
    private String quienActualiza;
    @Column(name = "FECHA_ACTUALIZA")
    private Date fechaActualiza;
    @Column(name = "FECHA_CREA")
    private Date fechaCrea;
    @Column(name = "HORAS_ANS")
    private int horasAns;
    @Column(name = "ACTIVO")
    private boolean activo;
    @Column(name = "NIVEL_PRIORIDAD")
    private Integer nivelPrioridad;
    @OneToMany(mappedBy = "acuerdoNSFk")
    private List<Ticket> ticketList;
    @OneToMany(mappedBy = "ansFk")
    private List<TemaSoporte> temaSoporteList;

    @Transient
    public String getEstadoAns() {
        return (this.activo) ? "SI" : "NO";
    }

    @Transient
    public String getDescripcionNivelPrioridad() {
        switch (nivelPrioridad) {
            case 1:
                return "MUY URGENTE";
            case 2:
                return "URGENTE";
            case 3:
                return "NORMAL";
            case 4:
                return "MEDIA";    
            case 5:
                return "BAJA";
            case 6:
                return "MUY BAJA";
            default:
                return "NORMAL";
        }
    }
}
