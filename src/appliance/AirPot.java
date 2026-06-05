package appliance;

import model.ApplianceType;
import model.MenuItem;


 //AirPot – handles HotDrink-type items
 
public class AirPot implements IAppliance {

    @Override
    public boolean canProcess(MenuItem item) {
        return item.getApplianceType() == ApplianceType.AIRPOT;
    }

    @Override
    public void process(MenuItem item) {
        // Timing handled by engine
    }

    @Override
    public String getApplianceName() { return "AirPot"; }

    @Override
    public boolean supportsType(ApplianceType type) {
        return type == ApplianceType.AIRPOT;
    }
}
