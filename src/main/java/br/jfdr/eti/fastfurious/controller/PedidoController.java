/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.jfdr.eti.fastfurious.controller;

import br.jfdr.eti.fastfurious.domain.model.Pedido;
import br.jfdr.eti.fastfurious.domain.model.StatusPedido;
import br.jfdr.eti.fastfurious.dto.PedidoDTO;
import br.jfdr.eti.fastfurious.service.PedidoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author sesi3dia
 */
@RestController
@RequestMapping("/pedido")
public class PedidoController {

    @Autowired
    private PedidoService pedidoService;

    @PostMapping
    @Parameter(name = "pedido", description = "add pedido")
    @Operation(summary = "Recebe as informações", description = "Adiciona o pedido")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Successfully"),
        @ApiResponse(responseCode = "400", description = "Bad Request")
    })
    
    public ResponseEntity<Pedido> fazerPedido(@RequestBody PedidoDTO pedidoDTO) {
        // Chama o nosso Service que faz toda a mágica de calcular e salvar
        Pedido novoPedido = pedidoService.realizarPedido(pedidoDTO);

        // Retorna o status 201 (Created) e os dados do pedido salvo
        return ResponseEntity.status(HttpStatus.CREATED).body(novoPedido);
    }

    @GetMapping
    
    @Operation(summary = "Pega todos os pedidos", description = "Retorna lista de pedidos")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "sucesso"),
        @ApiResponse(responseCode = "404", description = "Not found")
    })
    
    public ResponseEntity<List<Pedido>> listarPedidos() {
        List<Pedido> pedidos = pedidoService.listarTodos();
        return ResponseEntity.ok(pedidos);
    }

    @GetMapping("/status/{status}")
   
    @Operation(summary = "Pega pedido pelo status", description = "Retorna lista de pedidos pelo status")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "sucesso"),
        @ApiResponse(responseCode = "404", description = "Not found")
    })
    
    public ResponseEntity<List<Pedido>> listarPorStatus(@PathVariable StatusPedido status) {
        List<Pedido> pedidos = pedidoService.listarPorStatus(status);
        return ResponseEntity.ok(pedidos);
    }

    @PutMapping("/{id}/status/{status}")
    
     
    @Parameter(name = "pedido id", description = "atualiza status do pedido")
    @Operation(summary = "Procura cliente pelo id", description = "Faz atualizações")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Successfully"),
        @ApiResponse(responseCode = "400", description = "Bad Request")
    })
    
    public ResponseEntity<Pedido> atualizarStatus(@PathVariable Long id, @PathVariable StatusPedido status) {
        Pedido pedidoAtualizado = pedidoService.atualizarStatus(id, status);
        return ResponseEntity.ok(pedidoAtualizado);
    }

    // Rota para ver os detalhes de um pedido específico
    @GetMapping("/{id}")
    @Operation(summary = "Pega todos os pedido pelo id", description = "Retorna lista de pedidos pelo id")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "sucesso"),
        @ApiResponse(responseCode = "404", description = "Not found")
    })
    
    public ResponseEntity<Pedido> buscarPedidoPorId(@PathVariable Long id) {
        Pedido pedido = pedidoService.buscarPorId(id);
        return ResponseEntity.ok(pedido);
    }

    @DeleteMapping("/{id}")
    
    @Parameter(name = "id", description = "pedido id", example = "1")
    @Operation(summary = "Procura pedido pelo ID", description = "Deleta o pedido pelo ID e muda status")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved"),
        @ApiResponse(responseCode = "400", description = "Bad Request")
    })
    
    public ResponseEntity<Pedido> cancelarPedido(@PathVariable Long id) {
        // Aproveitamos o método que já criamos para alterar o status!
        Pedido pedidoCancelado = pedidoService.atualizarStatus(id, StatusPedido.CANCELADO);
        return ResponseEntity.ok(pedidoCancelado);
    }
}

