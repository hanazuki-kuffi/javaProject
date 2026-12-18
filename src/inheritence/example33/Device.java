package inheritence.example33;

public class Device {

    static void main(String[] args) {

//        getGreeting(DeviceType.ANDROID);
//        getGreeting(DeviceType.IOS);
//        getGreeting(DeviceType.WEB);

        for(DeviceType deviceType : DeviceType.values()) {
            System.out.println(getGreeting(deviceType));
        }

    }
    static String getGreeting(DeviceType type) {

        switch (type) {

            case ANDROID:
                return "Hello Android 🌸";
            case IOS:
                return "Hello IOS 🌸";
            case WEB:
                return "Hello WEB 🌸";
        }
        return "";
    }
}

enum DeviceType {
    ANDROID, IOS, WEB
}
