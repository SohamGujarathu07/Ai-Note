package aiproject.model;

public class Note {
    private String question;
    private String ans;
    private String username;
    public String getQuestion() {
        return question;
    }
    public void setQuestion(String question) {
        this.question = question;
    }
    public String getAns() {
        return ans;
    }
    public void setAns(String ans) {
        this.ans = ans;
    }
    public String getUsername() {
        return username;
    }
    public void setUsername(String username) {
        this.username = username;
    }    
    public String toString(){
        return "Note : [ Question :" + question +", Answer :"+ans+",UserName :"+username +"]";
    }
}
