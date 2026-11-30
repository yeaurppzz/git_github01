"""
STUDENT'S FINAL GRADE CALCULATOR ACT 01
"""

print("STUDENT FINAL GRADE CALCULATOR")

student_name = input("Enter student name: ")
prelim = float(input("Enter Prelim grade: "))
midterm = float(input("Enter Midterm grade: "))
final = float(input("Enter Final grade: "))
final_grade = (prelim + midterm + final) / 3

if final_grade >= 75:
    remark = "PASSED"
else:
    remark = "FAILED"

print("\n--- RESULT ---")
print("Student Name:", student_name) 
print("Final Grade:", f"{final_grade:.2f}")
print("Remark:", remark)