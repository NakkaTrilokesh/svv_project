Feature: Compare Releases

  Scenario: Compare two builds
    Given User opens comparator
    When User enters release results
    Then System should display regression report