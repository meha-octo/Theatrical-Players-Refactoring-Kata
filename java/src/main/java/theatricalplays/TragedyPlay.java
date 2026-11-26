package theatricalplays;

public class TragedyPlay extends Play {

  public TragedyPlay(String name, String type) {
    super(name, type);
  }

  int amount(int audience) {
    int thisAmount = 40000;
    if (audience > 30) {
      thisAmount += 1000 * (audience - 30);
    }
    return thisAmount;
  }

  int volumeCredits(int audience) {
    int volumeCredits = Math.max(audience - 30, 0);
    return volumeCredits;
  }
}
