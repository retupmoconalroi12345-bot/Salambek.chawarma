package com.SalambekMagamadov.TestLesson.data.repoImpols.collectionFrw;

    import com.SalambekMagamadov.TestLesson.domain.model.IUser;
    import com.SalambekMagamadov.TestLesson.domain.model.User;
import com.SalambekMagamadov.TestLesson.domain.repo.UserRepo;
    import lombok.extern.slf4j.Slf4j;
    import org.slf4j.LoggerFactory;
    import org.springframework.beans.factory.annotation.Qualifier;
    import org.springframework.boot.autoconfigure.condition.*;
    import org.springframework.boot.cloud.CloudPlatform;
    import org.springframework.boot.system.JavaVersion;
    import org.springframework.stereotype.Component;
    import org.springframework.stereotype.Repository;
    import java.util.ArrayList;
    import java.util.List;
    import java.util.concurrent.atomic.AtomicLong;
    import java.util.logging.Logger;

@Repository("URwAL")
@Slf4j
public class UserRepoImpl implements UserRepo {

    private final List<IUser> users = new ArrayList<>();
    private final AtomicLong nextId=new AtomicLong(1);

//    private final Logger log = Logger.getLogger("UserRepoImpl");
//    private final Logger log= LoggerFactory.getLogger(UserRepoImpl.class);

    @Override
    public IUser saveUser(IUser user) {
        user.setId(nextId.getAndIncrement());
        users.add(user);
        log.info("User created!");
        return user;
    }

    @Override
    public void deleteUser(IUser user) {
        log.info("User deleted!");
        users.remove(user);
    }

    @Override
    public void deleteUserByEmail(String email) {

    }

    @Override
    public IUser getUserByEmail(String email) {
        return users.stream()
                .filter(user -> user.getEmail().equals(email))
                .findFirst()
                .orElse(null);
    }

    @Override
    public IUser updateUser(IUser user) {
        int index = users.indexOf(user);
        if (index != -1) users.set(index, user);
        return user;
    }
}