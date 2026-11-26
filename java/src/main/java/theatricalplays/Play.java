package theatricalplays;

public class Play {

  public String name;
  public String type;

  public Play(String name, String type) {
    this.name = name;
    this.type = type;
  }

  int amount(int audience) {
    int thisAmount;
    switch (type) {
      case "tragedy":
        thisAmount = 40000;
        if (audience > 30) {
          thisAmount += 1000 * (audience - 30);
        }
        break;
      case "comedy":
        thisAmount = 30000;
        if (audience > 20) {
          thisAmount += 10000 + 500 * (audience - 20);
        }
        thisAmount += 300 * audience;
        break;
      default:
        throw new Error("unknown type: %s".formatted(type));
    }
    return thisAmount;
  }

  int volumeCredits(int audience) {
    int volumeCredits = Math.max(audience - 30, 0);
    if ("comedy".equals(type)) volumeCredits += Math.floor(audience / 5);
    return volumeCredits;
  }
}
