package com.deloitte.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import com.deloitte.entity.Issue;

@Repository
public interface IssueRepository extends JpaRepository<Issue, Integer>{

	List<Issue> findByAssignee(Integer assignee);
	List<Issue> findByProject(Integer projectId);
}
