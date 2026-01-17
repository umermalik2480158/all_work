import java.util.*;

public class HashMap {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Map<Integer, String> studentMap = new java.util.HashMap<>();

        studentMap.put(101, "umer");
        studentMap.put(102, "rehan");
        studentMap.put(103, "malik");
        studentMap.put(104, "abdullah");
        System.out.println(studentMap);
        System.out.println(studentMap.get(102));
        studentMap.put(103, "talha");
        System.out.println(studentMap);
        System.out.println(studentMap.containsKey(101));
        System.out.println(studentMap.containsKey(110));
        studentMap.remove(104);
        System.out.println(studentMap);
        System.out.println(studentMap.size());
        System.out.println(studentMap.isEmpty());
        for (Integer id : studentMap.keySet()) {
            System.out.println(id + " -> " + studentMap.get(id));
        }
        for (String name : studentMap.values()) {
            System.out.println(name);
        }
        for (Map.Entry<Integer, String> entry : studentMap.entrySet()) {
            System.out.println(entry.getKey() + " => " + entry.getValue());
        }
        int[] numbers = {1, 2, 3, 1, 2, 1, 4, 3, 2};
        Map<Integer, Integer> frequencyMap = new java.util.HashMap<>();

        for (int num : numbers) {
            frequencyMap.put(num, frequencyMap.getOrDefault(num, 0) + 1);
        }

        System.out.println(frequencyMap);

        int rollNumber = scanner.nextInt();

        if (studentMap.containsKey(rollNumber)) {
            System.out.println(studentMap.get(rollNumber));
        } else {
            System.out.println("Not Found");
        }

        Iterator<Map.Entry<Integer, String>> iterator =
                studentMap.entrySet().iterator();

        while (iterator.hasNext()) {
            Map.Entry<Integer, String> entry = iterator.next();
            if (entry.getKey() > 102) {
                iterator.remove();
            }
        }

        System.out.println(studentMap);

        Map<String, Integer> marksMap = new java.util.HashMap<>();

        int subjectCount = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < subjectCount; i++) {
            String subjectName = scanner.nextLine();
            int score = scanner.nextInt();
            scanner.nextLine();
            marksMap.put(subjectName, score);
        }

        for (Map.Entry<String, Integer> entry : marksMap.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}
