package com.Users.Repository;


import com.Users.Exceptions.UserEmailDuplication;
import com.Users.Exceptions.UserIdDuplication;
import com.Users.Exceptions.UserNotExist;
import com.Users.Pojo.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.stream.Collectors;

@Repository
public class InMemoryUserRepo extends UserRepo {
    private final Map<String, User> emailUserMap;
    private final Map<String, User> idUserMap;
    @Autowired
    public InMemoryUserRepo(Map<String, User> emailUserMap, Map<String, User> idUserMap) {
        this.emailUserMap = emailUserMap;
        this.idUserMap = idUserMap;
    }

    @Override
    public User getUserByUsername(String username) throws UserNotExist {
        if(username == null){
            throw new NullPointerException("username can not be null");
        }
        User user = idUserMap.values().stream().filter( u -> u.getName().equals(username)).findAny().orElse(null);
        if(user == null){
            throw new UserNotExist(username);
        }
        return user;
    }

    @Override
    public User getUserByEmail( String email)
    {
        if(email == null){
            throw new NullPointerException("Email can not be null");
        }
        User user = emailUserMap.get(email);
        if(user == null){
            throw new UserNotExist(email);
        }
        return user;
    }

    @Override
    public User getUserByID(String ID) throws UserNotExist {
        if(ID == null){
            throw new NullPointerException("ID can not be null");
        }
        User user = idUserMap.get(ID);
        if(user == null){
            throw new UserNotExist(ID);
        }
        return user;
    }

    @Override
    public void addUser(User user) throws UserEmailDuplication , UserIdDuplication {
        if(user == null){throw new NullPointerException("user can not be null"); }
        if(emailUserMap.containsKey(user.getEmail())){
            throw new UserEmailDuplication();
        }else if (idUserMap.containsKey(user.getId())){
            throw new UserIdDuplication();
        }
        idUserMap.put(user.getId(), user);
        emailUserMap.put(user.getEmail(), user);

    }

    @Override
    public List<User> getAllUsers() {
        return new ArrayList<>(idUserMap.values());
    }

    @Override
    public List<User> getUsersByRole(UserRole... role) {
        return idUserMap.values().stream().filter(
                v -> Arrays.stream(role).anyMatch(r -> r == v.getRole())
        ).collect(Collectors.toList());
    }

    @Override
    public List<AbstractEmployee> getUsersByManager(String managerId)  throws UserNotExist {
        User usr = idUserMap.get(managerId);
        if(usr == null){throw new UserNotExist(managerId);}
        if(usr instanceof AbstractManager){
            return ((AbstractManager)usr).getStaffList();
        }
        return null;
    }

    @Override
    public void updateUser(User user) {
        if( !idUserMap.containsKey(user.getId()) ){
            throw new UserNotExist(user.getId());
        }
        idUserMap.put(user.getId(), user);
        emailUserMap.put(user.getEmail(), user);
    }

    @Override
    public void deleteUserByID(String id) {
        User user = idUserMap.get(id);
        if(user == null){
            throw new UserNotExist(id);
        }
        idUserMap.remove(user.getId());
        emailUserMap.remove(user.getEmail());
    }

    @Override
    public void deleteUserByEmail(String email) throws UserNotExist {
        User user = emailUserMap.get(email);
        if(user == null){
            throw new UserNotExist(email);
        }
        idUserMap.remove(user.getId());
        emailUserMap.remove(user.getEmail());
    }
}
