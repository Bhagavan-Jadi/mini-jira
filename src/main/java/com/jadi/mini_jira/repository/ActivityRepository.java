package com.jadi.mini_jira.repository;

import com.jadi.mini_jira.entity.ActivityLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ActivityRepository extends JpaRepository<ActivityLog,Long> {

    List<ActivityLog> findByEntityTypeAndEntityIdOrderByActionDesc(String entityType,
                                                                   Long entityId);

}
