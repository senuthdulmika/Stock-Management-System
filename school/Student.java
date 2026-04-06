class Student {
    int id;
    String name;
    private int age;

    public void setAge(int age) {
        if (age >= 0) {
            this.age = age;
        } else {
            System.out.println("Invalid-age");
        }
    }

    public int getAge() {
        return age;
    }
}
