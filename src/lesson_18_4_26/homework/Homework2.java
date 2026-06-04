package lesson_18_4_26.homework;
import java.util.Random;
import org.w3c.dom.Text;

public class Homework2 {
    public static void main(String[] args) {
        User frodo = new User ("frodo", "Frodo Baggins", "frodo.png");
        User gandalf = new User ("gandalf", "Gandalf the Grey", "gandalf.png");
        User samwise = new User ("samwise", "Samwise Gamgee", "samwise.png");
        User aragorn = new User ("aragorn", "Aragorn", "aragorn.png") ;
        // Create posts
        frodo.newTextMessage ("Just finished my quest to destroy the One Ring. What an adventure! #MissionAccomplished #RingBearer");
        frodo.newPictureMessage ("Pic of me after the quest! #MountDoom #Mordor") ;
        aragorn.newTextMessage ("Reunited with my love, Arwen. Forever grateful for her love and support. #Elessar #LoveAndDestiny") ;
        gandalf.newVideoMessage ("Just having some fun with my staff and showing off a little wizardry on the dance floor! #GandalfTheDancer #WizardGrooves");

        //create comments
        frodo. newComment (0, "Mr. Frodo! I'm so proud of you! You're the bravest hobbit I know. #TrueFriendship #HobbitHeroes", samwise) ;
        frodo. newComment (0, "Frodo, you have my gratitude and respect. Your sacrifice has saved Middle-earth. #KingOfGondor #HeroicDeeds", aragorn);
        frodo.newComment (0, "Well done, Frodo! You've shown incredible strength and determination. The world is safer because of you. #RingDestroyer #WizardPride", gandalf);
        frodo.newComment (1, "Who's that great looking bloke next to you?", samwise) ;
        frodo.newComment (1, "Amazing!", aragorn);
        aragorn.newComment (0, "Aragorn, may your love with Arwen be as enduring as the light of the Silmarils. #LoveAndHope #FellowshipForever", frodo);
        aragorn.newComment (0, "Aragorn, you have found true love. Cherish it always. #Shieldmaiden #HappilyEverAfter", gandalf);
        gandalf.newComment(0, "Love it! #WizardsCanDance", frodo);
        gandalf.newComment (0, "rofl", samwise);
        //create likes
        // Create likes
        frodo.newLike(1);
        frodo.newLike(1);
        aragorn.newLike (0) ;
        Random random = new Random() ;
        int randomNumber = random.nextInt (1001) + 1000;
        for (int i=0; i<randomNumber; i++) {
            gandalf.newLike(0);
        }
    }
}
class User  {
    private String username;
    private String displayName;
    private String profilePic;
    private Post[] posts;
    User (String username, String displayName, String profilePic) {
        this.username = username;
        this.displayName = displayName;
        this.profilePic = profilePic;
        this.posts = new Post[10];
    }
    void newTextMessage (String message) {
        TextMessage textMessage = new TextMessage (message);
        for (int i=0;i<posts.length;i++) {
             if (posts[i]==null) {
                 posts[i]=new Post();
                 posts[i].setLikeCount(textMessage.getLikeCount());
                 posts[i].setComments(textMessage.getComments());
                 break;
             }
         }
    }
    void newPictureMessage (String message) {
        PictureMessage pictureMessage = new PictureMessage (message);
        for (int i=0;i<posts.length;i++) {
            if (posts[i]==null) {
                posts[i]=new Post();
                posts[i].setLikeCount(pictureMessage.getLikeCount());
                posts[i].setComments(pictureMessage.getComments());
                break;
            }
        }
    }
    void newVideoMessage (String message) {
        VideoMessage videoMessage = new VideoMessage (message);
        for (int i=0;i<posts.length;i++) {
            if (posts[i]==null) {
                posts[i]=new Post();
                posts[i].setLikeCount(videoMessage.getLikeCount());
                posts[i].setComments(videoMessage.getComments());
                break;
            }
        }
    }
    int getPostCount(){
        int postCount=0;
        for (int i=0;i<posts.length;i++) {
            if  (posts[i]!=null) {
                postCount++;
            }
        }
        return postCount;
    }
    Post getPost(int i){
        return posts[i];
    }
    void newComment(int i, String comment, User user ) {
        posts[i].newComment(comment, user);
    }
    void newLike(int i){
        posts[i].newLike();
    }


}
class Post{
    private int likeCount;
    private Comment[] comments;
    Post(){
        comments=new Comment[10];
    }
    void setLikeCount(int likeCount){
        this.likeCount = likeCount;
    }
    int getLikeCount(){
        return this.likeCount;
    }
    Comment[] getComments(){
        return comments;
    }
    void setComments(Comment[] comments){
        this.comments = comments;
    }
    void newComment(String comment, User author){
        for (int i=0;i<comments.length;i++) {
            if (comments[i]==null) {
                comments[i]=new Comment(comment,author);
                return;
            }
        }
        System.out.println("No more than 10 comments per post");
    }
    void newLike(){
        likeCount++;
    }

}
class Comment{
    private String comment;
    private User author;
    Comment (String comment, User author){
        this.author = author;
        this.comment = comment;
    }
    String getComment(){
        return this.comment;
    }
    User getAuthor(){
        return this.author;
    }
    void setComment(String comment){
        this.comment = comment;
    }
    void setAuthor(User author){
        this.author = author;
    }
}
class VideoMessage extends Post{
    private String youtubeLink;
    VideoMessage(String youtubeLink){
        this.youtubeLink = youtubeLink;
    }
    String getYoutubeLink(){
        return this.youtubeLink;
    }
    void setYoutubeLink(String youtubeLink){
        this.youtubeLink = youtubeLink;
    }
}
class PictureMessage extends Post{
    private String pictureURL;
    PictureMessage(String pictureURL){
        this.pictureURL = pictureURL;
    }
    String getPictureURL(){
        return this.pictureURL;
    }
    void setPictureURL(String pictureURL){
        this.pictureURL = pictureURL;
    }
}
class TextMessage extends Post{
    private String message;
    TextMessage(String message){
        this.message = message;
    }
    String getMessage(){
        return this.message;
    }
    void setMessage(String message){
        this.message = message;
    }
}


