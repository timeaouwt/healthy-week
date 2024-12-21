package com.github.timeaouwt.javaproject.repository;

import com.github.timeaouwt.javaproject.domain.MenuTable;
import com.github.timeaouwt.javaproject.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface MenuRepository extends JpaRepository<MenuTable, Long> {
    List<MenuTable> findByUser(User user);
}
