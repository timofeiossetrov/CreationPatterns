package factorymethod;

import singleton.AuditLog;

public abstract class PeripheralMaker {

    protected abstract Peripheral create();

    public final Peripheral produce() {
        Peripheral peripheral = create();
        AuditLog.getInstance().record("Изготовлена периферия: " + peripheral.name());
        return peripheral;
    }
}
