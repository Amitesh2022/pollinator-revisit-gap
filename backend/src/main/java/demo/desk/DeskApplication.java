package demo.desk;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import java.time.LocalDate;
@SpringBootApplication
public class DeskApplication {
 public static void main(String[] args) { SpringApplication.run(DeskApplication.class,args); }
 @Bean CommandLineRunner seed(DeskRepository repo) {
  return args -> { if (repo.all().isEmpty()) {
  repo.insert("1",new DeskRecord.Input("Urban allotment spring coverage","Survey coordinator west","Urban plots","Reported","POLL-17",LocalDate.now().plusDays(2),"Eight repeat visits in the sample were not covered; review the weather cancellations.",8,5));
  repo.insert("2",new DeskRecord.Input("Farm edge missed visits","Survey coordinator desk","Farm margins","Checking","POLL-18",LocalDate.now().plusDays(6),"Nine visits were missed in the farm-margin route and need follow-up.",9,7));
  repo.insert("3",new DeskRecord.Input("Meadow route sample season","Survey coordinator north","Meadow plots","Reviewed","POLL-19",LocalDate.now().plusDays(10),"Three visits were uncovered, below the internal limit of five for this fictional route.",3,5));
  repo.insert("4",new DeskRecord.Input("Courtyard late season revisit","Survey coordinator west","Urban plots","Reported","POLL-21",LocalDate.now().plusDays(14),"Seven visits were missed in the late season sample.",7,5));
  repo.insert("5",new DeskRecord.Input("Orchard margin coverage","Survey coordinator desk","Farm margins","Checking","POLL-22",LocalDate.now().plusDays(18),"The orchard route missed ten visits during the reporting period.",10,7));
  repo.insert("6",new DeskRecord.Input("Hill meadow coverage review","Survey coordinator north","Meadow plots","Reviewed","POLL-23",LocalDate.now().plusDays(22),"Four visits were missed and the reviewer documented the scheduling change.",4,6));
  }};
 }
}
