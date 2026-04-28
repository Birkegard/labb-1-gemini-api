package se.iths.christoffer.labb1geminiapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import se.iths.christoffer.labb1geminiapi.model.QAndA;

@Repository
public interface QAndARepository extends JpaRepository<QAndA, Long> {
}
