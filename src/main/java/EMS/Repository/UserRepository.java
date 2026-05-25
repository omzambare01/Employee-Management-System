package EMS.Repository;

import EMS.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User,Integer>{

    public User findByUsername(String username);

//    public User findByPassword(String password);

    public User findByEmpid(int empid);
}
