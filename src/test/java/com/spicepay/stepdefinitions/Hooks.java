package com.spicepay.stepdefinitions;

import com.aventstack.extentreports.service.ExtentService;
import io.cucumber.java.*;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class Hooks {

    private final TestContext context;
    public static int total=0;
    public static int pass=0;
    public static int fail=0;
    public static int skipped=0;

    public Hooks() {
        this.context = TestContext.getInstance();  // ← FIXED
    }

    @BeforeAll
    public static  void setReportInfo(){
//        ExtentService.getInstance().setSystemInfo("Tester: ","Chandan Gaun");
        ExtentService.getInstance().setSystemInfo("Project : ","Spice Pay");
    }

    @Before
    public void before(Scenario scenario) {
        context.setScenario(scenario);
        context.initializePages();
        System.out.println("=== Scenario Started: " + scenario.getName() + " ===");

    }

    @After
    public void after(Scenario scenario) {

        total++;
        switch (scenario.getStatus()){
            case PASSED :
                pass++;
                break;
            case FAILED:
                fail++;
                break;
            case  SKIPPED:
                skipped++;
                break;
        }



        if (scenario.isFailed()) {
            try {
                byte[] screenshot = ((TakesScreenshot) context.getDriver())
                        .getScreenshotAs(OutputType.BYTES);
                scenario.attach(screenshot, "image/png", "Failure Screenshot");
            } catch (Exception ignored) { }
        }
        System.out.println("=== Scenario Finished: " + scenario.getName() + " ===");
    }



}
