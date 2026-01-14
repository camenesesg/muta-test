package com.muta.test.repositories;

import com.muta.test.entities.license.License;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LicenseRepository extends JpaRepository<License, Long> {

}
