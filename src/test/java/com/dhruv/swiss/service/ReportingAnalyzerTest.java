package com.dhruv.swiss.service;

import com.dhruv.swiss.model.Employee;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ReportingAnalyzerTest {

  private ReportingAnalyzer analyzer;

  @BeforeEach
  void setUp() {
    analyzer = new ReportingAnalyzer();
  }

  private Employee buildChain(int depth) {
    final Employee ceo = new Employee(1, "CEO", "Top", 100000, null);
    Employee current = ceo;
    for (int i = 2; i <= depth + 1; i++) {
      final Employee next = new Employee(i, "Level" + i, "Node", 50000, current.getId());
      next.setManager(current);
      current.addSubordinate(next);
      current = next;
    }
    return current;
  }

  @Test
  void employeeWithExactly4Managers_shouldNotBeReported() {
    final Employee deepEmployee = buildChain(4);

    final List<String> result = analyzer.analyze(List.of(deepEmployee));

    assertTrue(result.isEmpty());
  }

  @Test
  void employeeWithMoreThan4Managers_shouldBeReported() {
    final Employee deepEmployee = buildChain(5);

    final List<String> result = analyzer.analyze(List.of(deepEmployee));

    assertEquals(1, result.size());
    assertTrue(result.get(0).contains("1"));
  }

  @Test
  void employeeWithDirectReportToCeo_shouldNotBeReported() {
    final Employee ceo = new Employee(1, "John", "CEO", 100000, null);
    final Employee directReport = new Employee(2, "Alice", "Smith", 60000, 1);
    directReport.setManager(ceo);

    final List<String> result = analyzer.analyze(List.of(directReport));

    assertTrue(result.isEmpty());
  }

  @Test
  void deepEmployee_shouldReportCorrectExcessLevels() {
    final Employee deepEmployee = buildChain(7);

    final List<String> result = analyzer.analyze(List.of(deepEmployee));

    assertEquals(1, result.size());
    assertTrue(result.get(0).contains("3"));
  }

  @Test
  void ceoSelf_hasNoManagers_shouldNotBeReported() {
    final Employee ceo = new Employee(1, "John", "CEO", 100000, null);

    final List<String> result = analyzer.analyze(List.of(ceo));

    assertTrue(result.isEmpty());
  }
}