package com.dhruv.swiss.service;

import com.dhruv.swiss.model.Employee;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Paths;
import java.util.List;
import java.util.Objects;

import static org.junit.jupiter.api.Assertions.*;

public class CsvParserTest {

  private final CsvParser parser = new CsvParser();

  private String getTestFilePath(String filename) throws URISyntaxException {
    return Paths.get(Objects.requireNonNull(getClass().getClassLoader().getResource(filename)).toURI()).toString();
  }

  @Test
  void parse_shouldReadCorrectNumberOfEmployees() throws IOException, URISyntaxException {
    List<Employee> employees = parser.parse(getTestFilePath("test-employees.csv"));

    assertEquals(3, employees.size());
  }

  @Test
  void parse_shouldCorrectlyReadEmployeeFields() throws IOException, URISyntaxException {
    List<Employee> employees = parser.parse(getTestFilePath("test-employees.csv"));
    Employee ceo = employees.get(0);

    assertEquals(1, ceo.getId());
    assertEquals("John", ceo.getFirstName());
    assertEquals("CEO", ceo.getLastName());
    assertEquals(100000, ceo.getSalary());
    assertNull(ceo.getManagerId());
  }

  @Test
  void parse_shouldReadManagerIdForNonCeoEmployees() throws IOException, URISyntaxException {
    List<Employee> employees = parser.parse(getTestFilePath("test-employees.csv"));
    Employee alice = employees.get(1);

    assertEquals(Integer.valueOf(1), alice.getManagerId());
  }

  @Test
  void parse_shouldSkipHeaderRow() throws IOException, URISyntaxException {
    List<Employee> employees = parser.parse(getTestFilePath("test-employees.csv"));

    assertDoesNotThrow(() -> employees.get(0).getId());
    assertNotEquals("Id", employees.get(0).getFirstName());
  }
}