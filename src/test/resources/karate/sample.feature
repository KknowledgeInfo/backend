Feature: Sample API

  Scenario: GET samples should return 200
    Given url 'http://localhost:8080/api/sample'
    When method get
    Then status 200

