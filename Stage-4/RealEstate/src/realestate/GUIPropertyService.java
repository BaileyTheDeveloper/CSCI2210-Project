package realestate;

/**
 * Property operations available to the admin GUI.
 */
public interface GUIPropertyService {
    String addProperty(String address, String type);
    String updateProperty(String propertyId, String address, String type);
    String deleteProperty(String propertyId);
    String addUnit(String propertyId, String number, double rent, int bedrooms, int bathrooms);
    String updateUnitRent(String unitId, double rent);
    String deleteUnit(String unitId);
    String listProperties();
    String listOwners();
    String[] PROPERTY_COLUMNS = {"Property ID", "Address", "Type", "Owner", "Unit ID", "Unit #",
        "Rent", "Beds", "Baths", "Status"};
    String[] OWNER_COLUMNS = {"Owner ID", "Name", "Email", "Phone"};
    /** One row per unit (a property without units gets one row), matching PROPERTY_COLUMNS. */
    java.util.List<String[]> propertyRows();
    /** One row per owner, matching OWNER_COLUMNS. */
    java.util.List<String[]> ownerRows();
    String assignOwner(String propertyId, String ownerId);
}
