import java.util.HashMap;
import java.util.Map;

public class StaffManager implements UserManager<Staff> {
    private Map<String, Staff> staffMembers;

    public StaffManager() {
        this.staffMembers = new HashMap<>();
    }

    @Override
    public boolean register(Staff staff) {
        if (staffMembers.containsKey(staff.getId())) {
            return false;
        }
        staffMembers.put(staff.getId(), staff);
        return true;
    }

    @Override
    public Staff get(String staffId) {
        return staffMembers.get(staffId);
    }

    public boolean registerStaff(String staffId, String name, String password) {
        return register(new Staff(staffId, name, password));
    }

    public Staff login(String staffId, String password) {
        Staff staff = get(staffId);
        if (staff != null && staff.authenticate(password)) {
            return staff;
        }
        return null;
    }
}