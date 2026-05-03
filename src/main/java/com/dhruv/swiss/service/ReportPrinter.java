package com.dhruv.swiss.service;

import java.util.List;

public class ReportPrinter {

  public void print(String title, List<String> lines) {
    System.out.println("\n=== " + title + " ===");
    if (lines.isEmpty()) {
      System.out.println("No issues found.");
      return;
    }
    lines.forEach(System.out::println);
  }
}
