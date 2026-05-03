package com.dhruv.swiss;

import java.util.List;
import java.util.Map;

import com.dhruv.swiss.model.Employee;
import com.dhruv.swiss.service.CsvParser;
import com.dhruv.swiss.service.OrganizationBuilder;
import com.dhruv.swiss.service.ReportPrinter;
import com.dhruv.swiss.service.ReportingAnalyzer;
import com.dhruv.swiss.service.SalaryAnalyzer;

public class SwissReApp {

  public static void main(String[] args) {
    if (args.length < 1) {
      System.out.println("Usage: java -jar swissRe.jar <path-to-csv-file>");
      return;
    }
    final String filePath = args[0];
    try {
      final CsvParser parser = new CsvParser();
      final List<Employee> employees = parser.parse(filePath);

      final OrganizationBuilder builder = new OrganizationBuilder();
      final Map<Integer, Employee> org = builder.build(employees);

      final SalaryAnalyzer salaryAnalyzer = new SalaryAnalyzer();
      final ReportingAnalyzer reportingAnalyzer = new ReportingAnalyzer();
      final ReportPrinter printer = new ReportPrinter();

      printer.print("Salary Issues", salaryAnalyzer.analyze(org.values()));
      printer.print("Reporting Issues", reportingAnalyzer.analyze(org.values()));

    } catch (Exception e) {
      System.out.println("Error: " + e.getMessage());
    }
  }
}
