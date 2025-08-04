package org.proj.interviewtask.domain;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorColumn;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
@Entity
@Table(name = "animal")
public abstract class Animal implements Edible {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    protected Long id;

    @Column(name = "name", unique = true, nullable = false)
    protected String name;

    @Column(name = "animal_type", nullable = false)
    protected AnimalType animalType;

    public Animal(String name) {
        this.name = name;
    }

    public Animal() {

    }

    public String getName() {
        return this.name;
    }


    public abstract boolean canEat(Edible food);

    public void eat(Edible food) {
        if (canEat(food)) {
            System.out.println("%s eats %s".formatted(name, food.getName()));
        } else {
            System.out.println("%s can't eat %s".formatted(name, food.getName()));
        }
    }

    @Override
    public FoodType getFoodType() {
        return FoodType.ANIMAL_BASED;
    }
}
