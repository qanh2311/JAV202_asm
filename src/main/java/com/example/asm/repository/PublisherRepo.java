package com.example.asm.repository;

import com.example.asm.model.Publisher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface PublisherRepo extends JpaRepository<Publisher, Integer> {

    // Lấy danh sách chưa bị ẩn
    @Query(value = "SELECT * FROM Publisher WHERE status = 1",
            countQuery = "SELECT count(*) FROM Publisher WHERE status = 1",
            nativeQuery = true)
    Page<Publisher> findAllActive(Pageable pageable);

    @Query(value = "SELECT * FROM Publisher WHERE name LIKE %?1% AND status = 1",
            nativeQuery = true)
    Page<Publisher> searchByName(String name, Pageable pageable);

    @Query(value = "SELECT * FROM Publisher WHERE (totalPublishedBooks BETWEEN ?1 AND ?2) AND status = 1",
            nativeQuery = true)
    Page<Publisher> searchByTotalRange(Integer min, Integer max, Pageable pageable);
}