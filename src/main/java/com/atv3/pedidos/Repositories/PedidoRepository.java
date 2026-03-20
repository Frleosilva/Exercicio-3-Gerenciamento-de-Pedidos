package com.atv3.pedidos.Repositories;

import com.atv3.pedidos.Models.PedidoModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository<PedidoModel, Long> {
}
