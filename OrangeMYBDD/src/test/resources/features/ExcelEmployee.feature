Feature: eAdd Employeee
Scenario Outline: add employee using excel
Given Addd Employee page
When user enterr valid  firstname middlename lastname <row>
And clickk on submit buttonn
Then Employeeee should be added

Examples:
|row|
|0|
|1|