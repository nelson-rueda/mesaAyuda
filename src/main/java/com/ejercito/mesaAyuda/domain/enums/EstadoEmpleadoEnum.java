package com.ejercito.mesaAyuda.domain.enums;


public enum EstadoEmpleadoEnum {

    PEND_ACTIVACION("PA", "PENDIENTE ACTIVACIÓN"),
    ACTIVO("ACT", "ACTIVO USUARIO REGISTRADO"),
    CPASS("CPASS", "CAMBIAR CONTRASEÑA");


    private final String estado;
    private final String descripcion;

    EstadoEmpleadoEnum(String estado, String descripcion) {
        this.estado = estado;
        this.descripcion = descripcion;
    }

    public String getEstado() {
        return estado;
    }

    public String getDescripcion() {
        return descripcion;
    }
}
