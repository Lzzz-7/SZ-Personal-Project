import java.util.Map;

public class ScheduleTest extends HourlyTaskScheduleTest {
    @Override
    protected final Map<String, String> constructorTest() {
        return new Map4<String, String>();
    }

    @Override
    protected final Map<String, String> constructorRef() {
        return new Map1L<String, String>();
    }
}
