public class Main {
    public static void main(String[] args) {
//Todos todos = new Todos()
//        .addPrimary("bla-bla")
//                .addPrimary("bla-bla-bla")
//                .addPrimary("bla")
//                .addSecondary("tu-tu-tu")
//                .addPrimary("bla-la-la");


        for (int r : new Randoms(90, 100)) {
            System.out.println("Случайное число: " + r);
            if (r == 100) {
                System.out.println("Выпало число 100, давайте на этом закончим");
                break;
            }
        }

    }
}