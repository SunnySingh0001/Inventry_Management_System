package com.IMS.InventoryManagementSystem.services;


import com.IMS.InventoryManagementSystem.dtos.CategoryDTO;
import com.IMS.InventoryManagementSystem.dtos.Response;

public interface CategoryService {

    Response createCategory(CategoryDTO categoryDTO);

    Response getAllCategories();

    Response getCategoryById(Long id);

    Response updateCategory(Long id, CategoryDTO categoryDTO);

    Response deleteCategory(Long id);
}