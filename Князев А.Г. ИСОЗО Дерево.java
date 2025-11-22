import java.util.ArrayList;
import java.util.List;

public class SimpleTree {

    // Класс для узла дерева
    static class Node {
        String name;           // Имя/значение узла
        List<Node> children;   // Список детей (может быть сколько угодно)

        // Конструктор: создаём узел и пустой список детей
        Node(String name) {
            this.name = name;
            this.children = new ArrayList<>();
        }

        // Метод, чтобы добавить ребёнка
        void addChild(Node child) {
            children.add(child);
        }
    }

    private Node root;  // Корень дерева (сначала null)

    /**
     * Создаём корень дерева.
     */
    public void createRoot(String name) {
        root = new Node(name);
    }

    /**
     * Ищем узел по имени (простой поиск в глубину).
     * Возвращает null, если не нашли.
     */
    private Node findNode(Node current, String name) {
        if (current.name.equals(name)) {
            return current;
        }
        
        for (Node child : current.children) {
            Node found = findNode(child, name);
            if (found != null) {
                return found;
            }
        }
        return null;
    }

    /**
     * Добавляем ребёнка к указанному родителю.
     * @return true, если добавили; false, если родителя не нашли
     */
    public boolean addChildTo(String parentName, String childName) {
        if (root == null) return false;

        Node parent = findNode(root, parentName);
        if (parent == null) return false;

        parent.addChild(new Node(childName));
        return true;
    }

    /**
     * Выводим всё дерево (с отступами для уровней).
     */
    public void print() {
        if (root == null) {
            System.out.println("Дерево пустое");
            return;
        }
        printNode(root, 0);  // Начинаем с корня, уровень 0
    }

    /**
     * Рекурсивно выводим узел и всех его детей.
     * level — номер уровня (для отступов)
     */
    private void printNode(Node node, int level) {
        // Выводим имя с отступами (чем глубже, тем больше пробелов)
        System.out.println("  ".repeat(level) + node.name);

        // Для каждого ребёнка — выводим его поддерево (на уровень глубже)
        for (Node child : node.children) {
            printNode(child, level + 1);
        }
    }

    /**
     * Точка входа — тут пробуем дерево в деле.
     */
    public static void main(String[] args) {
        SimpleTree tree = new SimpleTree();

        // 1. Создаём корень
        tree.createRoot("Директор");

        // 2. Добавляем прямых подчинённых директора
        tree.addChildTo("Директор", "Бухгатер");
        tree.addChildTo("Директор", "Менеджер по продажам");
        tree.addChildTo("Директор", "IT-специалист");

        // 3. Добавляем подчинённых второго уровня
        tree.addChildTo("Бухгатер", "Помощник бухгалтера");
        tree.addChildTo("Менеджер по продажам", "Продавец 1");
        tree.addChildTo("Менеджер по продажам", "Продавец 2");
        tree.addChildTo("IT-специалист", "Веб-разработчик");
        tree.addChildTo("IT-специалист", "Системный администратор");

        // 4. Выводим всю структуру
        System.out.println("Организационная структура:");
        tree.print();

        // 5. Попробуем добавить куда-то ещё
        boolean success = tree.addChildTo("Продавец 1", "Стажёр");
        if (success) {
            System.out.println("\nДобавили стажёра к Продавцу 1");
            tree.print();
        } else {
            System.out.println("Не удалось добавить стажёра (родитель не найден)");
        }
    }
}
