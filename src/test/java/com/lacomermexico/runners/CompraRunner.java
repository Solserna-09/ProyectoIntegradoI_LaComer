package com.lacomermexico.runners;




import io.cucumber.junit.CucumberOptions;
import lacomermexico.utils.BeforeSuite;
import lacomermexico.utils.DataToFeature;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.junit.runner.RunWith;

import java.io.IOException;



@CucumberOptions (features = "src/test/resources/features/compra.feature",
        tags= "@LaComer",
        glue = "com.lacomermexico.stepsDefinitions",
        snippets = CucumberOptions.SnippetType.CAMELCASE)
@RunWith(RunnerPersonalizado.class)
public class CompraRunner {
    @BeforeSuite
    public static void test() throws InvalidFormatException, IOException {
        DataToFeature.overrideFeatureFiles("./src/test/resources/features/compra.feature");
    }
}
