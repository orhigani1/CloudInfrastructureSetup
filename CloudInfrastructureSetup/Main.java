public class Main {
    public static void main(String[] args) {
        // 1. Call DatacenterConfig.printSop()
        DatacenterConfig.printSop();

        // 2. Instantiate a ComputeNode and a DatabaseNode
        ComputeNode node1 = new ComputeNode("C-01", 16);
        DatabaseNode node2 = new DatabaseNode("D-01", 1000);

        // 3. Call togglePower() on both nodes
        System.out.println("\n--- Toggling Power ---");
        node1.togglePower();
        node2.togglePower();

        // 4. Call allocateMemory(32) on both nodes
        System.out.println("\n--- Allocating Memory ---");
        node1.allocateMemory(32);
        node2.allocateMemory(32);

        // 5. Print the results of generateHealthReport() for both
        System.out.println("\n--- Health Reports ---");
        System.out.println("ComputeNode (" + node1.resourceId + ") Health: " + node1.generateHealthReport());
        System.out.println("DatabaseNode (" + node2.resourceId + ") Health: " + node2.generateHealthReport());

        // Optional Challenge: Demonstration of Polymorphism
        System.out.println("\n--- Polymorphism Challenge (Array of CloudResource) ---");
        CloudResource[] resources = {
            new ComputeNode("C-02", 32),
            new DatabaseNode("D-02", 2000)
        };

        for (CloudResource resource : resources) {
            System.out.println("Testing resource: " + resource.resourceId + " (Uptime: " + resource.getUptime() + " hours)");
            resource.togglePower();
            resource.allocateMemory(64);
            System.out.println("Health Report: " + resource.generateHealthReport());
            System.out.println();
        }
    }
}
