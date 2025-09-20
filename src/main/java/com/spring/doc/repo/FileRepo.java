package com.spring.doc.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.spring.doc.entity.File;

@Repository
public interface FileRepo extends JpaRepository<File, Long> {

}
