package vn.iotstar.models;

import java.io.Serializable;
import java.sql.Date;

public class CategoryModel implements Serializable {
    private static final long serialVersionUID = 1L;

    private int id;
    private String name;
    private String description;
    private Date createddate;

    public CategoryModel() {
        super();
    }

    public CategoryModel(int id, String name, String description, Date createddate) {
        super();
        this.id = id;
        this.name = name;
        this.description = description;
        this.createddate = createddate;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Date getCreateddate() {
        return createddate;
    }

    public void setCreateddate(Date createddate) {
        this.createddate = createddate;
    }

    @Override
    public String toString() {
        return "CategoryModel [id=" + id + ", name=" + name + ", description=" + description + ", createddate=" + createddate + "]";
    }
}