package com.atv3.pedidos.Services;

import com.atv3.pedidos.Models.PedidoModel;
import com.atv3.pedidos.Repositories.PedidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PedidoService {

    @Autowired
    PedidoRepository pedidoRepository;

    public List<PedidoModel> findAll(){
        return pedidoRepository.findAll();
    }

    public PedidoModel criarPedido(PedidoModel pedidoModel){
        return pedidoRepository.save(pedidoModel);
    }

    public Optional<PedidoModel> buscarId(Long id){
        return pedidoRepository.findById(id);
    }

    public PedidoModel atualizar(Long id, PedidoModel pedidoModel){
        PedidoModel newPedido = pedidoRepository.findById(id).get();
        newPedido.setData(pedidoModel.getData());
        newPedido.setStatus(pedidoModel.getStatus());
        newPedido.setValorTotal(pedidoModel.getValorTotal());
        return pedidoRepository.save(newPedido);
    }

    public void deletar(Long id){
        pedidoRepository.deleteById(id);
    }
}