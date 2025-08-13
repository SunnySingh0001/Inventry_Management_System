package com.IMS.InventoryManagementSystem.services;


import com.IMS.InventoryManagementSystem.dtos.Response;
import com.IMS.InventoryManagementSystem.dtos.SupplierDTO;

public interface SupplierService {

    Response addSupplier(SupplierDTO supplierDTO);

    Response updateSupplier(Long id, SupplierDTO supplierDTO);

    Response getAllSupplier();

    Response getSupplierById(Long id);

    Response deleteSupplier(Long id);

}
