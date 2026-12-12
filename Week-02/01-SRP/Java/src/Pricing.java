public class Pricing {
    public int calculate(Course course, Student student) {
        int fee = course.fee;
        return "STUDENT".equals(student.plan) ? (int) (fee * 90L / 100) : fee;
    }
}