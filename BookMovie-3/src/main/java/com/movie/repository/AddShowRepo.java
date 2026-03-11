package com.movie.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.movie.entity.AddShow;

public interface AddShowRepo extends JpaRepository<AddShow, Long> {

}
