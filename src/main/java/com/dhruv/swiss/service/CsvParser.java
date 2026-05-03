package com.dhruv.swiss.service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

import com.dhruv.swiss.model.Employee;

public class CsvParser {

  public List<Employee> parse(String filePath) throws IOException {

    final List<Employee> employees = new ArrayList<>();
    final List<String> lines = Files.readAllLines(Paths.get(filePath));

    for (int i = 1; i < lines.size(); i++) {
      final String[] parts = lines.get(i).split(",");

      if (parts.length < 4)
        continue;

      final int id = Integer.parseInt(parts[0].trim());
      final String firstName = parts[1].trim();
      final String lastName = parts[2].trim();
      final double salary = Double.parseDouble(parts[3].trim());

      Integer managerId = null;
      if (parts.length > 4 && !parts[4].trim().isEmpty()) {
        managerId = Integer.parseInt(parts[4].trim());
      }

      employees.add(new Employee(id, firstName, lastName, salary, managerId));
    }
    return employees;
  }
}
