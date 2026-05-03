package com.dhruv.swiss.service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import com.dhruv.swiss.model.Employee;

public class SalaryAnalyzer {

  public List<String> analyze(Collection<Employee> employees) {
    final List<String> result = new ArrayList<>();

    for (Employee manager : employees) {
      final List<Employee> subs = manager.getSubordinates();
      if (subs.isEmpty())
        continue;

      final double avg = subs.stream().mapToDouble(Employee::getSalary).average().orElse(0);

      final double minAllowed = avg * 1.2;
      final double maxAllowed = avg * 1.5;

      if (manager.getSalary() < minAllowed) {
        result.add(String.format("LOW: %s earns %.2f less than required",
          manager.getFullName(),
          minAllowed - manager.getSalary()));
      } else if (manager.getSalary() > maxAllowed) {
        result.add(String.format("HIGH: %s earns %.2f more than allowed",
          manager.getFullName(),
          manager.getSalary() - maxAllowed));
      }
    }
    return result;
  }
}
