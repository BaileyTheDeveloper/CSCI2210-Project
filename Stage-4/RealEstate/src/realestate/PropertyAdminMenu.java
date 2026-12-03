package realestate;

import java.util.List;
import java.util.Scanner;

/**
 * Lets an admin add, update, list, and remove properties and units, as well as assign properties to owners.
 */
public class PropertyAdminMenu implements Menu, GUIPropertyService {
    private final Scanner scanner;
    private final PropertyManager propertyManager;
    private final UserManager userManager;

    public PropertyAdminMenu(Scanner scanner, PropertyManager propertyManager, UserManager userManager) {
        this.scanner = scanner;
        this.propertyManager = propertyManager;
        this.userManager = userManager;
    }

    @Override
    public Scanner getScanner() {
        return scanner;
    }

    @Override
    public void displayOptions() {
        System.out.println("\nProperty Management:");
        System.out.println("1. Add property");
        System.out.println("2. Update property address/type");
        System.out.println("3. Delete property");
        System.out.println("4. Add unit to a property");
        System.out.println("5. Update unit rent");
        System.out.println("6. Delete unit from a property");
        System.out.println("7. List properties and units");
        System.out.println("8. Assign property to an owner");
        System.out.println("0. Back");
        System.out.print("Select an option: ");
    }

    @Override
    public void processOption(int option) {
        try {
            switch (option) {
                case 1:
                    addProperty();
                    break;
                case 2:
                    updateProperty();
                    break;
                case 3:
                    deleteProperty();
                    break;
                case 4:
                    addUnit();
                    break;
                case 5:
                    updateUnitRent();
                    break;
                case 6:
                    deleteUnit();
                    break;
                case 7:
                    System.out.print(listProperties());
                    break;
                case 8:
                    assignOwner();
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        } catch (IllegalArgumentException ex) {
            System.out.println(ex.getMessage());
        }
    }

    private void addProperty() {
        String address = prompt("Address");
        String type = prompt("Dwelling type (e.g. Apartment, House)");
        System.out.println(addProperty(address, type));
    }

    private void updateProperty() {
        String propertyId = prompt("Property ID to update");
        Property property = propertyManager.findProperty(propertyId);
        if (property == null) {
            System.out.println("Property not found.");
            return;
        }
        String newAddress = prompt("New Address (leave blank to keep current: " + property.getAddress() + ")");
        System.out.println(updateProperty(propertyId, newAddress, ""));
    }

    private void deleteProperty() {
        String propertyId = prompt("Property ID to delete");
        System.out.println(deleteProperty(propertyId));
    }

    private void addUnit() {
        String propertyId = prompt("Property ID");
        if (propertyManager.findProperty(propertyId) == null) {
            System.out.println("Property not found.");
            return;
        }
        String unitNumber = prompt("Unit number");
        double rent = promptDouble("Monthly rent");
        int bedrooms = promptInt("Bedrooms");
        int bathrooms = promptInt("Bathrooms");
        System.out.println(addUnit(propertyId, unitNumber, rent, bedrooms, bathrooms));
    }

    private void updateUnitRent() {
        String unitId = prompt("Unit ID to update");
        Unit unit = propertyManager.findUnit(unitId);
        if (unit == null) {
            System.out.println("Unit not found.");
            return;
        }
        double newRent = promptDouble("New Monthly Rent");
        System.out.println(updateUnitRent(unitId, newRent));
    }

    private void deleteUnit() {
        String unitId = prompt("Unit ID to delete");
        System.out.println(deleteUnit(unitId));
    }

    @Override
    public String listProperties() {
        StringBuilder result = new StringBuilder();
        List<Property> properties = propertyManager.getProperties();
        if (properties.isEmpty()) {
            result.append("No properties have been added.").append(System.lineSeparator());
        }
        for (Property property : properties) {
            String ownerId = property.getOwnerId();
            User owner = ownerId == null ? null : userManager.findUserById(ownerId);
            String ownerName = ownerId == null ? "none"
                    : owner instanceof Owner ? owner.getName() : "Unknown owner";
            result.append(String.format("%s | %s | %s | Owner: %s%n", property.getPropertyId(),
                    property.getAddress(), property.getDwellingType(), ownerName));
            for (Unit unit : property.getUnits()) {
                result.append(unit).append(System.lineSeparator());
            }
        }
        return result.toString();
    }

    @Override
    public List<String[]> propertyRows() {
        List<String[]> rows = new java.util.ArrayList<>();
        for (Property property : propertyManager.getProperties()) {
            String ownerId = property.getOwnerId();
            User owner = ownerId == null ? null : userManager.findUserById(ownerId);
            String ownerName = ownerId == null ? "none"
                    : owner instanceof Owner ? owner.getName() : "Unknown owner";
            List<Unit> units = new java.util.ArrayList<>(property.getUnits());
            if (units.isEmpty()) {
                rows.add(new String[]{property.getPropertyId(), property.getAddress(),
                    property.getDwellingType(), ownerName, "", "", "", "", "", ""});
            }
            for (Unit unit : units) {
                rows.add(new String[]{property.getPropertyId(), property.getAddress(),
                    property.getDwellingType(), ownerName, unit.getUnitId(), unit.getUnitNumber(),
                    String.format("$%,.2f", unit.getRentAmount()), String.valueOf(unit.getBedrooms()),
                    String.valueOf(unit.getBathrooms()), unit.isVacant() ? "Vacant" : "Occupied"});
            }
        }
        return rows;
    }

    @Override
    public List<String[]> ownerRows() {
        List<String[]> rows = new java.util.ArrayList<>();
        for (User user : userManager.getUsers()) {
            if (user instanceof Owner) {
                rows.add(new String[]{user.getUserId(), user.getName(), user.getEmail(),
                    user.getPhoneNumber()});
            }
        }
        return rows;
    }

    private void assignOwner() {
        String propertyId = prompt("Property ID");
        String ownerId = prompt("Owner user ID");
        System.out.println(assignOwner(propertyId, ownerId));
    }

    @Override
    public String addProperty(String address, String type) {
        address = address.trim();
        type = type.trim();
        if (address.isEmpty() || type.isEmpty()) {
            throw new IllegalArgumentException("Address and dwelling type are required.");
        }
        return "Property created: " + propertyManager.addProperty(address, type);
    }

    @Override
    public String updateProperty(String propertyId, String address, String type) {
        Property property = propertyManager.findProperty(propertyId.trim());
        if (property == null) {
            throw new IllegalArgumentException("Property not found.");
        }
        if (!address.trim().isEmpty()) {
            property.setAddress(address.trim());
        }
        if (!type.trim().isEmpty()) {
            property.setDwellingType(type.trim());
        }
        return "Property updated successfully.";
    }

    @Override
    public String deleteProperty(String propertyId) {
        propertyId = propertyId.trim();
        if (!propertyManager.removeProperty(propertyId)) {
            throw new IllegalArgumentException("Property not found.");
        }
        return "Property " + propertyId + " deleted.";
    }

    @Override
    public String addUnit(String propertyId, String number, double rent, int bedrooms, int bathrooms) {
        propertyId = propertyId.trim();
        number = number.trim();
        if (propertyManager.findProperty(propertyId) == null) {
            throw new IllegalArgumentException("Property not found.");
        }
        if (number.isEmpty() || !Double.isFinite(rent) || rent < 0 || bedrooms < 0 || bathrooms < 0) {
            throw new IllegalArgumentException("Invalid unit details.");
        }
        Unit unit = propertyManager.addUnit(propertyId, number, rent, bedrooms, bathrooms);
        return "Unit created: " + unit.getUnitId();
    }

    @Override
    public String updateUnitRent(String unitId, double rent) {
        unitId = unitId.trim();
        Unit unit = propertyManager.findUnit(unitId);
        if (unit == null) {
            throw new IllegalArgumentException("Unit not found.");
        }
        if (!Double.isFinite(rent) || rent < 0) {
            throw new IllegalArgumentException("Invalid rent amount.");
        }
        unit.setRentAmount(rent);
        return "Rent updated successfully for Unit " + unitId + ".";
    }

    @Override
    public String deleteUnit(String unitId) {
        unitId = unitId.trim();
        Property property = propertyManager.findPropertyByUnitId(unitId);
        if (property == null || !property.removeUnit(unitId)) {
            throw new IllegalArgumentException("Unit or parent property not found.");
        }
        return "Unit " + unitId + " removed from property " + property.getPropertyId() + ".";
    }

    @Override
    public String listOwners() {
        StringBuilder result = new StringBuilder();
        for (User user : userManager.getUsers()) {
            if (user instanceof Owner) {
                result.append(user.getUserId()).append(" | ").append(user.getName())
                        .append(System.lineSeparator());
            }
        }
        return result.length() == 0 ? "No owners found." : result.toString();
    }

    @Override
    public String assignOwner(String propertyId, String ownerId) {
        propertyId = propertyId.trim();
        ownerId = ownerId.trim();
        User owner = userManager.findUserById(ownerId);
        if (propertyManager.findProperty(propertyId) == null || !(owner instanceof Owner)) {
            throw new IllegalArgumentException("Property or owner not found.");
        }
        propertyManager.assignPropertyToOwner(propertyId, owner.getUserId());
        return "Property " + propertyId + " assigned to " + owner.getUserId() + ".";
    }
}
