package com.ejercito.mesaAyuda.persistence.dao;


import com.ejercito.mesaAyuda.domain.dto.VmwUnidadesSthDto;
import com.ejercito.mesaAyuda.persistence.entity.VmwUnidadesSth;
import org.springframework.stereotype.Component;

@Component
public class VmwUnidadesDao {

    public VmwUnidadesSthDto vmwUnidadesSthDto(VmwUnidadesSth vmwUnidadesSth) {
        VmwUnidadesSthDto vmwUnidadesSthDto = new VmwUnidadesSthDto();
        vmwUnidadesSthDto.setDescripcionDependencia(vmwUnidadesSth.getDescripcionDependencia());
        vmwUnidadesSthDto.setVmwUnidadesSthPK(vmwUnidadesSth.getVmwUnidadesSthPK());
        vmwUnidadesSthDto.setUndeConsecutivo(vmwUnidadesSth.getUndeConsecutivo());
        vmwUnidadesSthDto.setVigente(vmwUnidadesSth.getVigente());
        vmwUnidadesSthDto.setSigla(vmwUnidadesSth.getIdSigla().getSigla());
        return vmwUnidadesSthDto;
    }

    public VmwUnidadesSth vmwUnidadesSth(VmwUnidadesSthDto vmwUnidadesSthDto) {
        VmwUnidadesSth vmwUnidadesSth = new VmwUnidadesSth();
        vmwUnidadesSth.setDescripcionDependencia(vmwUnidadesSthDto.getDescripcionDependencia());
        vmwUnidadesSth.setVmwUnidadesSthPK(vmwUnidadesSthDto.getVmwUnidadesSthPK());
        vmwUnidadesSth.setUndeConsecutivo(vmwUnidadesSthDto.getUndeConsecutivo());
        vmwUnidadesSth.setVigente(vmwUnidadesSthDto.getVigente());
        return vmwUnidadesSth;
    }
}
