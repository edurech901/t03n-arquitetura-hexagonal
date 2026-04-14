package com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.rest.mapper;

import com.fag.lucasmartins.arquitetura_software.core.domain.bo.PessoaBO;
import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.rest.dto.PessoaDTO;

public class PessoaDTOMapper {
  
  private PessoaDTOMapper() {
  }

  public static PessoaDTO toDto(PessoaBO bo) {
    PessoaDTO pessoaDTO = new PessoaDTO();
    pessoaDTO.setNomeCompleto(bo.getNomeCompleto());
    pessoaDTO.setCpf(bo.getCpf());
    pessoaDTO.setDataNascimento(bo.getDataNascimento());
    pessoaDTO.setEmail(bo.getEmail());
    pessoaDTO.setTelefone(bo.getTelefone());
    return pessoaDTO;
  }

  public static PessoaBO toBO(PessoaDTO dto) {
    PessoaBO pessoaBO = new PessoaBO();
    pessoaBO.setNomeCompleto(dto.getNomeCompleto());
    pessoaBO.setCpf(dto.getCpf());
    pessoaBO.setDataNascimento(dto.getDataNascimento());
    pessoaBO.setEmail(dto.getEmail());
    pessoaBO.setTelefone(dto.getTelefone());
    return pessoaBO;
  }
}
