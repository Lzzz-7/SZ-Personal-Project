import java.util.Map;

public abstract class HourlyTaskScheduleTest {

    /**
     * Invokes the appropriate {@code Map} constructor for the implementation
     * under test and returns the result.
     *
     * @return the new map
     * @ensures constructorTest = {}
     */
    protected abstract Map<String, String> constructorTest();

    /**
     * Invokes the appropriate {@code Map} constructor for the reference
     * implementation and returns the result.
     *
     * @return the new map
     * @ensures constructorRef = {}
     */
    protected abstract Map<String, String> constructorRef();

    /**
     *
     * Creates and returns a {@code Map<String, String>} of the implementation
     * under test type with the given entries.
     *
     * @param args
     *            the (key, value) pairs for the map
     * @return the constructed map
     * @requires <pre>
     * [args.length is even]  and
     * [the 'key' entries in args are unique]
     * </pre>
     * @ensures createFromArgsTest = [pairs in args]
     */
    private Map<String, String> createFromArgsTest(String... args) {
        assert args.length % 2 == 0 : "Violation of: args.length is even";
        Map<String, String> map = this.constructorTest();
        for (int i = 0; i < args.length; i += 2) {
            assert !map.hasKey(args[i]) : ""
                    + "Violation of: the 'key' entries in args are unique";
            map.add(args[i], args[i + 1]);
        }
        return map;
    }

    /**
     *
     * Creates and returns a {@code Map<String, String>} of the reference
     * implementation type with the given entries.
     *
     * @param args
     *            the (key, value) pairs for the map
     * @return the constructed map
     * @requires <pre>
     * [args.length is even]  and
     * [the 'key' entries in args are unique]
     * </pre>
     * @ensures createFromArgsRef = [pairs in args]
     */
    private Map<String, String> createFromArgsRef(String... args) {
        assert args.length % 2 == 0 : "Violation of: args.length is even";
        Map<String, String> map = this.constructorRef();
        for (int i = 0; i < args.length; i += 2) {
            assert !map.hasKey(args[i]) : ""
                    + "Violation of: the 'key' entries in args are unique";
            map.add(args[i], args[i + 1]);
        }
        return map;
    }

    @Test
    public void addTaskTest() {
        Map<String, Integer> testMap = this.constructorTest();
        Map<String, Integer> expMap = this.createFromArgsRef("homework", 13);
        testMap.add("homework", 13);
        assertEquals(expMap, testMap);
    }

    @Test
    public void ifAvailableTest() {
        Map<String, Integer> testMap = new createFromArgsTest("homework", 13,
                "exam", 13);
        boolean available = ifAvailable(13);
        assertEquals(false, available);
    }

    @Test
    public void printTaskTest() {
        Map<String, Integer> testMap = new createFromArgsTest("homework", 13,
                "exam", 13);
        String testOutput = testMap.printTasks();
        String expOutput = "Tasks at 13:00: homework, exam";
        assertEquals(expOutput, testOutput);
    }

    @Test
    public void printAllScheduledTasksTest() {
        Map<String, Integer> testMap = new createFromArgsTest("homework", 13,
                "exam", 14, "dinner", 18);
        String testOutput = testMap.printAllScheduledTasks();
        String expOutput = "Tasks at 13:00: homework." + "\n"
                + "Tasks at 14:00: exam." + "\n" + "Tasks at 18:00: dinner."
                + "\n";
        assertEquals(expOutput, testOutput);
    }

    public void removeTest() {
        Map<String, Integer> testMap = new createFromArgsTest("homework", 13,
                "exam", 13);
        Map<String, Integer> expMap = new createFromArgsTest("homework", 13);
        testMap.remove("exam");
        assertEquals(expMap, testMap);
    }
}
