
package assignemnet.prog6112.st10482769;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class Series {


    private final Scanner sc = new Scanner(System.in);
    private final List<SeriesModel> memory = new ArrayList<>();

  //menu
    public void welcomeScreen() {
        System.out.println("LATEST SERIES - 2025");
        System.out.println("********************************");
        System.out.print("Enter (1) to launch menu or any other key to exit\n> ");
        String choice = sc.nextLine().trim();
        if ("1".equals(choice)) {
            menuLoop();
        } else {
            ExitSeriesApplication();
        }
    }
//menu write out
    private void menuLoop() {
        while (true) {
            System.out.println();
            System.out.println("Please select one of the following menu items:");
            System.out.println("(1) Capture a new series.");
            System.out.println("(2) Search for a series.");
            System.out.println("(3) Update series age restriction");
            System.out.println("(4) Delete a series.");
            System.out.println("(5) Print series report - 2025");
            System.out.println("(6) Exit Application.");
            System.out.print("> ");
//menu options working side
            String input = sc.nextLine().trim();
            switch (input) {
                case "1":
                    CaptureSeries();
                    break;
                case "2": 
                    SearchSeries(); 
                    break;
                case "3":
                    UpdateSeries(); 
                    break;
                case "4": 
                    DeleteSeries();
                    break;
                case "5":
                    SeriesReport(); 
                    break;
                case "6": 
                    ExitSeriesApplication(); 
                    return;
                default:
                    System.out.println("Invalid option. Please choose 1-6.");
            }
            if (!returnToMenuPrompt()) return; // exit if user does not choose to continue
        }
    }

    private boolean returnToMenuPrompt() {
        System.out.print("\nEnter (1) to launch menu or any other key to exit\n> ");
        String again = sc.nextLine().trim();
        return "1".equals(again);
    }

  //capture the series data
    public void CaptureSeries() {
        System.out.println("\nCAPTURE A NEW SERIES");
        System.out.println("************************");
//id system to be unique
        String id;
        while (true) {
            System.out.print("Enter the series id: ");
            id = sc.nextLine().trim();
            if (id.isEmpty()) 
            {
                System.out.println("Series id cannot be empty.");
                continue;
            }
            if 
                    (findById(id) != null) 
            {
                System.out.println("A series with id " + id + " already exists. Please enter a different id.");
                continue;
            }
            break;
        }

        System.out.print("Enter the series name: ");
        String name = sc.nextLine().trim();

        int age = readValidAge();              
        int episodes = readPositiveInt("Enter the number of episodes for " + (name.isEmpty() ? "this series" : name) + ": ");

        memory.add(new SeriesModel(id, name, String.valueOf(age), String.valueOf(episodes)));
        System.out.println("Series processed successfully!!!");
    }
//finder for series
    public void SearchSeries() {
        System.out.print("\nEnter the series id to search: ");
        String id = sc.nextLine().trim();
        SeriesModel s = findById(id);

        if (s == null) {
            System.out.println("\nSeries with Series Id: " + id + " was not found!");
            
            return;
        }
//caputre menu
        System.out.println("\n-----------------------------");
        System.out.println("SERIES ID: " + s.SeriesId);
        System.out.println("SERIES NAME: " + s.SeriesName);
        System.out.println("SERIES AGE RESTRICTION: " + s.SeriesAge);
        System.out.println("SERIES NUMBER OF EPISODES: " + s.SeriesNumberOfEpisodes);
        System.out.println("-----------------------------");
    }
//update the tv series
    public void UpdateSeries() {
        System.out.print("\nEnter the series id to update: ");
        String id = sc.nextLine().trim();
        SeriesModel s = findById(id);

        if (s == null) {
            System.out.println("Series with Series Id: " + id + " was not found!");
            
            return;
        }

        System.out.print("Enter the series name: ");
        s.SeriesName = sc.nextLine().trim();

        s.SeriesAge = String.valueOf(readValidAge());
        s.SeriesNumberOfEpisodes = String.valueOf(readPositiveInt("Enter the number of episodes: "));

        System.out.println("Series " + id + " updated successfully.");
    }
//deteltion process for a series
    public void DeleteSeries() {
        System.out.print("\nPlease Enter the series id to delete: ");
        String id = sc.nextLine().trim();
        SeriesModel s = findById(id);

        if (s == null) {
            System.out.println("Series with  the Series Id: " + id + " was not found!");
            return;
        }

        System.out.print("Are you sure you want to delete series " + id + " from the system? Yes (y) to delete: ");
        String confirm = sc.nextLine().trim();
        if (confirm.equalsIgnoreCase("y")) 
        {
            memory.remove(s);
            System.out.println("\nSeries with Series Id: " + id + " WAS deleted!");
        } else {
            System.out.println("\nDeletion cancelled.");
        }
    }
//view for all sereis captured
    public void SeriesReport() {
        System.out.println("\n==================== SERIES REPORT - 2025 ====================");
        if (memory.isEmpty()) {
            System.out.println("No series captured yet.");
        } else {
            int i = 1;
            for (SeriesModel s : memory) {
                System.out.println("Series " + i++);
                System.out.println("------------------------------------------------------------");
                System.out.println("SERIES ID: " + s.SeriesId);
                System.out.println("SERIES NAME: " + s.SeriesName);
                System.out.println("SERIES AGE RESTRICTION: " + s.SeriesAge);
                System.out.println("NUMBER OF EPISODES: " + s.SeriesNumberOfEpisodes);
                System.out.println("------------------------------------------------------------\n");
            }
        }
        System.out.println("==============================================================");
    }

    public void ExitSeriesApplication() {
        System.out.println("\nExiting application.Goodbye!");
    }

    //age verification
    private int readValidAge() {
        while (true) {
            System.out.print("Enter the Series age restriction: ");
            String input = sc.nextLine().trim();

            // Non-number check
            try {
                int age = Integer.parseInt(input);
                if (age < 2 || age > 18) 
                {
                    
                    System.out.println("You have entered an incorrect series age!!!");
                    System.out.print("Please re-enter the series age Restrication ");
                    
                } else {
                    return age;
                }
            } catch (NumberFormatException e) {
                System.out.println("You have entered an incorrect series age!!!");
                System.out.print("Please re-enter the Series age Restriction ");
            }
        }
    }

    private int readPositiveInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();
            try {
                int n = Integer.parseInt(input);
                if (n <= 0) {
                    System.out.println("Please enter a positive number.");
                } else {
                    return n;
                }
            } catch (NumberFormatException e) {
                System.out.println("Numbers only");
            }
        }
    }

    private SeriesModel findById(String id) {
        for (SeriesModel s : memory) {
            if 
                    (s.SeriesId.equalsIgnoreCase(id)) 
                return s;
        }
        return null;
    }
}
