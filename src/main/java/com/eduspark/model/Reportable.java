package com.eduspark.model;

/**
 * [OOP: Interface + default method]
 * Anything that can describe itself in a report implements this.
 */
public interface Reportable {
    String generateSummary();                       // abstract: each class decides

    default String reportTitle() {                  // default: shared behaviour
        return getClass().getSimpleName() + " Report";
    }
}
