package cucmberOptions;
import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;


@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
            features = "src/test/java/features/UserOpenChrome.feature",
            glue = "stepDefinitions",
            monochrome = true,
            plugin = {"html:target/cucumber.html","json:target/cucumber.json"},
            tags = "@First or @Learning"
    )
public class TestRunner{

}


