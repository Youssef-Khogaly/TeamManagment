package Comments;

import com.Users.Pojo.User;

import java.time.LocalDateTime;

public class Comment {
    private User user;
    private String comment;
    private LocalDateTime dateTime;

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public void setDateTime(LocalDateTime dateTime) {
        this.dateTime = dateTime;
    }

    @Override
    public String toString() {
        return "Comment{" +
                "dateTime=" + dateTime +
                ", user=" + user +
                ", comment='" + comment + '\'' +
                '}';
    }
}
