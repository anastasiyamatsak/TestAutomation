public class main {
    static void main(String[] args) {

transport bmw = new transport();
bmw.speed = 250;
bmw.color = "black";
bmw.coordinate = new byte[] {0, 0, 0};


transport lexus = new transport();
lexus.speed = 180;
lexus.color = "black";
lexus.coordinate = new byte[] {1, 2, 3};

        System.out.println("Speed BMW is " + bmw.speed);
        System.out.println("Speed Lexus is " + lexus.speed);


    }
}
