package com.dhruv.swiss.service;

import com.dhruv.swiss.model.Employee;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class SalaryAnalyzerTest {

  private SalaryAnalyzer analyzer;

  @BeforeEach
  void setUp() {
    analyzer = new SalaryAnalyzer();
  }

  private Employee buildManager(int id, double salary, double... subSalaries) {
    final Employee manager = new Employee(id, "Manager", "Test", salary, null);
    int subId = 100;
    for (double s : subSalaries) {
      final Employee sub = new Employee(subId++, "Sub", "Test", s, id);
      manager.addSubordinate(sub);
    }
    return manager;
  }

  @Test
  void managerEarningLessThanMinimum_shouldBeFlaggedAsLow() {
    final Employee manager = buildManager(1, 55000, 50000, 50000);

    final List<String> result = analyzer.analyze(List.of(manager));

    assertEquals(1, result.size());
    assertTrue(result.get(0).startsWith("LOW"));
    assertTrue(result.get(0).contains("5000.00"));
  }

  @Test
  void managerEarningMoreThanMaximum_shouldBeFlaggedAsHigh() {
    final Employee manager = buildManager(1, 80000, 50000, 50000);

    final List<String> result = analyzer.analyze(List.of(manager));

    assertEquals(1, result.size());
    assertTrue(result.get(0).startsWith("HIGH"));
    assertTrue(result.get(0).contains("5000.00"));
  }

  @Test
  void managerEarningExactlyMinimum_shouldNotBeReported() {
    final Employee manager = buildManager(1, 60000, 50000, 50000);

    final List<String> result = analyzer.analyze(List.of(manager));

    assertTrue(result.isEmpty());
  }

  @Test
  void managerEarningExactlyMaximum_shouldNotBeReported() {
    final Employee manager = buildManager(1, 75000, 50000, 50000);

    final List<String> result = analyzer.analyze(List.of(manager));

    assertTrue(result.isEmpty());
  }

  @Test
  void managerWithNoSubordinates_shouldNotBeAnalyzed() {
    final Employee lone = new Employee(1, "Solo", "Person", 100000, null);

    final List<String> result = analyzer.analyze(List.of(lone));

    assertTrue(result.isEmpty());
  }

  @Test
  void multipleManagersWithMixedIssues_shouldReportAllIssues() {
    final Employee lowManager = buildManager(1, 55000, 50000, 50000);
    final Employee highManager = buildManager(2, 80000, 50000, 50000);
    final Employee okManager = buildManager(3, 65000, 50000, 50000);

    final List<String> result = analyzer.analyze(List.of(lowManager, highManager, okManager));

    assertEquals(2, result.size());
    assertTrue(result.stream().anyMatch(s -> s.startsWith("LOW")));
    assertTrue(result.stream().anyMatch(s -> s.startsWith("HIGH")));
  }

  @Test
  void salaryAnalysis_shouldIncludeManagerFullName() {
    final Employee manager = buildManager(1, 55000, 50000, 50000);

    final List<String> result = analyzer.analyze(List.of(manager));

    assertTrue(result.get(0).contains("Manager Test"));
  }
}