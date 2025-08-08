package org.proj.interviewtask.models;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "goats")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Goat implements Animal, Food, Herbivore {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false, unique = true, length = 64)
    private String name;

    @Column(name = "is_alive", nullable = false)
    private boolean alive = true;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "eaten_by_lion_id")
    @JsonBackReference
    private Lion eatenByLion;

    @OneToMany(mappedBy = "eatenByGoat", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonManagedReference
    private List<Grass> eatenGrass = new ArrayList<>();

    public Goat(String name) {
        this.name = name;
    }

    @Override
    public boolean canEat() {
        return alive;
    }

    @Override
    public boolean canEat(Food food) {
        return food.isEdible() && food instanceof Grass;
    }

    @Override
    public void eat(Food food) {
        if (!canEat(food)) {
            throw new IllegalStateException("Goat cannot eat this food");
        }

        if (food instanceof Grass grass) {
            grass.setEatenByGoat(this);
            eatenGrass.add(grass);
        }

        this.updatedAt = LocalDateTime.now();
    }

    @Override
    public boolean isEdible() {
        return alive;
    }

    @Override
    public void setConsumed(boolean consumed) {
        this.alive = !consumed;
    }
}

