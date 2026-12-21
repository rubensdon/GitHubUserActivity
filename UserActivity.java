import java.io.IOException;
import java.net.URISyntaxException;
import java.net.http.HttpResponse;
import java.util.List;

public class UserActivity {


    public static void main(String[] args) throws URISyntaxException, IOException, InterruptedException {
        if (args.length < 1) {
            System.out.println("nome nao informado");
            return;
        }
        String username = args[0];
        ApiClient apiClient = new ApiClient();

        HttpResponse<String> response = apiClient.chamada(username);

        if (response.statusCode() != 200) {
            
            System.out.println("Error: " + response.statusCode());

        } else {
            String json = response.body();
            List<String> activities = JsonParse.parse(json);

            System.out.println("Events:");
            System.out.println(response.body());
            for (String activity : activities) {
                System.out.println("- " + activity);
            }
        }
    }
}
