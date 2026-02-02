package com.confiar.challenge.persistence.entity;

import com.confiar.challenge.persistence.enums.AssociateStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "associates")
@Getter
@Setter
@NoArgsConstructor
public class AssociateEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "document", nullable = false)
    private String document;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private AssociateStatus status;

    @OneToMany(
            mappedBy = "associate",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<AccountEntity> savingsAccounts;
}
