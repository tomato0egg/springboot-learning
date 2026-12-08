public class PostNotFoundException extends RuntimeException {
    public PostNotFoundException(Long id) {
        super(String.format("id %s 查询不存在", id));
    }
}
