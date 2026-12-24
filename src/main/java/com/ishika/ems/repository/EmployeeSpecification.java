package com.ishika.ems.repository;

import org.springframework.data.jpa.domain.Specification;

import com.ishika.ems.entity.Employee;

public class EmployeeSpecification {

	public static Specification<Employee> filterEmployees(
            String firstName,
            String department,
            Boolean active) {

        return (root, query, criteriaBuilder) -> {

            var predicates = criteriaBuilder.conjunction();

            if (firstName != null && !firstName.isBlank()) {
                predicates = criteriaBuilder.and(
                    predicates,
                    criteriaBuilder.like(
                        criteriaBuilder.lower(root.get("firstName")),
                        "%" + firstName.toLowerCase() + "%"
                    )
                );
            }

            if (department != null && !department.isBlank()) {
                predicates = criteriaBuilder.and(
                    predicates,
                    criteriaBuilder.equal(
                        criteriaBuilder.lower(root.get("department")),
                        department.toLowerCase()
                    )
                );
            }

            if (active != null) {
                predicates = criteriaBuilder.and(
                    predicates,
                    criteriaBuilder.equal(root.get("active"), active)
                );
            }

            return predicates;
        };
    }

}
