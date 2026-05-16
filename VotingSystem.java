import java.util.ArrayList;
import java.util.Objects;

public class VotingSystem {

    private ArrayList<Voting> votingList;

    public VotingSystem() {
        votingList = new ArrayList<Voting>();
    }

    public void createVoting(
            String question,
            boolean isAnonyous, int type,
            ArrayList<String> choices) {
        Voting newVoting = new Voting(type, question, isAnonyous);
        for (String choice : choices)
            newVoting.createChoices(choice);

        votingList.add(newVoting);
    }

    public Voting getVoting(int index) {
        return votingList.get(index);
    }

    public ArrayList<Voting> getVotingList() {
        return votingList;
    }

    public void printResults(int index) {
        Voting voting = votingList.get(index);
        if (voting.isAnonymous()) {
            voting.printResult();
        } else {
            voting.printVoters();
        }
    }

    public void printVouters(int index) {
        votingList.get(index).printVoters();
    }

    public void printVoting(int index) {
        Voting voting = votingList.get(index);
        System.out.println(voting.getQuestion() + " ?");
        for (String choice : voting.getChoices()) {
            System.out.println("- " + choice);
        }
    }

    public void vote(int index, Person voter) {
        Voting voting = votingList.get(index);
        if (voting.isAnonymous())
            voting.vote(voter);
        else
            System.out.println("this voting is not anonymous.");
    }

    public void vote(int index, Person voter, ArrayList<String> choices) {
        Voting voting = votingList.get(index);
        if (!voting.isAnonymous()) 
            voting.vote(voter, choices);
        else
            System.out.println("this voting is anonymous.");
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof VotingSystem))
            return false;
        VotingSystem that = (VotingSystem) o;
        return Objects.equals(getVotingList(), that.getVotingList());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getVotingList());
    }
}