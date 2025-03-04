/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ejercito.mesaAyuda.persistence.entity;

import java.io.Serializable;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author nelson.rueda
 */
@Entity
@Table(name = "EMPLEADO")
public class Empleado implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @GeneratedValue(generator = "SEC_EMPLEADO", strategy = GenerationType.SEQUENCE)
    @SequenceGenerator(name = "SEC_EMPLEADO", sequenceName = "SEC_EMPLEADO", allocationSize = 1)

    @Column(name = "ID")
    private Integer id;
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

    @OneToMany(mappedBy = "liderEqEmpleadoFk")
    private List<EquipoSop> equipoSopList;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "empleadoFk")
    public List<EmpXEquipo> empXEquipoList;

    @OneToMany(mappedBy = "empleadoFk")
    private List<EmpleadoXDepenUnidad> listaEmpleadoXdepenUnida;

    @Column(name = "NOT_CORREO_PER")
    private Integer notificarCorreoPersonal;
    @OneToMany(mappedBy = "empleadoEnviaFk")
    private List<MsjTicket> msjTicketList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "empCreaFk")
    private List<Ticket> ticketList;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "empTecnicoAsignadoFk")
    private List<Ticket> ticketAsignadosList;

    public Empleado() {
    }

    public Empleado(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getIdentificacion() {
        return identificacion;
    }

    public void setIdentificacion(String identificacion) {
        this.identificacion = identificacion;
    }

    public String getIdSiath() {
        return idSiath;
    }

    public void setIdSiath(String idSiath) {
        this.idSiath = idSiath;
    }

    public String getCorreoMesa() {
        return correoMesa;
    }

    public void setCorreoMesa(String correoMesa) {
        this.correoMesa = correoMesa;
    }

    public String getActivo() {
        return activo;
    }

    public void setActivo(String activo) {
        this.activo = activo;
    }

    public Grado getGradoFk() {
        return gradoFk;
    }

    public void setGradoFk(Grado gradoFk) {
        this.gradoFk = gradoFk;
    }

    public VmwUnidadesSth getUnidadLaborando() {
        return unidadLaborando;
    }

    public void setUnidadLaborando(VmwUnidadesSth unidadLaborando) {
        this.unidadLaborando = unidadLaborando;
    }

    @XmlTransient
    public List<Usuario> getUsuarioList() {
        return usuarioList;
    }

    public void setUsuarioList(List<Usuario> usuarioList) {
        this.usuarioList = usuarioList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    public String getCategoria() {
        if (gradoFk != null) {
            return gradoFk.getCategoria();
        }
        return null;
    }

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

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Empleado)) {
            return false;
        }
        Empleado other = (Empleado) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.mil.ejercito.getde.mesa.entidades.Empleado[ id=" + id + " ]";
    }

    @XmlTransient
    public List<EquipoSop> getEquipoSopList() {
        return equipoSopList;
    }

    public void setEquipoSopList(List<EquipoSop> equipoSopList) {
        this.equipoSopList = equipoSopList;
    }

    @XmlTransient
    public List<EmpXEquipo> getEmpXEquipoList() {
        return empXEquipoList;
    }

    public void setEmpXEquipoList(List<EmpXEquipo> empXEquipoList) {
        this.empXEquipoList = empXEquipoList;
    }

    @XmlTransient
    public List<AreaDepenXUnidad> getAreaDepenXUnidadList() {
        return areaDepenXUnidadList;
    }

    public void setAreaDepenXUnidadList(List<AreaDepenXUnidad> areaDepenXUnidadList) {
        this.areaDepenXUnidadList = areaDepenXUnidadList;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getEmailPersonal() {
        return emailPersonal;
    }

    public void setEmailPersonal(String emailPersonal) {
        this.emailPersonal = emailPersonal;
    }

    public String getEstadoEmpleado() {
        return estadoEmpleado;
    }

    public void setEstadoEmpleado(String estadoEmpleado) {
        this.estadoEmpleado = estadoEmpleado;
    }

    @XmlTransient
    public List<TemaSoporte> getTemaSoporteList() {
        return temaSoporteList;
    }

    public void setTemaSoporteList(List<TemaSoporte> temaSoporteList) {
        this.temaSoporteList = temaSoporteList;
    }

    @XmlTransient
    public List<EmpleadoXDepenUnidad> getListaEmpleadoXdepenUnida() {
        return listaEmpleadoXdepenUnida;
    }

    public void setListaEmpleadoXdepenUnida(List<EmpleadoXDepenUnidad> listaEmpleadoXdepenUnida) {
        this.listaEmpleadoXdepenUnida = listaEmpleadoXdepenUnida;
    }

    public Integer getNotificarCorreoPersonal() {
        return notificarCorreoPersonal;
    }

    public void setNotificarCorreoPersonal(Integer notificarCorreoPersonal) {
        this.notificarCorreoPersonal = notificarCorreoPersonal;
    }

    @XmlTransient
    public List<MsjTicket> getMsjTicketList() {
        return msjTicketList;
    }

    public void setMsjTicketList(List<MsjTicket> msjTicketList) {
        this.msjTicketList = msjTicketList;
    }

    @XmlTransient
    public List<Ticket> getTicketList() {
        return ticketList;
    }

    public void setTicketList(List<Ticket> ticketList) {
        this.ticketList = ticketList;
    }

    public List<Ticket> getTicketAsignadosList() {
        return ticketAsignadosList;
    }

    public void setTicketAsignadosList(List<Ticket> ticketAsignadosList) {
        this.ticketAsignadosList = ticketAsignadosList;
    }

    

    public VmwUnidadesSth getUnidadSoporte() {
        return unidadSoporte;
    }

    public void setUnidadSoporte(VmwUnidadesSth unidadSoporte) {
        this.unidadSoporte = unidadSoporte;
    }

}
