import utils.Helper;
import models.SampleModel;
import services.SampleService;

public class Main {
    public static void main(String[] args) {
        // Initialize the application
        System.out.println("Welcome to the Simple Java Project!");

        // Demonstrate the use of Helper class
        String original = "Hello, World!";
        String reversed = Helper.reverseString(original);
        System.out.println("Reversed String: " + reversed);

        // Create an instance of SampleModel
        SampleModel model = new SampleModel();
        model.setName("From user Name");
        System.out.println("SampleModel Name: " + model.getName());

        // Use SampleService to perform some business logic
        SampleService service = new SampleService();
        service.getSampleModelDescription(model);
        System.out.println(service.getSampleModelDescription(model));
    }
}