package theatricalplays;

public class PastoralPlay extends Play {

  public PastoralPlay(String name, String type) {
    super(name, type);
  }

  int amount(int audience) {
    int thisAmount;
    thisAmount = 30000;
    if (audience > 20) {
      thisAmount += 10000 + 500 * (audience - 20);
    }
    thisAmount += 300 * audience;
    return thisAmount;
  }

  int volumeCredits(int audience) {
    int volumeCredits = Math.max(audience - 30, 0);
    volumeCredits += Math.floor(audience / 5);
    return volumeCredits;
  }
}
