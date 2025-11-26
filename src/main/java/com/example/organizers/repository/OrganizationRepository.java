package com.example.organizers.repository;

import com.example.organizers.entity.Organization;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

@SuppressWarnings("unused")
public interface OrganizationRepository extends JpaRepository<Organization, Long> {
    boolean existsByEmail(String email);
    boolean existsByEmailAndDeletedFalse(String email);
    boolean existsByPhoneAndDeletedFalse(String phone);

    @Query("select o from Organization o " +
            "where o.deleted = false and (" +
            " lower(o.name) like lower(concat('%', :q, '%')) or " +
            " lower(o.email) like lower(concat('%', :q, '%')) or " +
            " o.phone like concat('%', :q, '%') )")
    Page<Organization> search(@Param("q") String q, Pageable pageable);

    // optional: findByIdAndDeletedFalse
    default java.util.Optional<Organization> findByIdNotDeleted(Long id) {
        return findById(id).filter(o -> !o.isDeleted());
    }
}


