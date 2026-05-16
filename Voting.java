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

    public Voting(int type, String question, boolean isAnonymous) {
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

    public void createChoices(String choice) {
        choices.keySet().add(choice);
    }

    public void vote(Person person, ArrayList<String> voterChoices) {
        voters.add(person);
        Vote newVote = new Vote(person, LocalDate.now().toString());
        for (String voterChoice : voterChoices) {
            choices.get(voterChoice).add(newVote);
        }
    }

    public void vote(Person person) {
        Vote newVote = new Vote(person, LocalDate.now().toString());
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
                System.out.println(key + " {");
                Integer i = 0;
                for (Vote vote : choices.get(key)) {
                    System.out.printf(
                            "%s) %s (at %s) %s",
                            i < 10 ? "0" + i.toString() : i,
                            vote.getVoter(), vote.getDate(),
                            i == choices.get(key).size() - 1 ? "}" : ",\\n");
                }
            }
        } else
            System.out.println("result is private...");
    }
}