package br.com.liken.orderflow.singleton;

public final class SystemConfiguration {
    private static final SystemConfiguration INSTANCE = new SystemConfiguration();

    private final String applicationName;

    private SystemConfiguration() {
        applicationName = "OrderFlow";
    }

    public static SystemConfiguration getInstance() {
        return INSTANCE;
    }

    public String applicationName() {
        return applicationName;
    }
}
