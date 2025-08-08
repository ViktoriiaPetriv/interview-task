package org.proj.interviewtask.models;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "grass")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Grass implements Food {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "eaten_by_cow_id")
    @JsonBackReference
    private Cow eatenByCow;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "eaten_by_goat_id")
    @JsonBackReference
    private Goat eatenByGoat;

    @Override
    public boolean isEdible() {
        return eatenByCow == null && eatenByGoat == null;
    }

    @Override
    public void setConsumed(boolean consumed) {
        if (!consumed) {
            eatenByCow = null;
            eatenByGoat = null;
        } else {
            throw new UnsupportedOperationException("Consumption should be set via eater entity");
        }
    }

    public void setEatenByGoat(Goat goat) {
        this.eatenByGoat = goat;
        this.eatenByCow = null;
    }

    public void setEatenByCow(Cow cow) {
        this.eatenByCow = cow;
        this.eatenByGoat = null;
    }

}