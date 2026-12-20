package com.in28minutes.rest.webservices.restfulwebservices.user;

import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

@Component
public class UserDaoService {

    private static Integer userCount = 0;
    private static List<User> users = new ArrayList<>();

    static {
        users.add(new User(++userCount, "Adam", LocalDate.now().minusYears(30)));
        users.add(new User(++userCount, "Eve", LocalDate.now().minusYears(25)));
        users.add(new User(++userCount, "Jane", LocalDate.now().minusYears(18)));
        users.add(new User(++userCount, "Tarzan", LocalDate.now().minusYears(25)));
    }

    public List<User> findAll() {
        return users;
    }

    public User findUser(Integer id) {
//      User matchedUser = null;
//        for(User user: users  ){
//            if(user.getId().equals(id)){
//               matchedUser = user;
//            }
//        }
//        return matchedUser;

        Predicate<? super User> predicate = user -> user.getId().equals(id);
        return users.stream().filter(predicate).findFirst().orElse(null);

    }

    public void deleteById(Integer id) {


        Predicate<? super User> predicate = user -> user.getId().equals(id);
        users.removeIf(predicate);


    }

    public User saveUser(User user) {
        user.setId(++userCount);
        System.out.println(user.getId());
        users.add(user);
        return findUser(user.getId());
    }
}
