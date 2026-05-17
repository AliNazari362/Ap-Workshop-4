import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {
        VotingSystem votingSystem = new VotingSystem();

        Person p1 = new Person("Ali", "Jahani");
        Person p2 = new Person("Hossain", "Ahmadi");
        Person p3 = new Person("Abbass", "Niki");
        Person p4 = new Person("Niaze", "Sirin");
        Person p5 = new Person("Nazanin", "Fazel");
        System.out.println("test case 1 is running...");
        // ========== TEST 1 - Anonymous (true) ==========
        ArrayList<String> choicesForVoteOne = new ArrayList<String>();
        choicesForVoteOne.add("Java");
        choicesForVoteOne.add("Python");
        choicesForVoteOne.add("JavaScript");
        votingSystem.createVoting("What is your favorite programming language?", true, 1, choicesForVoteOne);
        votingSystem.vote(0, p1);
        votingSystem.vote(0, p2);

        System.out.println("test case 2 is running...");
        // ========== TEST 2 - Anonymous (true) ==========
        ArrayList<String> choicesForVoteTwo = new ArrayList<String>();
        choicesForVoteTwo.add("IntelliJ IDEA");
        choicesForVoteTwo.add("VS Code");
        choicesForVoteTwo.add("Eclipse");
        votingSystem.createVoting("Which IDE do you prefer?", true, 0, choicesForVoteTwo);
        votingSystem.vote(1, p3);
        votingSystem.vote(1, p4);

        System.out.println("test case 3 is running...");
        // ========== TEST 3 - Non-Anonymous (false) ==========
        ArrayList<String> choicesForVoteThree = new ArrayList<String>();
        choicesForVoteThree.add("Italian");
        choicesForVoteThree.add("Chinese");
        choicesForVoteThree.add("Mexican");
        votingSystem.createVoting("What is your favorite cuisine?", false, 0, choicesForVoteThree);
        ArrayList<String> choice1 = new ArrayList<>();
        choice1.add("Italian");
        votingSystem.vote(2, p5, choice1);

        ArrayList<String> choice2 = new ArrayList<>();
        choice2.add("Chinese");
        votingSystem.vote(2, p1, choice2);

        System.out.println("test case 4 is running...");
        // ========== TEST 4 - Non-Anonymous (false) ==========
        ArrayList<String> choicesForVoteFour = new ArrayList<String>();
        choicesForVoteFour.add("Video Tutorials");
        choicesForVoteFour.add("Documentation");
        choicesForVoteFour.add("Hands-on Projects");
        votingSystem.createVoting("How do you prefer to learn?", false, 1, choicesForVoteFour);
        ArrayList<String> choice3 = new ArrayList<>();
        choice3.add("Hands-on Projects");
        choice3.add("Documentation");
        choice3.add("Hands-on Projects");
        votingSystem.vote(3, p2, choice3);

        ArrayList<String> choice4 = new ArrayList<>();
        choice4.add("Documentation");
        choice4.add("Hands-on Projects");
        votingSystem.vote(3, p3, choice4);

        System.out.println("====================================================");
        for (int i = 0; i < votingSystem.getVotingList().size(); i++) {
            votingSystem.printVoting(i);
            System.out.println("print result of voting " + (i + 1));
            votingSystem.printResults(i);
            System.out.println("print voters of voting " + (i + 1));
            votingSystem.printVoters(i);
            System.out.println("====================================================");
        }
    }
}