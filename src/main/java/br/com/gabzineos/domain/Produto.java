package br.com.gabzineos.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "TB_PRODUCT")
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "product_seq")
    @SequenceGenerator(name = "product_seq", sequenceName = "sq_product", initialValue = 1, allocationSize = 100)
    private Integer idProduct;

    @Column(name = "NAME", length = 50, nullable = false)
    private String nameProduct;

    @Column(name = "ESTOQUE_PRODUCT", nullable = false)
    private Integer estoqueProduct;

    @Column(name = "DESC_PRODUCT", nullable = false)
    private String descproduct;

    public Integer getIdProduct() {
        return idProduct;
    }

    public void setIdProduct(Integer idProduct) {
        this.idProduct = idProduct;
    }

    public String getNameProduct() {
        return nameProduct;
    }

    public void setNameProduct(String nameProduct) {
        this.nameProduct = nameProduct;
    }

    public Integer getEstoqueProduct() {
        return estoqueProduct;
    }

    public void setEstoqueProduct(Integer estoqueProduct) {
        this.estoqueProduct = estoqueProduct;
    }

    public String getDescproduct() {
        return descproduct;
    }

    public void setDescproduct(String descproduct) {
        this.descproduct = descproduct;
    }
}
