import java.text.MessageFormat;

public class UserNotFoundException extends RuntimeException {
    public UserNotFoundException(Long id) {
        super(String.format("id:%s对应的用户不存在", id));
    }
    public UserNotFoundException(String username) {
        super(String.format(":%s不存在", username));
    }
}
