public class Main {
    public static void main(String[] args) {
        System.out.println("Hello World");
        System.out.println("Hello Mentor");

        System.out.println("Задача№1");
        byte a = 127;
        System.out.println("Значение переменной a с типом byte равно " + a + " единиц.");
        short b = 32767;
        System.out.println("Значение переменной b с типом short равно " + b + " единиц.");
        int c = 2147483647;
        System.out.println("Значение переменной c с типом int равно " + c + " единиц.");
        long d = 9223372036854775807L;
        System.out.println("Значение переменной d с типом long равно " + d + " единиц.");
        float e = 0.0000001f;
        System.out.println("Значение переменной e с типом float равно " + e + " единиц.");
        double f = 0.0000000000000001;
        System.out.println("Значение переменной f с типом double равно " + f + " единиц.");

        System.out.println("Задача№2");
        float a1= 27.12f;
        long b2 = 987678965549L;
        float c2 = 2.786f;
        short d2 = 569;
        short e2 = -159;
        short f2 = 27897;
        byte g2 = 67;
        System.out.println("The task does not specify to output anything to the console.");

        System.out.println("Задача№3");
        byte LyudmilaPavlovna = 23;
        byte AnnaSergeevna = 27;
        byte EkaterinaAndreevna = 30;
        byte allStudents = (byte)(LyudmilaPavlovna+AnnaSergeevna+EkaterinaAndreevna);
        short paper = 480;
        byte sheetStudent = (byte)(paper/allStudents);
        System.out.println("На каждого ученика рассчитано " + sheetStudent + " листов бумаги.");

        System.out.println("Задача№4");
        byte minutes2 = 16;
        byte minutes = (byte)(minutes2/2);
        short minutes20 = (short)(minutes*20);
        System.out.println("За 20 минут машина произвела " + minutes20 + " штук бутылок.");
        short day = (short)(24*60);
        short day1 = (short)(day*minutes);
        System.out.println("За сутки машина произвела " + day1 + " штук бутылок.");
        int day3 = (int)(day1*3);
        System.out.println("За 3 дня машина произвела " + day3 + " штук бутылок.");
        System.out.println("За месяц!");
        int month28 = (int)(day1*28);
        System.out.println("Если в месяце 28 дней, то машина произведет " + month28 + " штук бутылок.");
        int month29 = (int)(day1*29);
        System.out.println("Если в месяце 29 дней, то машина произведет " + month29 + " штук бутылок.");
        int month30 = (int)(day1*30);
        System.out.println("Если в месяце 30 дней, то машина произведет " + month30 + " штук бутылок.");
        int month31 = (int)(day1*31);
        System.out.println("Если в месяце 31 дней, то машина произведет " + month31 + " штук бутылок.");

        System.out.println("Задача№5");
        byte wite = 2;
        byte brown = 4;
        byte allPot = 120;
        byte clas = (byte)(brown+wite);
        byte allClas = (byte)(allPot/clas);
        byte allWite = (byte)(allClas*wite);
        byte allBrown = (byte)(allClas*brown);
        System.out.println("В школе, где " + allClas +" классов, нужно " + allWite +" банок белой краски и " + allBrown +" банок коричневой краски.");

        System.out.println("Задача№6");
        byte banana = 80;
        byte milk = 105;
        byte ice = 100;
        byte egg = 70;
        short allBanana = (short)(banana*5);
        short allMilk = (short)(milk*2);
        short allIce = (short)(ice*2);
        short allEgg = (short)(egg*4);
        short coctailGram = (short)(allBanana+allMilk+allIce+allEgg);
        float coctailKg = (float)(coctailGram/1000f);
        System.out.println("Коктейль спортсмена весит " + coctailGram + " грамм.");
        System.out.println("Коктейль спортсмена весит " + coctailKg + " килограмм.");

        System.out.println("Задача№7");
        byte weightKg = 7;
        short weightGram = (short)(weightKg*1000);
        System.out.println("Переводим килограммы в граммы: " + weightKg + "кг=" +weightGram + "гр");
        short loseWeight250 = (short)(weightGram/250);
        System.out.println("Если спортсмен будет терять каждый день по 250 грамм, то потребуеться " + loseWeight250 + " дней.");
        short loseWeight500 = (short)(weightGram/500);
        System.out.println("А если спортсмен будет терять каждый день по 500 грамм, то потребуеться " + loseWeight500 + " дней.");

        System.out.println("Задача№8");
        int Masha = 67760;
        int salaryMasha = (int)(Masha*1.1);
        int differenceMasha = (int)((salaryMasha-Masha)*12);
        System.out.println("Маша теперь получает " + salaryMasha + " рублей. Годовой доход вырос на " + differenceMasha + " рублей!");
        int Denis = 83690;
        int salaryDenis = (int)(Denis*1.1);
        int differenceDenis = (int)((salaryDenis-Denis)*12);
        System.out.println("Денис теперь получает " + salaryDenis + " рублей. Годовой доход вырос на " + differenceDenis + " рублей!");
        int Kristina = 76230;
        int salaryKristina = (int)(Kristina*1.1);
        int differenceKristina = (int)((salaryKristina-Kristina)*12);
        System.out.println("Кристина теперь получает " + salaryKristina + " рублей. Годовой доход вырос на " + differenceKristina + " рублей!");
    }
}