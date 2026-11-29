
public class Deparment {
	int deptId;
    String deptName;
    
    
    Deparment(int deptId, String deptName) {
        this.deptId = deptId;
        this.deptName = deptName;
    }

    @Override
    public String toString() {
        return "Department [deptId=" + deptId +
               ", deptName=" + deptName + "]";
    }
}
