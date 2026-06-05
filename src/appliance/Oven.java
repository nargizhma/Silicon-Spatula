package appliance;

import model.ApplianceType;
import model.MenuItem;

public class Oven implements IAppliance {

    @Override
    public boolean canProcess(MenuItem item) {
        return item.getApplianceType() == ApplianceType.OVEN;
    }

    @Override
    public void process(MenuItem item) {
        
    }

    @Override
    public String getApplianceName() { return "Oven"; }

    @Override
    public boolean supportsType(ApplianceType type) {
        return type == ApplianceType.OVEN;
    }
}