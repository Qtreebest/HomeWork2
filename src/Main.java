public class Main {
    public static void main(String[] args) {
        System.out.println("Task 1");
        var dog = 8.0;
        System.out.println(dog);
        var cat = 3.6;
        System.out.println(cat);
        var paper = 763789;
        System.out.println(paper);


        System.out.println("Task 2");
        dog = dog + 4;
        System.out.println(dog);
        cat = cat + 4;
        System.out.println(cat);
        paper = paper + 4;
        System.out.println(paper);


        System.out.println("Task 3");
        dog = dog - 3.5;
        System.out.println(dog);
        cat = cat - 1.6;
        System.out.println(cat);
        paper = paper - 7639;
        System.out.println(paper);


        System.out.println("Task 4");
        var friend = 19;
        System.out.println(friend);
        friend = friend + 2;
        System.out.println(friend);
        friend = friend / 7;
        System.out.println(friend);


        System.out.println("Task 5");
        var frog = 3.5;
        System.out.println(frog);
        frog = frog * 10;
        System.out.println(frog);
        frog = frog / 3.5;
        System.out.println(frog);
        frog = frog + 4;
        System.out.println(frog);


        System.out.println("Task 6");
        var boxer1 = 78.2;
        var boxer2 = 82.7;
        var totalWeightBoxers = boxer1 + boxer2;
        System.out.println(totalWeightBoxers);
        var weightDifferenceBoxers = boxer2 - boxer1;
        System.out.println(weightDifferenceBoxers);


        System.out.println("Task 7");
        var remainingWeightBoxers = boxer2 % boxer1;
        System.out.println(remainingWeightBoxers);


        System.out.println("Task 8");
        var totalHours = 640;
        var workingHours = 8;
        var employees = totalHours / workingHours;
        System.out.println("Всего в компании - " + employees + " человек.");
        employees = employees + 94;
        var newComposition = employees * 8;
        System.out.println("Если в компани работает " + employees + " человек, то всего " + newComposition + " часов работы может быть поделено между сотрудниками.");
    }
}