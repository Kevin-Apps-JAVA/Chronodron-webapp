package com.app.chronodron.shared.UsersRoles.repositories;

import java.util.List;
import java.util.Optional;

import com.app.chronodron.shared.Roles.enums.RoleStatus;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.app.chronodron.shared.UsersRoles.enums.UsersRolesStatus;
import com.app.chronodron.shared.UsersRoles.models.UsersRolesEntity;

public interface UsersRolesRepository extends JpaRepository<UsersRolesEntity, Long> {

        @Query("""
                        select ur from UsersRolesEntity ur
                        join fetch ur.role r
                        where ur.user.id = :userId
                          and ur.status = :linkStatus
                          and r.status = :roleStatus
                        """)
        List<UsersRolesEntity> findActiveRoles(
                        @Param("userId") Long userId,
                        @Param("linkStatus") UsersRolesStatus linkStatus,
                        @Param("roleStatus") RoleStatus roleStatus);

        Optional<UsersRolesEntity> findByUser_IdAndRole_Id(Long userId, Long roleId);

}
