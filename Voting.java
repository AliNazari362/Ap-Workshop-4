import java.util.ArrayList;
import java.util.Date;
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
    private Date timestamp;

    public Voting(int type, String question, boolean isAnonymous) {
        this.type = type;
        this.question = question;
        this.isAnonymous = isAnonymous;
        choices = new HashMap<String, HashSet<Vote>>();
        voters = new ArrayList<Person>();
        timestamp = new Date(System.currentTimeMillis());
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

    public void createChoices(String choice) {
        HashSet<Vote> newHashSet = new HashSet<Vote>();
        choices.put(choice, newHashSet);
    }

    public void vote(Person person, ArrayList<String> voterChoices) {
        voters.add(person);
        Vote newVote = new Vote(person, timestamp.toString());
        for (String voterChoice : voterChoices) {
            choices.get(voterChoice).add(newVote);
        }
    }

    public void vote(Person person) {
        Vote newVote = new Vote(person, timestamp.toString());
        Random random = new Random();
        int size = choices.size(), choice;
        if (type == 1) {
            for (int i = 0; i < size; i++) {
                choice = random.nextInt(2);
                if (choice == 0)
                    choices.get(getChoices().get(i)).add(newVote);
            }
        } else {
            choice = random.nextInt(size);
            choices.get(getChoices().get(choice)).add(newVote);
        }
    }

    public int getType() {
        return type;
    }

    public ArrayList<Person> getVoters() {
        return voters;
    }

    public boolean isAnonymous() {
        return isAnonymous;
    }

    public void printResult() {
        for (String key : choices.keySet()) {
            System.out.println(key + " : " + choices.get(key).size());
        }
    }

    public void printVoters() {
        
        if (!isAnonymous) {
            for (String key : choices.keySet()) {
                System.out.println(key + " : " + choices.get(key).size());
                Integer i = 0;
                for (Vote vote : choices.get(key)) {
                    System.out.println("" +
                            (i < 10 ? "0" + (i + 1)
                                    : (i + 1))
                            + ") " + vote.getVoter() + "(at " + vote.getDate() + ")");
                    i++;
                }
            }
        } else
            System.out.println("result of (" + question + ") is private!");
    }
}