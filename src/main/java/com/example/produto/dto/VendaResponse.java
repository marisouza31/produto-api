package com.example.produto.dto;

import java.util.List;

public class VendaResponse {

    private String id;
    private String clienteId;
    private List<ItemVendaResponse> itens;
    private Double total;

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getClienteId() { return clienteId; }
    public void setClienteId(String clienteId) { this.clienteId = clienteId; }

    public List<ItemVendaResponse> getItens() { return itens; }
    public void setItens(List<ItemVendaResponse> itens) { this.itens = itens; }

    public Double getTotal() { return total; }
    public void setTotal(Double total) { this.total = total; }
}