import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Random;

public class Voting {

    private int type;
    private String question;
    private HashMap<String, HashSet<Vote>> choices;
    private boolean isAnonymous;
    private ArrayList<Person> voters;

    public Voting(int type, String question, boolean isAnonymous){
        this.type = type;
        this.question = question;
        this.isAnonymous = isAnonymous;
    }

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public ArrayList<String> getChoices() {
        ArrayList<String> choices = new ArrayList<String>();
        Iterator<String> it = this.choices.keySet().iterator();
        while (it.hasNext()) {
            choices.add(it.next());
        }
        return choices;
    }

    public void createChoices(String choice){
        choices.keySet().add(choice);
    }

    public void vote(Person person, ArrayList<String> voterChoices){
        Vote newVote = new Vote(person, LocalDate.now().toString());
        for (String voterChoice : voterChoices) {
            choices.get(voterChoice).add(newVote);
        }
    }
    
    public void vote(Person person){
        Vote newVote = new Vote(person, LocalDate.now().toString());
        Random random = new Random();
        int size = choices.size();
        for (int i = 0; i < size; i++) {
            int choice = random.nextInt(size + 1);
            if(choice ==size) continue;
            choices.get(getChoices().get(choice)).add(newVote);
        }
    }
}