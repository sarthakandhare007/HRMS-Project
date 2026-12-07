package interfaces;

import java.sql.SQLException;
import java.util.List;
import model.Role;

public interface IRoleService {
    List<Role> getActiveRoles() throws SQLException;
}