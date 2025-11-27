package com.vladimirbabin.github.async_spring_practice.adapters.out.persistence;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.math.BigDecimal;
import java.time.LocalDateTime;


@Getter
@Setter
@Table("trades")
public class TradeEntity {

    @Id
    private Long id;

    @NotNull
    @Column("buying_account_id")
    private Long buyingAccountId;

    @NotNull
    @Column("selling_account_id")
    private Long sellingAccountId;

    @NotNull
    @NotEmpty
    @Column("product_name")
    private String productName;

    @Column("product_quantity")
    private int productQuantity;

    @NotNull
    @Column("product_buying_price")
    private BigDecimal productBuyingPrice;

    @NotNull
    @Column("product_selling_price")
    private BigDecimal productSellingPrice;

    @CreatedBy
    @Column("created_by")
    private Long createdBy;

    @LastModifiedBy
    @Column("modified_by")
    private Long modifiedBy;

    @CreatedDate
    @Column("created_date")
    private LocalDateTime createdDate;

    @LastModifiedDate
    @Column("modified_date")
    private LocalDateTime modifiedDate;

}
