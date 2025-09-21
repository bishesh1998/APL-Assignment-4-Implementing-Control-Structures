import java.util.*;

public class ScheduleManager {
    static final String[] DAYS = {"Monday","Tuesday","Wednesday","Thursday","Friday","Saturday","Sunday"};
    static final String[] SHIFTS = {"morning","afternoon","evening"};

    static Map<String, Map<String, List<String>>> schedule = new HashMap<>();
    static Map<String, Integer> workCount = new HashMap<>();
    static Random rand = new Random();

    public static void main(String[] args) {
        // Initialize schedule
        for (String day : DAYS) {
            Map<String, List<String>> shiftMap = new HashMap<>();
            for (String shift : SHIFTS) {
                shiftMap.put(shift, new ArrayList<>());
            }
            schedule.put(day, shiftMap);
        }

        // Add employees
        addEmployee("Alice", Arrays.asList("morning","morning","morning","morning","morning","morning","morning"));
        addEmployee("Bob", Arrays.asList("afternoon","afternoon","afternoon","afternoon","afternoon","afternoon","afternoon"));
        addEmployee("Charlie", Arrays.asList("evening","evening","evening","evening","evening","evening","evening"));
        addEmployee("Dana", Arrays.asList("morning","morning","morning","morning","morning","morning","morning"));

        enforceRules();
        assignRandomIfNeeded();
        printSchedule();
    }

    static void addEmployee(String name, List<String> preferences) {
        workCount.put(name, 0);
        for (int i = 0; i < DAYS.length; i++) {
            schedule.get(DAYS[i]).get(preferences.get(i)).add(name);
        }
    }

    static void enforceRules() {
        for (String day : DAYS) {
            Set<String> assignedToday = new HashSet<>();
            for (String shift : SHIFTS) {
                List<String> employees = schedule.get(day).get(shift);
                Iterator<String> it = employees.iterator();
                while (it.hasNext()) {
                    String emp = it.next();
                    if (assignedToday.contains(emp) || workCount.get(emp) >= 5) {
                        it.remove();
                    } else {
                        assignedToday.add(emp);
                        workCount.put(emp, workCount.get(emp) + 1);
                    }
                }
            }
        }
    }

    static void assignRandomIfNeeded() {
        for (String day : DAYS) {
            for (String shift : SHIFTS) {
                List<String> employees = schedule.get(day).get(shift);
                while (employees.size() < 2) {
                    List<String> available = new ArrayList<>();
                    for (String emp : workCount.keySet()) {
                        if (workCount.get(emp) < 5 && !employees.contains(emp)) {
                            available.add(emp);
                        }
                    }
                    if (available.isEmpty()) break;
                    String chosen = available.get(rand.nextInt(available.size()));
                    employees.add(chosen);
                    workCount.put(chosen, workCount.get(chosen) + 1);
                }
            }
        }
    }

    static void printSchedule() {
        System.out.println("\nFINAL WEEKLY SCHEDULE");
        System.out.println("==============================");
        for (String day : DAYS) {
            System.out.println(day + ":");
            for (String shift : SHIFTS) {
                List<String> employees = schedule.get(day).get(shift);
                System.out.println("  " + shift.substring(0,1).toUpperCase() + shift.substring(1) + ": " +
                        (employees.isEmpty() ? "No one" : String.join(", ", employees)));
            }
            System.out.println("------------------------------");
        }
    }
}
