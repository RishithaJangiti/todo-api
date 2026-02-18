package com.api.repository;

import com.api.entity.Todo;

	
	import org.springframework.data.jpa.repository.JpaRepository;

	public interface TodoRepository extends JpaRepository<Todo, Integer> {
		
	}


