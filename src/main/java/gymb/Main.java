package gymb;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Main {

    public void main(){

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("gymb");
    }
}
