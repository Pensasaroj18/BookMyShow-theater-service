
package com.alpha.theaterservice.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.alpha.theaterservice.entity.Theater;

public interface TheaterRepository extends JpaRepository<Theater, Integer> {

    Optional<Theater> findByContactNumber(long contactNumber);

	List<Theater> findByCityIgnoreCase(String trim);

}
