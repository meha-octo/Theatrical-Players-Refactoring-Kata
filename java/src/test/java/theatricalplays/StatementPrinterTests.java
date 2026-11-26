package theatricalplays;

import static org.approvaltests.Approvals.verify;

import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

class StatementPrinterTests {

  @Test
  void exampleStatement() {
    Map<String, Play> plays =
        Map.of(
            "hamlet", new TragedyPlay("Hamlet", "tragedy"),
            "as-like", new ComedyPlay("As You Like It"),
            "othello", new TragedyPlay("Othello", "tragedy"),
            "henry-v", new HistoryPlay("Henry V", "history"),
            "as-like2", new PastoralPlay("As You Like It", "pastoral"));

    Invoice invoice =
        new Invoice(
            "BigCo",
            List.of(
                new Performance("hamlet", 55),
                new Performance("hamlet", 30),
                new Performance("as-like", 35),
                new Performance("as-like", 20),
                new Performance("as-like2", 35),
                new Performance("as-like2", 20),
                new Performance("henry-v", 35),
                new Performance("henry-v", 20),
                new Performance("othello", 40)));

    StatementPrinter statementPrinter = new StatementPrinter();
    var result = statementPrinter.print(invoice, plays);

    verify(result);
  }

  @Test
  void exampleHtmlStatement() {
    Map<String, Play> plays =
        Map.of(
            "hamlet", new TragedyPlay("Hamlet", "tragedy"),
            "as-like", new ComedyPlay("As You Like It"),
            "othello", new TragedyPlay("Othello", "tragedy"));

    Invoice invoice =
        new Invoice(
            "BigCo",
            List.of(
                new Performance("hamlet", 55),
                new Performance("hamlet", 30),
                new Performance("as-like", 35),
                new Performance("as-like", 20),
                new Performance("othello", 40)));

    StatementPrinter statementPrinter = new HtmlStatementPrinter();
    var result = statementPrinter.print(invoice, plays);
    verify(result);
  }
}
