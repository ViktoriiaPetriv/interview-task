package org.proj.interviewtask.models;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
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
@Table(name = "lions")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Lion implements Animal, Predator {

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

    @OneToMany(mappedBy = "eatenByLion", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonManagedReference
    private List<Cow> eatenCows = new ArrayList<>();

    @OneToMany(mappedBy = "eatenByLion", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonManagedReference
    private List<Goat> eatenGoats = new ArrayList<>();

    public Lion(String name) {
        this.name = name;
    }

    @Override
    public boolean canEat() {
        return alive;
    }

    @Override
    public boolean canEat(Animal prey) {
        return alive && prey.isAlive() && (prey instanceof Cow || prey instanceof Goat);
    }

    @Override
    public void eat(Animal prey) {
        if (!canEat(prey)) {
            throw new IllegalStateException("Lion cannot eat this prey");
        }
        prey.setAlive(false);

        if (prey instanceof Cow cow) {
            cow.setEatenByLion(this);
            eatenCows.add(cow);
        } else if (prey instanceof Goat goat) {
            goat.setEatenByLion(this);
            eatenGoats.add(goat);
        }

        this.updatedAt = LocalDateTime.now();
    }
}
