package appliance;

import model.ApplianceType;
import model.MenuItem;


 //DrinkDispenser – handles Cold Drink-type items 
 
public class DrinkDispenser implements IAppliance {

    @Override
    public boolean canProcess(MenuItem item) {
        return item.getApplianceType() == ApplianceType.DRINK_DISPENSER;
    }

    @Override
    public void process(MenuItem item) {
        // Dispense logic; timing handled by engine
    }

    @Override
    public String getApplianceName() { return "Drink Dispenser"; }

    @Override
    public boolean supportsType(ApplianceType type) {
        return type == ApplianceType.DRINK_DISPENSER;
    }
}
