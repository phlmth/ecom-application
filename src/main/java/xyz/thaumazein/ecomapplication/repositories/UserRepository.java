package xyz.thaumazein.ecomapplication.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import xyz.thaumazein.ecomapplication.entities.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
}
