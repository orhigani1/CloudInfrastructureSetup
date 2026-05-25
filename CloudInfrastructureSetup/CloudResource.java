public abstract class CloudResource implements Monitorable {
    protected String resourceId;
    protected boolean isActive;

    public CloudResource(String resourceId) {
        this.resourceId = resourceId;
        this.isActive = false;
    }

    public void togglePower() {
        this.isActive = !this.isActive;
        System.out.println("Resource " + resourceId + " is now " + (isActive ? "ON" : "OFF"));
    }

    public abstract void allocateMemory(int gigabytes);
}
