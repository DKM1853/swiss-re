package com.dhruv.swiss.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.dhruv.swiss.model.Employee;

public class OrganizationBuilder {

  public Map<Integer, Employee> build(List<Employee> employees) {
    final Map<Integer, Employee> map = new HashMap<>();
    for (Employee e : employees) {
      map.put(e.getId(), e);
    }

    for (Employee e : employees) {
      if (e.getManagerId() != null) {
        final Employee manager = map.get(e.getManagerId());
        if (manager != null) {
          e.setManager(manager);
          manager.addSubordinate(e);
        }
      }
    }
    return map;
  }
}
