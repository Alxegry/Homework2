//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        {
//            Задача 1
            var dog = 8.0;
            var cat = 3.6;
            var paper = 763789;
            System.out.println(dog + "\n" + cat + "\n" + paper + "\n");

//            Задача 2
            dog = dog + 4;
            cat = cat + 4;
            paper = paper + 4;
            System.out.println(dog + "\n" + cat + "\n" + paper + "\n");

//            Задача 3
            dog = dog - 3.5;
            cat = cat -  1.6;
            paper = paper - 7639;
            System.out.println(dog + "\n" + cat + "\n" + paper + "\n");

//            Задача 4
            var friend = 19;
            System.out.println(friend);
            friend = friend + 2;
            System.out.println(friend);
            friend = friend / 7;
            System.out.println(friend + "\n");

//            Задача 5
            var frog = 3.5;
            System.out.println(frog);
            frog = frog * 10;
            System.out.println(frog);
            frog = frog / 3.5;
            System.out.println(frog);
            frog = frog + 4;
            System.out.println(frog + "\n");

//            Задача 6
            var boxer1 = 78.2;
            var boxer2 = 82.7;
            var totalWeight = boxer1 + boxer2;
            var weightDifference = boxer1 - boxer2;
            System.out.println("Общая масса: " + totalWeight + " кг" + "\nРазница веса: " + weightDifference + " кг\n");

//            Задача 7
            var remainderOfDivision = boxer2 % boxer1;
            System.out.println("Остаток от деления: " + remainderOfDivision + "\n");

//            Задача 8
//            1
            var totalTime = 640;
            var oneEmployeeTime = 8;
            var staff = totalTime / oneEmployeeTime;
            System.out.println("Всего работников в компании — " + staff + " человек");

//            2
            staff = staff + 94;
            var newTime = staff * 8;
            System.out.println("Если в компании работает " + staff + " человек, то всего "
                    + newTime + " часов работы может быть поделено между сотрудниками");
        }
    }
}