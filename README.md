
Since the assignment had a four-hour window to identify bugs and propose improvements. I have focused on analyzing the existing code, finding bugs, and implementing meaningful enhancements. To make the application executable, I also added a REST controller with an endpoint (Post request - /tax/calculate).


Work done Within Four Hours

* Identified and fixed bugs in the existing code (including issues in the tax calculation logic and free vehicle list - BUSSES instead of Tractor as per the document).
* Several improvements
* Added a controller to expose the tax‑calculation API and make the code runnable.
* Wrote few Junit tests
* Added custom exceptions as part of the improvement for vehicle only.


Improvement points:
* We can add requestId in the request for better traceability (MDC Pattern)
*  We can add info/debug/error logs.
*  We can add more custom exception for Date fields (I have added only for vehicle as a improvement)
*  There are some deprecated code and can be removed. mentioned in CongestionTaxCalculatorService class with // DEEPAK comment
*  We can add logic for other cities as well. (as of now, it is missing)
*  We can add tests for controller and add more tests for service method with different scenarios.
*  We can add security on the endpoints.
*  We can add component tests to test end to end functionality. 

How to run the application:

* Extract the code
* Use command to run the application: `mvn spring-boot:run`
   * OR import the project in intelliJ or Eclipse and run the TaxCalculatorApplication.



CURL:
```
curl --location 'http://localhost:8080/tax/calculate' \
--header 'Content-Type: application/json' \
--data '{
  "vehicleType": "Emergency",
  "dates": [
    "2013-02-08 18:11:00"
  ]
}'
```


Sample Payload if you are using postman to call API.
```
 {
      "vehicleType": "Car",
    "dates": [
            "2013-02-08 18:11:00"
    ]
 }
```
```
 {
      "vehicleType": "Motorcycle",
    "dates": [
            "2013-02-08 18:11:00"
    ]
 }
```



# Screen shots
Screen shot:1
<img width="2131" height="839" alt="screenshot-2" src="https://github.com/user-attachments/assets/58c18060-6279-467e-a3a5-59fa125e445a" />
Screen shot:2
<img width="1920" height="842" alt="screenshot-3" src="https://github.com/user-attachments/assets/b3ee41a6-6439-4512-a231-d925f8535bff" />
Screen shot:3
<img width="2158" height="632" alt="screenshot-1" src="https://github.com/user-attachments/assets/471cffd2-9db6-4609-b5ed-4272915b97a3" />


