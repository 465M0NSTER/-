import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;
import java.util.UUID;

public class Main {
    private static boolean statusSystem = false;
    private static String userUuid = "";
    private static  Scanner scanner = new Scanner(System.in);
    private static  HashMap<String, String> logpass = new HashMap<>();
    private static  HashMap<String, String> logUuid = new HashMap<>();
    private static  HashMap<String, Wallet> uuidWallet = new HashMap<>();

    public static void main(String[] agrs) throws IOException {
        readBase();
        Authorization();
        System.out.println("Вход выполнен\n");
        while (true){
            showMainMenu();
            String input = scanner.nextLine().trim();
            if(input.equalsIgnoreCase("/exit")){
                writeBase();
                break;
            }
            processMainMenu(input);
            System.out.println("\n");
        }
    }
    public static void showMainMenu(){
        System.out.println("1 - Добавить транзакцию");
        System.out.println("2 - Добавить бюджет");
        System.out.println("3 - Выести общие доходы");
        System.out.println("4 - Выести общие расходы");
        System.out.println("5 - Выести доходы по категориям");
        System.out.println("6 - Выести расходы по категориям");
        System.out.println("7 - Бюджет по категориям");
        System.out.println("/exit - выход");
    }
    public static void processMainMenu(String input){
        int result;
        PrintStream printStream;
        switch (input){
            case "1":
                createTranzaction();
                break;
            case "2":
                createBudget();
                break;
            case "3":
                result = sumIncome();
                printStream = result != 0 ? System.out.printf("Общий доход: %d", result) : System.out.printf("Общий доход: %d", 0);
                break;
            case "4":
                result = sumExpenses();
                printStream = result != 0  ? System.out.printf("Общие расходы: %d", result) : System.out.printf("Общие расхоы: %d", 0);
                break;
            case "5":
                printCategoryIncome();
                break;
            case "6":
                printCategoryExpenses();
                break;
            case "7":
                printBudget();
                break;
            default:
                System.out.println("Ошибка!!!: Неправильно выбран номер");
        }
    }
    public static int sumIncome(){
        int result = 0;
        ArrayList<Tranzaction> tranzaction = uuidWallet.get(userUuid).tranzaction;
        for(Tranzaction item : tranzaction){
            if(item.type.contains("доход")){
                result += item.sum;
            }
        }
        return result;
    }
    public static int sumExpenses(){
        int result = 0;
        ArrayList<Tranzaction> tranzaction = uuidWallet.get(userUuid).tranzaction;
        for(Tranzaction item : tranzaction){
            if(item.type.contains("расход")){
                result -= item.sum;
            }
        }
        return result;
    }
    public static void printCategoryIncome(){
        ArrayList<Tranzaction> tranzaction = uuidWallet.get(userUuid).tranzaction;
        for(Tranzaction item : tranzaction){
            if(item.type.contains("доход")){
                System.out.printf("%s : %d\n", item.category, item.sum);
            }
        }
    }
    public static void printCategoryExpenses(){
        ArrayList<Tranzaction> tranzaction = uuidWallet.get(userUuid).tranzaction;
        for(Tranzaction item : tranzaction){
            if(item.type.contains("расход")){
                System.out.printf("%s : %d\n", item.category, item.sum);
            }
        }
    }

    public static String printCatrgory(String type){
        ArrayList<Tranzaction> tranzaction = uuidWallet.get(userUuid).tranzaction;
        ArrayList<String> listCategory = new ArrayList<>();
        listCategory.add("0 - добавить новую категорию");
        System.out.println("Выберите существующую категорию или добавьте новую: ");
        int i = 1;
        for(Tranzaction item : tranzaction){
            if(item.type.contains(type)){
                listCategory.add( i + " - " + item.category);
                i++;
            }
        }
        for(String item : listCategory){
            System.out.println(item);
        }
        String category = "";
        while (true) {
            boolean statusFind = false;
            String input = scanner.nextLine().trim();
            for(String item : listCategory){
                String numbers = item.substring(0, item.indexOf("-") - 1);
                if(input.equalsIgnoreCase("0")){
                    System.out.println("Внимание!!!: Название категории нельзя будет изменить");
                    System.out.print("Введите название категории: ");
                    input = scanner.nextLine().trim();
                    category = input;
                    statusFind = true;
                    break;
                }
                if(numbers.contains(input)){
                    statusFind = true;
                    break;
                }
            }
            if(!statusFind){
                System.out.println("Ошибка!!!: Неправильно выбрана категория");
            }else {
                break;
            }
        }
        return  category;
    }

    public static void createBudget(){
        String category;
        String input;
        int sum;
        System.out.println("Внимание!!!: Название категории нельзя будет изменить");
        System.out.print("Введите название категории: ");
        input = scanner.nextLine().trim();
        ArrayList<Budget> listBudget = uuidWallet.get(userUuid).budgets;
        for (Budget item : listBudget){
            if(item.category.equalsIgnoreCase(input)){
                System.out.println("Такая категория уже сущвествует");
                return;
            }
        }
        category = input;
        while (true) {
            System.out.print("Введите сумму: ");
            input = scanner.nextLine().trim();
            try {
                sum = Integer.parseInt(input);
                break;

            } catch (NumberFormatException e) {
                System.out.println("Ошибка!!!: Введино не число");
            }
        }
        uuidWallet.get(userUuid).budgets.add(new Budget(category, sum));
        System.out.println("Бюджет успешно создан");
    }
    public static void createTranzaction(){
        String type = "";
        String category;
        int sum;
        System.out.println("Введите выберите категорию: ");
        System.out.println("1 - доходы");
        System.out.println("2 - расходы");
        while (true) {
            String input = scanner.nextLine().trim();
            switch (input) {
                case "1":
                    type = type.concat("доход");
                    break;
                case "2":
                    type = type.concat("расход");
                    break;
                default:
                    System.out.println("Введите либо 1, либо 2");
                    System.out.println("1 - доходы");
                    System.out.println("2 - расходы");
            }
            break;
        }
        category = printCatrgory(type);
        while (true) {
            System.out.print("Введите сумму: ");
            String input = scanner.nextLine().trim();
            try {
                sum = Integer.parseInt(input);
                break;

            } catch (NumberFormatException e) {
                System.out.println("Ошибка!!!: Введино не число");
            }
        }
        ArrayList<Tranzaction> tranzaction = uuidWallet.get(userUuid).tranzaction;
        boolean create = false;
        for(Tranzaction item : tranzaction){
            if(item.type.contains(type)){
                if(item.category.contains(category)){
                    item.sum += sum;
                    create = true;
                    break;
                }
            }
        }
        if(create == false) {
            uuidWallet.get(userUuid).tranzaction.add(new Tranzaction(type, category, sum));
        }
        System.out.println("Транзакция успещно создана");
    }

    public static void printBudget(){
        ArrayList<Tranzaction> tranzactions = uuidWallet.get(userUuid).tranzaction;
        ArrayList<Budget> budgets = uuidWallet.get(userUuid).budgets;
        int balance = 0;
        for(Tranzaction item_1 : tranzactions){
            if(item_1.type.equalsIgnoreCase("расход")) {
                for (Budget item_2 : budgets) {
                    if (item_1.category.equalsIgnoreCase(item_2.category)) {
                        balance =  item_2.sum - item_1.sum;
                        System.out.printf("%s: %d, Оставшийся бюджет: %d", item_2.category, item_2.sum, balance);
                    }
                }
            }
        }

    }

    public static void Authorization(){
        boolean log = false;
        while(!statusSystem){
            System.out.println("1 - Вход в систему");
            System.out.println("2 - Регистрация");
            String input = scanner.nextLine().trim();
            switch (input){
                case "1":
                    logSystem();
                    break;
                case "2":
                    registration();
                    break;
                default:
                    System.out.println("Введите либо 1, либо 2");
            }
        }
    }
    public static void logSystem() {
        System.out.print("Введите логин: ");
        String input = scanner.nextLine().trim();
        String login = input;
        if(logpass.containsKey(input)){
            System.out.print("Введите пароль: ");
            input = scanner.nextLine().trim();
            if(logpass.get(login).contains(input)){
                statusSystem = true;
            }else {
                System.out.println("Пароль неверный");
                statusSystem = false;
            }
        }else {
            System.out.println("Такого логина не существует");
            statusSystem = false;
        }
    }
    public static void registration(){
        String login;
        String password;
        String uuid;
        System.out.print("Введите логин: ");
        String input = scanner.nextLine().trim();
        login = input;
        if(!logpass.containsKey(input)){
            while(true){
                System.out.print("Введите пароль(не меньше 5 символов): ");
                input = scanner.nextLine().trim();
                if(input.length() < 5){
                    System.out.println("Ошибка!!!: Пароль слишком маленький");
                    continue;
                }
                break;
            }
            password = input;
            uuid = UUID.randomUUID().toString();
            logpass.put(login, password);
            logUuid.put(login, uuid);
            uuidWallet.put(uuid, new Wallet(uuid));
            userUuid = uuid;
            statusSystem = true;
        }else {
            System.out.println("Такого логина уже существует");
            statusSystem = false;
        }
    }

    public static void readBase() throws IOException {
        File file = new File("C:/Users/bdani/Desktop/JSON.txt");
        if(!file.exists()) file.createNewFile();
        Scanner sc = new Scanner(file);
        while (sc.hasNextLine()){
            String line = sc.nextLine();
            String[] str = line.split(";");
            String login = find(str[0]);
            String password = find(str[1]);
            String uuid = find(str[2]);
            logpass.put(login,password);
            logUuid.put(login,uuid);
            uuidWallet.put(uuid, new Wallet(uuid));
        }
        sc.close();
    }
    public static void writeBase() throws IOException {
        File file = new File("C:/Users/bdani/Desktop/JSON.txt");
        if(!file.exists()) file.createNewFile();
        PrintWriter writer = new PrintWriter(new FileWriter(file, true));
        StringBuilder str = new StringBuilder();
        for(String key : logpass.keySet()){
            str.append("login{" + key + "};");
            str.append("password{" + logpass.get(key) + "};");
            str.append("uuid{" + logUuid.get(key) + "};");
            String line = str.toString();
            System.out.println(line);
            writer.write(line);
            writer.flush();
        }
    }

    private static String find(String subStr){
        int startIndex = subStr.indexOf("{") + 1;
        int endIndex = subStr.indexOf("}");
        return subStr.substring(startIndex, endIndex);
    }
}
