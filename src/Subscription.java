import java.time.Instant;
import java.time.LocalDate;

public record Subscription(String nom, LocalDate dateDebut, int dureeMois, int jourGrace, Instant derniereTentative) {
    public Subscription{

        if (nom== null || nom.isBlank()) {
            throw new IllegalArgumentException("Le nom est obligatoire");
        }

        if(dureeMois<=0){
            throw new IllegalArgumentException("Le duree d'un mois doit être positive");
        }

        if(jourGrace<0){
            throw new IllegalArgumentException("Les jours de grâce ne peuvent pas être négative");
        }

        if(dateDebut==null){
            throw new IllegalArgumentException("Le date de debut est obligatoire");
        }

        if(derniereTentative==null){
            throw new IllegalArgumentException("La derniere tentative est obligatoire");
        }
    }
}
