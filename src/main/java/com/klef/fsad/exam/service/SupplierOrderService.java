package com.klef.fsad.exam.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.exam.model.SupplierOrder;
import com.klef.fsad.exam.repository.SupplierOrderRepository;

@Service
public class SupplierOrderService 
{

    @Autowired
    private SupplierOrderRepository repo;

    public SupplierOrder addSupplierOrder(SupplierOrder order)
    {
        return repo.save(order);
    }

    public List<SupplierOrder> getOrders()
    {
        return repo.findAll();
    }

}