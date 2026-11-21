package co.istad.reaksmey.ecommerce.features.category;

import co.istad.reaksmey.ecommerce.features.products.Product;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
@NoArgsConstructor
// Make to be POJO (Plain old java object)
@Entity
@Table(name = "categories")
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;  // generate id

    @Column(nullable = false, length = 50, unique = true)
    private String name;

    private String description;
    private String icon;

    @OneToMany(mappedBy = "category")
    private List<Product> products;
}
