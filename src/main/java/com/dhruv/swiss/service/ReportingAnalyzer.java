package com.dhruv.swiss.service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import com.dhruv.swiss.model.Employee;

public class ReportingAnalyzer {

  private static final int MAX_DEPTH = 4;

  public List<String> analyze(Collection<Employee> employees) {
    final List<String> result = new ArrayList<>();

    for (Employee e : employees) {
      int depth = getDepth(e);
      if (depth > MAX_DEPTH) {
        result.add(String.format("DEPTH: %s exceeds by %d levels", e.getFullName(), depth - MAX_DEPTH));
      }
    }
    return result;
  }

  private int getDepth(Employee e) {
    int depth = 0;
    Employee current = e.getManager();
    while (current != null) {
      depth++;
      current = current.getManager();
    }
    return depth;
  }
}
