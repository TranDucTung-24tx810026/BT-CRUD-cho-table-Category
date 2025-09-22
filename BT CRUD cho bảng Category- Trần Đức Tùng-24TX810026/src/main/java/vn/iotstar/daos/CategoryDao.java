package vn.iotstar.daos;

import vn.iotstar.models.CategoryModel;
import java.util.List;

public interface CategoryDao {
    List<CategoryModel> findAll();
    CategoryModel findById(int id);
    void insert(CategoryModel category);
    void update(CategoryModel category);
    void delete(int id);
}
