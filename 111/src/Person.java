public class Person {


        private String name;

        private int age;

     public Person (String name) {
         this.name = name;
        }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void printnameandsecondname(String name, String secondname) {
        System.out.println("" + name);
        System.out.println("" + secondname);

    }
}

