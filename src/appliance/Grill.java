package appliance;

import model.ApplianceType;
import model.MenuItem;
    
 //Grill – processes all GRILL-type items
 
public class Grill implements IAppliance {

    @Override
    public boolean canProcess(MenuItem item) {
        return item.getApplianceType() == ApplianceType.GRILL;
    }

    @Override
    public void process(MenuItem item) {
        // Actual cooking is timed by RestaurantEngine; this confirms the action.
    }

    @Override
    public String getApplianceName() { return "Grill"; }

    @Override
    public boolean supportsType(ApplianceType type) {
        return type == ApplianceType.GRILL;
    }
}
