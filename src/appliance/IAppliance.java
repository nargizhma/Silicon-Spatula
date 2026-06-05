package appliance;

import model.ApplianceType;
import model.MenuItem;
public interface IAppliance {
    boolean canProcess(MenuItem item);
    void process(MenuItem item); 
    String getApplianceName();

    //returns true if this appliance can process the given appliance type
    boolean supportsType(ApplianceType type);
}
