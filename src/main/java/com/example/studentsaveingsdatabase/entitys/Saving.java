package com.example.studentsaveingsdatabase.entitys;

import com.example.studentsaveingsdatabase.enums.SavingTypes;

import com.example.studentsaveingsdatabase.records.Money;
import com.example.studentsaveingsdatabase.records.Percentage;
import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "savings")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Saving {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Setter(AccessLevel.NONE)
    private UUID id;

    @Column(name = "saving_type", nullable = false)
    @Enumerated(EnumType.STRING)
    private SavingTypes type;

    @Embedded
    @AttributeOverride(name = "amount",   column = @Column(name = "money_amount", precision = 19, scale = 4))
    @AttributeOverride(name = "currency", column = @Column(name = "money_currency", length = 3))
    private Money money;

    @Embedded
    @AttributeOverride(name = "value", column = @Column(name = "percentage", precision = 5, scale = 2))
    private Percentage percentage;

    @PrePersist
    @PreUpdate
    private void validateValueMatchType(){
        boolean isVaild = switch (type) {
            case PERCENT -> percentage != null && money == null;
            case MONEY -> percentage == null && money != null;
        };
        if(!isVaild){
            throw new IllegalStateException("Saving of type " + type + " has wrong value fields set");
        }
    }
}
