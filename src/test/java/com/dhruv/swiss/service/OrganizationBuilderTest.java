package com.dhruv.swiss.service;

import com.dhruv.swiss.model.Employee;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class OrganizationBuilderTest {

  private final OrganizationBuilder builder = new OrganizationBuilder();

  @Test
  void build_shouldLinkSubordinatesToTheirManager() {
    final Employee ceo = new Employee(1, "John", "CEO", 100000, null);
    final Employee emp = new Employee(2, "Alice", "Smith", 60000, 1);

    final Map<Integer, Employee> org = builder.build(List.of(ceo, emp));

    assertEquals(1, org.get(1).getSubordinates().size());
    assertEquals("Alice", org.get(1).getSubordinates().get(0).getFirstName());
  }

  @Test
  void build_shouldSetManagerReferenceOnEmployee() {
    final Employee ceo = new Employee(1, "John", "CEO", 100000, null);
    final Employee emp = new Employee(2, "Alice", "Smith", 60000, 1);

    final Map<Integer, Employee> org = builder.build(List.of(ceo, emp));

    assertNotNull(org.get(2).getManager());
    assertEquals(1, org.get(2).getManager().getId());
  }

  @Test
  void build_ceoShouldHaveNoManager() {
    final Employee ceo = new Employee(1, "John", "CEO", 100000, null);

    final Map<Integer, Employee> org = builder.build(List.of(ceo));

    assertNull(org.get(1).getManager());
  }

  @Test
  void build_shouldReturnMapIndexedById() {
    final Employee ceo = new Employee(1, "John", "CEO", 100000, null);
    final Employee emp = new Employee(2, "Alice", "Smith", 60000, 1);

    final Map<Integer, Employee> org = builder.build(List.of(ceo, emp));

    assertEquals(2, org.size());
    assertTrue(org.containsKey(1));
    assertTrue(org.containsKey(2));
  }
}