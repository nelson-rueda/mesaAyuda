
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
@Table(name = "USUARIO")
public class Usuario implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(generator = "SEC_USUARIO", strategy = GenerationType.SEQUENCE)
    @SequenceGenerator(name = "SEC_USUARIO", sequenceName = "SEC_USUARIO", allocationSize = 1)
    @Column(name = "ID")
    private Long id;
    @Column(name = "NOMBRE_USUARIO")
    private String nombreUsuario;
    @Column(name = "PASS")
    private String pass;
    @Column(name = "INTENTOS_ACTIVACION")
    private int intentosActivacion;
    @Column(name = "INTENTOS_LOGIN")
    private int intentosLogin;
    @Column(name = "CODIGO_ACTIVACION")
    private String codigoActivacion;
    @Column(name = "ACTIVO")
    private boolean activo;
    @Column(name = "REGISTRADO_OPENLDAP")
    private int registradoOpenldap;
    @Column(name = "FECHA_REGISTRO_OPENLDAP")
    private Date fechaRegistroOpenldap;
    @OneToMany(mappedBy = "usuarioFk", fetch = FetchType.LAZY)
    private List<UsuarioXRol> usuarioXRolList;
    @JoinColumn(name = "EMPLEADO_FK", referencedColumnName = "ID")
    @ManyToOne
    private Empleado empleadoFk;

}
