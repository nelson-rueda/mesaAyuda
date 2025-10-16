package com.ejercito.mesaAyuda.persistence.entity;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import javax.persistence.*;

/**
 *
 * @author nelson.rueda
 */
@Data
@Entity
@Table(name = "SUBTEMAS")

public class SubTema implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(generator = "SEC_SUBTEMAS", strategy = GenerationType.SEQUENCE)
    @SequenceGenerator(name = "SEC_SUBTEMAS", sequenceName = "SEC_SUBTEMAS", allocationSize = 1)
    @Column(name = "ID")
    private Long id;
    @Column(name = "NOMBRE")
    private String nombre;
    @Column(name = "DESCRIPCION")
    private String descripcion;
    @Column(name = "DOCUMENTO_OBLIGAOTRIO")
    private boolean documentoObligatorio;
    @Column(name = "DESCRIPCION_DOCUMENTO")
    private String descripcionDocumento;
    @Column(name = "ESTADO")
    private boolean estado;
    @Column(name = "ES_OTRO")
    private boolean esOtro;
    @Column(name = "QUIEN_CREA")
    private String quienCrea;
    @Column(name = "QUIEN_ACTUALIZA")
    private String quienActualiza;
    @Column(name = "FECHA_CREA")
    private Date fechaCrea;
    @Column(name = "FECHA_ACTUALIZA")
    private Date fechaActualiza;
    @JoinColumn(name = "TEMA_FK", referencedColumnName = "ID")
    @ManyToOne
    private Tema temaFk;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "subTemaFk")
    private List<Ticket> listaTickets;

    @Transient
    public String getDescripcionEstadoActivo() {
        return (this.estado) ? "SI" : "NO";
    }
    
    @Transient
    public String getDescripcionDocumObligatorio() {
        return (this.documentoObligatorio) ? "SI" : "NO";
    }

}
