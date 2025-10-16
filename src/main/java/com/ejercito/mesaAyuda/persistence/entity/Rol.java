
package com.ejercito.mesaAyuda.persistence.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Date;
import java.util.List;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Transient;

/**
 *
 * @author nelson.rueda
 */
@Data
@Entity
@Table(name = "ROL")

public class Rol implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Column(name = "CODIGO")
    private String codigo;
    @Column(name = "NOMBRE")
    private String nombre;
    @Column(name = "DESCRIPCION")
    private String descripcion;
    @Column(name = "FECHA_CREA")
    private Date fechaCrea;
    @Column(name = "USUARIO_CREA")
    private String usuarioCrea;
    @Column(name = "FECHA_MODIFICA")
    private Date fechaModifica;
    @Column(name = "USUARIO_MODIFICA")
    private String usuarioModifica;
    @Column(name = "IP")
    private String ip;
    @Column(name = "ACTIVO")
    private BigInteger activo;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "rolFk")
    private List<FuncionalidadXRol> funcionalidadXRolList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "rolFk")
    private List<UsuarioXRol> usuarioXRolList;


    @Transient
    public String getDescripcionActivo() {
        BigInteger act = BigInteger.valueOf(1L);
        if (activo == act) {
            return "ACTIVO";
        }else{
         return "INACTIVO";
        }
        
    }
}
