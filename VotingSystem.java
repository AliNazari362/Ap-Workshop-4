import java.util.ArrayList;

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

    public Voting getVoting(int index){
        return votingList.get(index);
    }

    public ArrayList<Voting> getVotingList() {
        return votingList;
    }
}