package theatricalplays;

public abstract class Play {

  public String name;
  public String type;

  public Play(String name, String type) {
    this.name = name;
    this.type = type;
  }

  abstract int amount(int audience);

  abstract int volumeCredits(int audience);
}
