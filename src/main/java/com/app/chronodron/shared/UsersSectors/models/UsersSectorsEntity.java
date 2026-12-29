package com.app.chronodron.shared.UsersSectors.models;

import java.time.Instant;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.SourceType;
import org.hibernate.annotations.UpdateTimestamp;

import com.app.chronodron.shared.Sectors.enums.SectorAccessLevel;
import com.app.chronodron.shared.Sectors.models.SectorEntity;
import com.app.chronodron.shared.Users.models.UsersEntity;
import com.app.chronodron.shared.UsersSectors.enums.UsersSectorsStatus;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "users_sectors", uniqueConstraints = @UniqueConstraint(name = "uk_users_sectors_user_sector", columnNames = {
        "user_id", "sector_id" }))
public class UsersSectorsEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private UsersEntity user;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "sector_id", nullable = false)
    private SectorEntity sector;

    @Enumerated(EnumType.STRING)
    @Column(name = "access_level", nullable = false)
    private SectorAccessLevel accessLevel = SectorAccessLevel.MEMBER;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UsersSectorsStatus status = UsersSectorsStatus.ACTIVE;

    @CreationTimestamp(source = SourceType.DB)
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @UpdateTimestamp(source = SourceType.DB)
    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;
}
