
import java.util.Scanner;

public class BigMonster extends Monster {

    private String image = "\uD83D\uDC79";

    BigMonster(int sizeBoard) {
        super(sizeBoard);
    }

    @Override
    public String getImage() {
        return image;
    }

    @Override
    public void setImage(String image) {
        this.image = image;
    }

    @Override
    public boolean taskMonster(int difficultGame) {
        System.out.println("Разгадай загадку, чтобы победить монстра!");

        if (difficultGame == 1) {
            return easyRiddle();
        } else {
            return difficultRiddle(difficultGame);
        }
    }

    public boolean taskMonster() {
        return easyRiddle();
    }

    private boolean easyRiddle() {
        String riddle = "Что можно увидеть с закрытыми глазами?";
        String correctAnswer = "сон";
        String[] alternativeAnswers = {"мечту", "сновидение", "dream"};

        return askRiddle(riddle, correctAnswer, alternativeAnswers, "Простая загадка");
    }

    private boolean difficultRiddle(int difficulty) {
        switch (difficulty) {
            case 2:
                return askRiddle(
                        "Чем больше из меня берут, тем больше я становлюсь. Что я?",
                        "яма",
                        new String[]{"дыра", "котлован", "hole"},
                        "Загадка средней сложности"
                );
            case 3:
                return askRiddle(
                        "Я всегда голоден, я должен быть накормлен. Палец, который я касаюсь, скоро станет красным. Что я?",
                        "огонь",
                        new String[]{"пламя", "fire", "костер"},
                        "Сложная загадка"
                );
            default:
                return askRiddle(
                        "Что идет вверх и вниз, но не двигается с места?",
                        "лестница",
                        new String[]{"ступеньки", "stairs", "эскалатор"},
                        "Загадка высшей сложности"
                );
        }
    }

    private boolean askRiddle(String riddle, String correctAnswer, String[] alternativeAnswers, String difficultyLabel) {
        System.out.println("★ " + difficultyLabel + " ★");
        System.out.println(riddle);
        System.out.print("Твой ответ: ");

        // УБИРАЕМ try-with-resources и используем существующий Scanner
        Scanner sc = new Scanner(System.in);
        String userAnswer = sc.nextLine().toLowerCase().trim();

        // НЕ ЗАКРЫВАЕМ Scanner здесь!

        if (userAnswer.equals(correctAnswer.toLowerCase())) {
            System.out.println("✅ Верно! Ты разгадал загадку и победил монстра!");
            return true;
        }

        for (String altAnswer : alternativeAnswers) {
            if (userAnswer.equals(altAnswer.toLowerCase())) {
                System.out.println("✅ Верно! Ты разгадал загадку и победил монстра!");
                return true;
            }
        }

        System.out.println("❌ Неправильно! Правильный ответ: " + correctAnswer);
        System.out.println("Ты проиграл эту битву!");
        return false;
    }
}