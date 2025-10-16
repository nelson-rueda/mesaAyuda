
package com.ejercito.mesaAyuda.persistence.entity;

import lombok.Data;

import java.io.Serializable;
import java.util.List;
import javax.persistence.*;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author nelson.rueda
 */
@Data
@Entity
@Table(name = "EMPLEADO")
public class Empleado implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(generator = "SEC_EMPLEADO", strategy = GenerationType.SEQUENCE)
    @SequenceGenerator(name = "SEC_EMPLEADO", sequenceName = "SEC_EMPLEADO", allocationSize = 1)
    @Column(name = "ID")
    private Long id;
    @Column(name = "NOMBRES")
    private String nombres;
    @Column(name = "TELEFONO")
    private String telefono;
    @Column(name = "APELLIDOS")
    private String apellidos;
    @Column(name = "EMAIL_PERSONAL")
    private String emailPersonal;
    @Column(name = "IDENTIFICACION")
    private String identificacion;
    @Column(name = "ID_SIATH")
    private String idSiath;
    @Column(name = "CORREO_MESA")
    private String correoMesa;
    @Column(name = "ESTADO_EMPLEADO")
    private String estadoEmpleado;
    @OneToMany(mappedBy = "empTecAsignadoFk")
    private List<TemaSoporte> temaSoporteList;
    @Column(name = "ACTIVO")
    private String activo;
    @Column(name = "NOT_CORREO_PER")
    private Boolean notCorreoPer;
    @OneToMany(mappedBy = "empleadoJefeFk")
    private List<AreaDepenXUnidad> areaDepenXUnidadList;
    @JoinColumn(name = "GRADO_FK", referencedColumnName = "ID")
    @ManyToOne
    private Grado gradoFk;
    @JoinColumns({
        @JoinColumn(name = "UNIDAD_FUERZA_LABORANDO_FK", referencedColumnName = "FUERZA")
        , @JoinColumn(name = "UNIDAD_CONS_LABORANDO_FK", referencedColumnName = "CONSECUTIVO")})
    @ManyToOne
    private VmwUnidadesSth unidadLaborando;

    @JoinColumns({
        @JoinColumn(name = "FUERZA_SOPORTE", referencedColumnName = "FUERZA")
        , @JoinColumn(name = "UNIDAD_SOPORTE", referencedColumnName = "CONSECUTIVO")})
    @ManyToOne
    private VmwUnidadesSth unidadSoporte;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "empleadoFk")
    private List<Usuario> usuarioList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "liderEqEmpleadoFk")
    private List<EquipoSop> equipoSopList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "empleadoFk")
    public List<EmpXEquipo> empXEquipoList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "empleadoFk")
    private List<EmpleadoXDepenUnidad> listaEmpleadoXdepenUnida;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "empleadoEnviaFk")
    private List<MsjTicket> msjTicketList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "empCreaFk")
    private List<Ticket> ticketList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "empTecnicoAsignadoFk")
    private List<Ticket> ticketAsignadosList;
    @OneToOne(mappedBy = "empleadoFk")
    private Usuario usuario;

//    @Transient
//    public String getUsuarioLaboraUnidad() {
//        if (this.usuarioList.get(0).getUsuarioXRolList().size() > 1) {
//            boolean tiene = false;
//            for (UsuarioXRol uxr : usuarioList.get(0).getUsuarioXRolList()) {
//                if (uxr != null && (uxr.getRolFk().getCodigo().equals(RolesEnum.ROL_ADMIN_UNIDAD.getCodigo())
//                        || uxr.getRolFk().getCodigo().equals(RolesEnum.ROL_JEFE_DEPEN.getCodigo())
//                        || uxr.getRolFk().getCodigo().equals(RolesEnum.ROL_TECNICO.getCodigo()))) {
//
//                    tiene = true;
//
//                }
//            }
//            if (tiene) {
//                return "SI";
//            }else{
//             return "NO";
//            }
//
//        } else {
//            return "NO";
//        }
//    }

    @Transient
    public String getPostFirma() {
        return getGradoFk().getNombre() + "." + " " + getNombres() + " " + getApellidos();
    }

}
