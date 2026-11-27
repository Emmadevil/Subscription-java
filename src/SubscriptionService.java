import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Objects;

public class SubscriptionService {

    public SubscriptionService(Clock clock) {
        this.clock = Objects.requireNonNull(clock);
    }

    List<Subscription> subscriptionList = SubscriptionParser.subscriptionList;

    public LocalDate dateRenouvelement(Subscription subscription){
        //LocalDate lastDate = subscription.derniereTentative().atZone(ZoneOffset.UTC).toLocalDate();
        /*int months = subscription.dateDebut().getMonthValue();
        int annee = subscription.dateDebut().getYear();
        int days = subscription.dateDebut().getDayOfMonth();
        int newMonths = months + subscription.dureeMois();*/
        /*if(newMonths > 12){
            newMonths = newMonths - 12;
            annee = annee + 1;
            String date = String.valueOf(days)+"/"+String.valueOf(newMonths)+"/"+String.valueOf(annee);
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            return LocalDate.parse(date, formatter);
        }
        String date = String.valueOf(days)+"/"+String.valueOf(newMonths)+"/"+String.valueOf(annee);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return LocalDate.parse(date, formatter);*/
        return subscription.dateDebut().plusMonths(subscription.dureeMois());
    }

    public LocalDate dateLimit(Subscription subscription){
        LocalDate dateRenouvelement = dateRenouvelement(subscription);
        /*int days = dateRenouvelement.getDayOfMonth();
        int newDays = days + subscription.jourGrace();
        int months = dateRenouvelement.getMonthValue();
        int annee = dateRenouvelement.getYear();
        LocalDate dateLimit = switch (dateRenouvelement.getMonthValue()){
            case 31 -> {
                if(newDays > 31){
                    newDays = newDays - 31;
                    months += 1;
                    if(months > 12){
                        months = months - 12;
                        annee += 1;
                        String date = String.valueOf(newDays)+"/"+String.valueOf(months)+"/"+String.valueOf(annee);
                        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                        yield  LocalDate.parse(date, formatter);
                    }
                    else {
                        String date = String.valueOf(newDays)+"/"+String.valueOf(months)+"/"+String.valueOf(annee);
                        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                        yield  LocalDate.parse(date, formatter);
                    }
                }
                else {
                    String date = String.valueOf(newDays)+"/"+String.valueOf(months)+"/"+String.valueOf(annee);
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                    yield  LocalDate.parse(date, formatter);
                }
            }

            case 30 -> {
                if(newDays > 30){
                    newDays = newDays - 30;
                    months += 1;
                    if(months > 12){
                        months = months - 12;
                        annee += 1;
                        String date = String.valueOf(newDays)+"/"+String.valueOf(months)+"/"+String.valueOf(annee);
                        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                        yield  LocalDate.parse(date, formatter);
                    }
                    else {
                        String date = String.valueOf(newDays)+"/"+String.valueOf(months)+"/"+String.valueOf(annee);
                        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                        yield  LocalDate.parse(date, formatter);
                    }
                }
                else {
                    String date = String.valueOf(newDays)+"/"+String.valueOf(months)+"/"+String.valueOf(annee);
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                    yield  LocalDate.parse(date, formatter);
                }
            }
            default -> {
                if(newDays > 28){
                    newDays = newDays - 28;
                    months += 1;
                    if(months > 12){
                        months = months - 12;
                        annee += 1;
                        String date = String.valueOf(newDays)+"/"+String.valueOf(months)+"/"+String.valueOf(annee);
                        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                        yield  LocalDate.parse(date, formatter);
                    }
                    else {
                        String date = String.valueOf(newDays)+"/"+String.valueOf(months)+"/"+String.valueOf(annee);
                        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                        yield  LocalDate.parse(date, formatter);
                    }
                }
                else {
                    String date = String.valueOf(newDays)+"/"+String.valueOf(months)+"/"+String.valueOf(annee);
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                    yield  LocalDate.parse(date, formatter);
                }
            }

        };
        return dateLimit;*/

        return dateRenouvelement.plusDays(subscription.jourGrace());
    }

    public String StatutSubscription(Subscription subscription, LocalDate date){
        //date = LocalDate.now(clock);

        //LocalDate lastDate = subscription.derniereTentative().atZone(ZoneOffset.UTC).toLocalDate();
        LocalDate dateRenouvelement = dateRenouvelement(subscription);
        LocalDate dateLimit = dateLimit(subscription);
        if (date.isBefore(dateRenouvelement)) return "ACTIVE";
        //if (date.isAfter(dateRenouvelement)&& date.isBefore(dateLimit)) return "GRACE_PERIOD";
        if (!date.isAfter(dateLimit)) return "GRACE_PERIOD";
        return "EXPIRED";
    }

    public long jourRestant(Subscription subscription, LocalDate date){
        //date = LocalDate.now(clock);
        LocalDate dateRenouvelement = dateRenouvelement(subscription);
        long nbreJours;
        nbreJours = ChronoUnit.DAYS.between(date, dateRenouvelement);

        return nbreJours;
    }

    public String tempEcoule(Subscription subscription, LocalDate date){
        //LocalDate dateRenouvelement = DateRenouvelement(subscription);

        //date = LocalDate.now(clock);
        Period period = Period.between(subscription.dateDebut(), date);
        return "Le temps écoulé est : "+period.getDays()+" jours "+period.getMonths()+" mois "+period.getYears()+" année(s)";
    }

    public String tempEcouleLast(Subscription subscription, LocalDate date){

        /*LocalDate derniereTentative = subscription.derniereTentative().atZone(ZoneOffset.UTC).toLocalDate();
        Period period = Period.between(derniereTentative, date);
        return "Il reste "+period.getDays()+" jours "+period.getMonths()+" mois "+period.getYears()+" année(s)";*/

        //date = LocalDate.now(clock);
        //Instant dateRecu = date.atStartOfDay().atZone(ZoneOffset.UTC).toInstant();
        Duration duree = Duration.between(subscription.derniereTentative(), clock.instant());
        //Instant nextrenouvelement = subscription.derniereTentative().plus(duree);
        /*return "Le prochain renouvelement est : "+nextrenouvelement.toString()+
                " .Il reste : "+duree.toDaysPart()+" Jour(s), " + duree.toHoursPart() +" Heure(s), "
                +duree.toMinutesPart() +" Minute(s) " +duree.toSecondsPart()+" Seconde(s)";*/
        return "Le temps écoulé depuis la dernière tentatvive de paiement est : "+duree.toDaysPart()+" Jour(s), " + duree.toHoursPart() +" Heure(s), "
                +duree.toMinutesPart() +" Minute(s) " +duree.toSecondsPart()+" Seconde(s)";
    }

    private final Clock clock;
}
