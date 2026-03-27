import java.util.function.Consumer;

// Класс HeavyBox
class HeavyBox {
    private int weight;

    public HeavyBox(int weight) {
        this.weight = weight;
    }

    public int getWeight() {
        return weight;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }
}

public class Task14 {
    public static void main(String[] args) {
        // Создаем ящик
        HeavyBox box = new HeavyBox(120);

        // Лямбда для отгрузки ящика
        Consumer<HeavyBox> unload = b ->
                System.out.println("Отгрузили ящик с весом " + b.getWeight());

        // Лямбда для отправки ящика
        Consumer<HeavyBox> send = b ->
                System.out.println("Отправляем ящик с весом " + b.getWeight());

        // Объединяем два действия: сначала отгрузить, потом отправить
        Consumer<HeavyBox> process = unload.andThen(send);

        // Выполняем оба действия
        System.out.println("Обработка ящика весом " + box.getWeight() + ":");
        process.accept(box);

        // Еще один ящик
        HeavyBox box2 = new HeavyBox(250);
        System.out.println("\nОбработка ящика весом " + box2.getWeight() + ":");
        process.accept(box2);
    }
}