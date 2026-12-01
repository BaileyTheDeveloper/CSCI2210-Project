package realestate;

/**
 * Property operations available to the admin GUI.
 */
public interface GuiPropertyService {
    String addProperty(String address, String type);
    String updateProperty(String propertyId, String address, String type);
    String deleteProperty(String propertyId);
    String addUnit(String propertyId, String number, double rent, int bedrooms, int bathrooms);
    String updateUnitRent(String unitId, double rent);
    String deleteUnit(String unitId);
    String listProperties();
    String listOwners();
    String assignOwner(String propertyId, String ownerId);
}
