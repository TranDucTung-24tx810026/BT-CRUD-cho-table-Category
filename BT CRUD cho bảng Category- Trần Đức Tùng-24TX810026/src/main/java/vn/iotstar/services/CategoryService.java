package vn.iotstar.services;

import vn.iotstar.models.CategoryModel;
import java.util.List;

public interface CategoryService {
    List<CategoryModel> findAll();
    CategoryModel findById(int id);
    void insert(CategoryModel category);
    void update(CategoryModel category);
    void delete(int id);
}