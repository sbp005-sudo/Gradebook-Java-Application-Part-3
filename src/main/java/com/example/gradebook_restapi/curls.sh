curl -X POST http://localhost:8080/addStudent \
  -H "Content-Type: application/json" \
  -d '{"firstName":"John","lastName":"Doe","studentId":"STU123"}'

curl -X POST http://localhost:8080/addCourse \
  -H "Content-Type: application/json" \
  -d '{"courseCode":"CS101","title":"Introduction to Computer Science","creditHours":3}'

curl -X POST http://localhost:8080/addCourse \
  -H "Content-Type: application/json" \
  -d '{"courseCode":"MATH201","title":"Calculus I","creditHours":4}'

curl -X POST "http://localhost:8080/enrollStudentv2?studentId=STU123&courseCode=CS101"

curl -X POST "http://localhost:8080/enrollStudentv2?studentId=STU123&courseCode=MATH201"

curl -X POST "http://localhost:8080/assignGrade?studentId=STU123&courseCode=CS101&grade=3.5"
curl -X POST "http://localhost:8080/assignGrade?studentId=STU123&courseCode=MATH201&grade=4.0"

curl -X GET "http://localhost:8080/totalCreditHoursv2?studentId=STU123"

curl -X GET "http://localhost:8080/calculateGPA?studentId=STU123"
