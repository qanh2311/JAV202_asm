package com.example.asm.repository;

import com.example.asm.model.Author;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface AuthorRepo extends JpaRepository<Author, Integer> {

    // Hiển thị danh sách chưa bị xóa mềm
    @Query(value = "SELECT * FROM Author WHERE statusdelete = 1",
            countQuery = "SELECT count(*) FROM Author WHERE statusdelete = 1",
            nativeQuery = true)
    Page<Author> findAllActive(Pageable pageable);

    // Loại 1: Tìm theo tên tác giả
    @Query(value = "SELECT * FROM Author WHERE name LIKE %?1% AND statusdelete = 1",
            countQuery = "SELECT count(*) FROM Author WHERE name LIKE %?1% AND statusdelete = 1",
            nativeQuery = true)
    Page<Author> searchByName(String name, Pageable pageable);

    // Loại 2: Tìm theo số giải thưởng tối thiểu
    @Query(value = "SELECT * FROM Author WHERE awardsCount BETWEEN ?1 AND ?2 AND statusdelete = 1",
            countQuery = "SELECT count(*) FROM Author WHERE awardsCount BETWEEN ?1 AND ?2 AND statusdelete = 1",
            nativeQuery = true)
    Page<Author> filterByAwardsRange(Integer min, Integer max, Pageable pageable);
}