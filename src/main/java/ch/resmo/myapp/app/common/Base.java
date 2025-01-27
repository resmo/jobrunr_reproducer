package ch.resmo.myapp.app.common;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.UuidGenerator;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;

import java.time.LocalDateTime;
import java.util.UUID;

@MappedSuperclass
@Getter
@Setter
@NoArgsConstructor
@ToString(onlyExplicitlyIncluded = true)
public abstract class Base {
    @Id
    @UuidGenerator(style = UuidGenerator.Style.TIME)
    @Column(name = "id", nullable = false, unique = true)
    @ToString.Include
    private UUID id;

    @Column(updatable = false)
    @CreatedDate
    protected LocalDateTime createdAt;

    @LastModifiedDate
    protected LocalDateTime lastModifiedAt;

    @PrePersist
    public void onPrePersist() {
        setCreatedAt(LocalDateTime.now());
        setLastModifiedAt(LocalDateTime.now());
    }

    @PreUpdate
    public void onPreUpdate() {
        setLastModifiedAt(LocalDateTime.now());
    }

}
