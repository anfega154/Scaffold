package co.com.anfega.model.user.gateways;

import co.com.anfega.model.user.User;

public interface UserInputPort {
    User getUserById(String id);
    User saveUser(User user);
}
