import java.time.Instant;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;


public class SubscriptionParser {
    String[] donnees = {
            "Ada|31/10/2026|1|5|2026-11-25T08:00:00Z",
            "Brice|15/08/2026|3|7|2026-11-20T12:30:00Z",
            "Chloe|28/02/2026|12|0|2026-11-24T18:00:00Z",
            "David|31/08/2026|3|3|2026-11-26T07:00:00Z"
    };
    //StringTokenizer tokenizer = new StringTokenizer(donnees[0], "|");
    public List<Subscription> ConversionSubscriptionWithToken(){
        String nom;
        LocalDate dateDebut;
        int dureeMois;
        int jourGrace;
        Instant derniereTentative;
        subscriptionList.clear();
        for(String donnee : donnees){
            try {
                StringTokenizer token = new StringTokenizer(donnee, "|");
                String[] info = new String[token.countTokens()];
                if(info.length!=5){
                    System.out.println("Le format est incorrect...");
                    continue;
                }
                int index = 0;
                while(token.hasMoreTokens()){
                    info[index] = token.nextToken();
                    index++;
                }
                nom = info[0];
                dureeMois = Integer.parseInt(info[2]);
                jourGrace = Integer.parseInt(info[3]);
                derniereTentative = Instant.parse(info[4]);
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                dateDebut = LocalDate.parse(info[1], formatter);
                subscriptionList.add(new Subscription(nom, dateDebut, dureeMois, jourGrace, derniereTentative));
            }catch(DateTimeParseException e){
                System.out.println("Erreur dans la conversion de la date "+e.getMessage());
            }
            catch (NumberFormatException e){
                System.out.println("Erreur dans la conversion d'un String en entier "+e.getMessage());
            }
            catch (IllegalArgumentException e){
                System.out.println("Erreur dans la validation de la valeur d'un attribut "+e.getMessage());
            }
        }
        return subscriptionList;
    }
    public List<Subscription> ConversionSubscriptionWithSplit(){
        String nom;
        LocalDate dateDebut;
        int dureeMois;
        int jourGrace;
        Instant derniereTentative;
        subscriptionList.clear();
        for(String donnee : donnees){
            String[]info = donnee.split("\\|");
            nom = info[0];
            dureeMois = Integer.parseInt(info[2]);
            jourGrace = Integer.parseInt(info[3]);
            derniereTentative = Instant.parse(info[4]);
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            dateDebut = LocalDate.parse(info[1], formatter);
            subscriptionList.add(new Subscription(nom, dateDebut, dureeMois, jourGrace, derniereTentative));
        }
        return subscriptionList;
    }
    public static List<Subscription> subscriptionList= new ArrayList<Subscription>();
}
