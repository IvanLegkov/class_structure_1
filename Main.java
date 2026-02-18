

public class Main {
    public static void main(String[] args) {
        System.out.println("Приветствуем вас в тестовом каталоге электронной библиотеки:");
        Book book1 = new Book("Я расту. Стихи", 1925, "Барто А.Л.", 80);
        Book book2 = new Book("Преступление и наказание", 1866, "Достоевский Ф.М.", 672);
        Book book3 = new Book("Капитанская дочка", 1836, "Пушкин А.С.", 352);
        Book book4 = new Book("Мертвые души", 1842, "Гоголь Н.В.", 352);
        Book book5 = new Book("Анна Каренина", 1877, "Толстой Л.Н.", 864);
        Book book6 = new Book("Недоросль", 1783, "Фонвизин Д.И.", 288);
        System.out.println();

        System.out.println("Блок проверок 'большая ли книга?':");
        System.out.println("   'Преступление и наказание': " + book2.isBig());
        System.out.println("   'Недоросль': " + book6.isBig());
        System.out.println();

        System.out.println("Блок проверок наличия в каталоге:");
        System.out.println("   'души': " + book4.matches("души"));
        System.out.println("   'жизнь': " + book4.matches("жизнь"));
        System.out.println("   'карЕнина': " + book5.matches("карЕнина"));
        System.out.println();

        System.out.println("Блок стоимости книг:");
        System.out.println("   'Я расту. Стихи' Агнии Барто: " + book1.estimatePrice() + " руб.");
        System.out.println("   'Капитанская дочка' Александра Пушкина: " + book3.estimatePrice() + " руб.");
    }
}
