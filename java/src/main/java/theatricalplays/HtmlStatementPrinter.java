package theatricalplays;

import java.util.Map;

class HtmlStatementPrinter extends StatementPrinter {

  @Override
  public String print(Invoice invoice, Map<String, Play> plays) {

    return "<html>" + super.print(invoice, plays) + "</html>";
  }
}
