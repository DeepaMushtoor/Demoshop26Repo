Feature: Add Employee

Background:
Given user should be present in AddEmployee page
@smoke @regression
Scenario: when user enter valid firstname middlename lastnameand click on submit employee should added successfully


When user enter valid firstname middlename lastname
And click on submit button
Then Employee should be added successfully

@functional
Scenario Outline: add Multiple Employees
Given user should be present in AddEmployee page
When user enter valid "<firstname>"  "<middlename>" "<lastname>"
And click on submit button
Then Employee should be added successfully

Examples:
|firstname|middlename|lastname|
|xyz      |xyz12     |xyz123  |