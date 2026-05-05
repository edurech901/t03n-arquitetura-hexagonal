package com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.messaging.criarpedido.mapper;

import java.util.List;
import java.util.stream.Collectors;

import com.fag.lucasmartins.arquitetura_software.core.domain.bo.PedidoBO;
import com.fag.lucasmartins.arquitetura_software.core.domain.bo.PedidoProdutoBO;
import com.fag.lucasmartins.arquitetura_software.core.domain.bo.PessoaBO;
import com.fag.lucasmartins.arquitetura_software.core.domain.bo.ProdutoBO;
import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.messaging.criarpedido.dto.OrderItemDTO;
import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.messaging.criarpedido.dto.PedidoDTO;

public class PedidoDTOMapper {

  public static PedidoBO toBo(PedidoDTO dto) {
    PedidoBO bo = new PedidoBO();
    bo.setCep(dto.getZipCode());
    PessoaBO pessoaBO = new PessoaBO();
    pessoaBO.setId(dto.getCustomerId());
    bo.setPessoa(pessoaBO);
    List<PedidoProdutoBO> items = dto.getOrderItems().stream()
        .map(PedidoDTOMapper::mapOrderItemToPedidoProdutoBO)
        .collect(Collectors.toList());
    bo.setItens(items);

    return bo;
  }

  private static PedidoProdutoBO mapOrderItemToPedidoProdutoBO(OrderItemDTO orderItem) {
    PedidoProdutoBO pedidoProdutoBO = new PedidoProdutoBO();

    pedidoProdutoBO.setQuantidade(orderItem.getAmount());

    ProdutoBO produto = new ProdutoBO();
    produto.setId(orderItem.getSku());
    pedidoProdutoBO.setProduto(produto);

    return pedidoProdutoBO;
  }
}
