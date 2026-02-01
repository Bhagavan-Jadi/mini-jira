package com.jadi.mini_jira.repository;

import com.jadi.mini_jira.entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import javax.swing.text.html.Option;
import java.util.Optional;

@Repository
public interface ProjectRepository extends JpaRepository<Project,Long> {

    Optional<Project> findByName(String name);

    boolean existsByName(String name);

    @Query("""
        SELECT p FROM Project p 
        JOIN p.members m WHERE p.id =:projectId AND m.username =:username
""")
    Optional<Project> findByIdAndMemberUsername(Long projectId,String username);
}
