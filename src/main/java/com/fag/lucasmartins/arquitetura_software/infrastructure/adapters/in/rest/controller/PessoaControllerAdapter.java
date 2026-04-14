package com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.rest.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fag.lucasmartins.arquitetura_software.application.ports.in.service.PessoaServicePort;
import com.fag.lucasmartins.arquitetura_software.core.domain.bo.PessoaBO;
import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.rest.dto.PessoaDTO;
import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.rest.mapper.PessoaDTOMapper;

@RestController
@RequestMapping("/pessoa")
public class PessoaControllerAdapter {

  private final PessoaServicePort pessoaServicePort;

  public PessoaControllerAdapter(PessoaServicePort pessoaServicePort) {
    this.pessoaServicePort = pessoaServicePort;
  }

  @PostMapping
  public ResponseEntity<PessoaDTO> cadastrarPessoa(@RequestBody PessoaDTO pessoaDTO) {
    PessoaBO pessoaBO = PessoaDTOMapper.toBO(pessoaDTO);

    PessoaBO pessoaBOCadastrada = pessoaServicePort.salvar(pessoaBO);

    PessoaDTO pessoaDTOCadastrada = PessoaDTOMapper.toDto(pessoaBOCadastrada);

    return ResponseEntity.status(HttpStatus.CREATED).body(pessoaDTOCadastrada);
  }

}
