package appliance;

import model.ApplianceType;
import model.MenuItem;

public class SauceDispenser implements IAppliance {

    @Override
    public boolean canProcess(MenuItem item) {
        return item.getApplianceType() == ApplianceType.SAUCE_DISPENSER;
    }

    @Override
    public void process(MenuItem item) {
    }

    @Override
    public String getApplianceName() { return "Sauce Dispenser"; }

    @Override
    public boolean supportsType(ApplianceType type) {
        return type == ApplianceType.SAUCE_DISPENSER;
    }
}
