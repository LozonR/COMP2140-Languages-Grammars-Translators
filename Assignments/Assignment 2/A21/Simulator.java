
public class Simulator {
  public static boolean run(DFA dfa, String input) {
    String state = dfa.startState;
    for (char nextChar : input.toCharArray()) state = dfa.transitions.get(state + "_" + nextChar);
    return dfa.finalStates.contains(state);
  }
}

