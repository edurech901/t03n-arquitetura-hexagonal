package com.fag.lucasmartins.arquitetura_software.core.domain.bo;

import java.time.LocalDate;
import java.time.Period;
import java.util.UUID;

import com.fag.lucasmartins.arquitetura_software.core.domain.exceptions.DomainException;

public class PessoaBO {
  private UUID id;
  private String nomeCompleto;
  private String cpf;
  private LocalDate dataNascimento;
  private String email;
  private String telefone;

  public PessoaBO() {
  }

  public PessoaBO(UUID id, String nomeCompleto, String cpf, LocalDate dataNascimento, String email, String telefone) {
    this.id = id;
    this.nomeCompleto = nomeCompleto;
    this.cpf = cpf;
    this.dataNascimento = dataNascimento;
    this.email = email;
    this.telefone = telefone;
  }

  public void validarCadastro() {
    validarCpf();
    validarMaioridade();
    validarEmail();
    validarTelefone();
  }

  public UUID getId() {
    return id;
  }

  public void setId(UUID id) {
    this.id = id;
  }

  public String getNomeCompleto() {
    return nomeCompleto;
  }

  public void setNomeCompleto(String nomeCompleto) {
    this.nomeCompleto = nomeCompleto;
  }

  public String getCpf() {
    return cpf;
  }

  public void setCpf(String cpf) {
    this.cpf = cpf;
  }

  public LocalDate getDataNascimento() {
    return dataNascimento;
  }

  public void setDataNascimento(LocalDate dataNascimento) {
    this.dataNascimento = dataNascimento;
  }

  public String getEmail() {
    return email;
  }

  public void setEmail(String email) {
    this.email = email;
  }

  public String getTelefone() {
    return telefone;
  }

  public void setTelefone(String telefone) {
    this.telefone = telefone;
  }

  private void validarCpf() {
    if (cpf == null || cpf.isEmpty()) {
      throw new DomainException("CPF e obrigatorio.");
    }

    if (cpf.length() != 11) {
      throw new DomainException("CPF deve possuir 11 caracteres.");
    }
  }

  private void validarMaioridade() {
    if (dataNascimento == null) {
      throw new DomainException("Data de nascimento e obrigatoria.");
    }

    if (Period.between(dataNascimento, LocalDate.now()).getYears() < 18) {
      throw new DomainException("Pessoa deve ter no minimo 18 anos.");
    }
  }

  private void validarEmail() {
    if (email == null || email.isEmpty()) {
      throw new DomainException("E-mail e obrigatorio.");
    }

    if (!email.contains("@")) {
      throw new DomainException("E-mail deve possuir um formato valido.");
    }
  }

  private void validarTelefone() {
    if (telefone == null || telefone.length() != 11) {
      throw new DomainException("Telefone deve possuir 11 caracteres.");
    }
  }
}
