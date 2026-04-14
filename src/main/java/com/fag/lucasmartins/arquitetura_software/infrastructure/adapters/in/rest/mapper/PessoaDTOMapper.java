package com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.rest.mapper;

import com.fag.lucasmartins.arquitetura_software.core.domain.bo.PessoaBO;
import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.rest.dto.PessoaDTO;

public class PessoaDTOMapper {
  
  private PessoaDTOMapper() {
  }

  public static PessoaDTO toDto(PessoaBO bo) {
    PessoaDTO pessoaDTO = new PessoaDTO();
    pessoaDTO.setId(bo.getId());
    pessoaDTO.setNomeCompleto(bo.getNomeCompleto());
    pessoaDTO.setCpf(bo.getCpf());
    pessoaDTO.setDataNascimento(bo.getDataNascimento());
    pessoaDTO.setEmail(bo.getEmail());
    pessoaDTO.setTelefone(bo.getTelefone());
    return pessoaDTO;
  }

  public static PessoaBO toBO(PessoaDTO dto) {
    return new PessoaBO(
        dto.getId(),
        dto.getNomeCompleto(),
        dto.getCpf(),
        dto.getDataNascimento(),
        dto.getEmail(),
        dto.getTelefone());
  }
}
