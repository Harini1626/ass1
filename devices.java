package hariniassignment;

// Base class
class SmartDevice {
    public void operate() {
        System.out.println("Operating generic smart device...");
    }
}

// Subclass 1
class SmartPhone extends SmartDevice {
    @Override
    public void operate() {
        System.out.println("Making a call from SmartPhone.");
    }
}

// Subclass 2
class SmartWatch extends SmartDevice {
    @Override
    public void operate() {
        System.out.println("Tracking fitness with SmartWatch.");
    }
}

// Subclass 3
class SmartSpeaker extends SmartDevice {
    @Override
    public void operate() {
        System.out.println("Playing music on SmartSpeaker.");
    }
}

// Main class
public class devices {
    public static void main(String[] args) {
        // Array of SmartDevice references
        SmartDevice[] deviceList = {
            new SmartPhone(),
            new SmartWatch(),
            new SmartSpeaker()
        };

        // Polymorphic method calls
        for (SmartDevice device : deviceList) {
            device.operate(); // Calls the overridden method based on actual object type
        }
    }
}
