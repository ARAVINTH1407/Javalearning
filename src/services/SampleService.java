package services;

import models.SampleModel;

public class SampleService {
    
    public void processSampleModel(SampleModel model) {
        // Business logic to process the SampleModel instance
        // For example, you could validate the model or perform some calculations
    }
    
    public String getSampleModelDescription(SampleModel model) {
        // Returns a description of the SampleModel instance
        return "SampleModel with ID: " + model.getAge() + " and Name: " + model.getName();
    }
}