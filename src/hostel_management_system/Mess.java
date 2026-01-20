package hostel_management_system;

public class Mess implements Rent {

    public int getM_Bill() { return M_Bill; }

    @Override
    public int GenerateBills(boolean included) {
        return included ? M_Bill : 0;
    }
}