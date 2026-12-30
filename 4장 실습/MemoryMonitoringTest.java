import java.util.*;

/**
 * java -XX:+UseSerialGC -Xms100m -Xmx100m MemoryMonitoringTest
 */
public class MemoryMonitoringTest {
    static class OOMObject {
        public byte[] placeholder = new byte[64 * 1024];
    }

    public static void fillHeap(int num) throws InterruptedException {
        List<OOMObject> list = new ArrayList<OOMObject>();
        for (int i = 0; i < num; i++) {
            Thread.sleep(50);
            list.add(new OOMObject());
        }
        System.gc();
    }

    public static void main(String[] args) throws Exception {
        fillHeap(1000);
        while (true) {
            System.out.println("대기 시작");
            Thread.sleep(1000);
        }
    }
}