package com.facem_bani_inc.coffee_shop_server.entity;

import jakarta.persistence.*;
import lombok.*;
import com.facem_bani_inc.coffee_shop_server.model.enums.ERole;

@Entity
@Table(name = "roles")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Role {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private ERole name;
}
