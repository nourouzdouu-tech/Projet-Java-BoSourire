package ma.Bosourire.model;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class DossierMedicale {
    private int id;
    private List<Consultation> consultations;
    private HistoriqueMedicale historiqueMedicale;



}
