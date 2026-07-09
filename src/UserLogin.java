public class UserLogin {
    private int userId;
    private String status;

    public UserLogin(int userId, String status) {
        this.userId = userId;
        this.status = status;
    }

    @Override
    public String toString() {
        return "UserLogin{" +
                "userId=" + userId +
                ", status='" + status + '\'' +
                '}';
    }

}
