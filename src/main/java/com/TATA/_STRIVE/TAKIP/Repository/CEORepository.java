package com.TATA._STRIVE.TAKIP.Repository;

import com.TATA._STRIVE.TAKIP.Entity.CEO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CEORepository extends JpaRepository<CEO,Integer> {
}
