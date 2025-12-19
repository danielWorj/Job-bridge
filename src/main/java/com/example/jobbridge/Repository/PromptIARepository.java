package com.example.jobbridge.Repository;


import com.example.jobbridge.Entity.Prompt.PromptIA;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface PromptIARepository extends JpaRepository<PromptIA, Integer> {
    @Query(value = "UPDATE PromptIA p SET p.status=:state WHERE p.id=:id")
    void changeStatePrompt(@Param("id") Integer id, @Param("state") Boolean state);
}
