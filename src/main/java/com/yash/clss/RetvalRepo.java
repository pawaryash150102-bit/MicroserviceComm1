package com.yash.clss;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RetvalRepo extends JpaRepository<retvals, Integer> {

}
