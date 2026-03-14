
class Student:

    def __init__(self, name, grade, age):
        self.name = name
        self.grade = grade
        self.age = age

    def display(self):
        print(self.name, self.grade, self.age)


class School(Student):

    def school_student_display(self):
        print("School Student:", self.name, self.grade, self.age)


if __name__ == "__main__":
    s = School("Rahul", "A", 16)
    s.school_student_display()
