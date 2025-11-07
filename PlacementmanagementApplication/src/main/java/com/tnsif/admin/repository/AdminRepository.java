package com.tnsif.admin.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.tnsif.admin.entity.Admin;

public interface AdminRepository extends JpaRepository<Admin, Integer> {

}
