package en.lab05.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import en.lab05.model.Department;


@Repository
public interface DepartmentRepository extends JpaRepository<Department, Integer> {
  
}
