//package com.spicepay.reports;
//
//
//import com.aventstack.extentreports.ExtentReports;
//import com.aventstack.extentreports.ExtentTest;
//import com.aventstack.extentreports.reporter.ExtentSparkReporter;
//
//import com.spicepay.utils.EmailUtils;
//import org.apache.logging.log4j.LogManager;
//import org.apache.logging.log4j.Logger;
//import org.testng.ITestContext;
//import org.testng.ITestListener;
//import org.testng.ITestResult;
//
//import io.appium.java_client.AppiumDriver;
//
//import org.apache.commons.io.FileUtils;
//import java.io.File;
//
//public class ExtentReportListener<MobileElement> implements ITestListener {
//    public static final Logger logger = LogManager.getLogger(ExtentReportListener.class);
//    public static ExtentReports extent;
//    public static ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();
//
//    private static int totalTests = 0;
//    private static int passedTests = 0;
//    private static int failedTests = 0;
//    private static int skippedTests = 0;
//    private static StringBuilder emailBody = new StringBuilder();
//
//    // ExtentReports setup
//    static {
//        extent = new ExtentReports();
//        extent.attachReporter(new ExtentSparkReporter("C:\\Users\\chandan.gaun_spicemo\\eclipse-workspace\\SpicePay\\test-output\\ReportNew.html"));
//    }
//
//    @Override
//    public void onTestStart(ITestResult result) {
//        totalTests++;
//        ExtentTest test = extent.createTest(result.getMethod().getMethodName())
//                .assignCategory("Functional")
//                .assignAuthor("Chandan--Kumar");
//        extentTest.set(test);
//    }
//
//    @Override
//    public void onTestSuccess(ITestResult result) {
//        if (extentTest.get() != null) {
//            passedTests++;
//            extentTest.get().pass("Test passed");
//        } else {
//            System.err.println("ExtentTest is null in onTestSuccess.");
//        }
//    }
//
//    @Override
//    public void onTestFailure(ITestResult result) {
//        ExtentTest test = extentTest.get();
//        if (test != null) {
//            failedTests++;
//            test.fail(result.getThrowable());
//
//            // Capture screenshot for failed test
//               } else {
//            System.err.println("ExtentTest is null in onTestFailure.");
//        }
//    }
//
//    @Override
//    public void onTestSkipped(ITestResult result) {
//        if (extentTest.get() != null) {
//            skippedTests++;
//            extentTest.get().skip("Test skipped");
//        } else {
//            System.err.println("ExtentTest is null in onTestSkipped.");
//        }
//    }
//
//    @Override
//    public void onFinish(ITestContext context) {
//        // Add a summary to the report
//        double passPercentage = (totalTests == 0) ? 0 : ((double) passedTests / totalTests) * 100;
//        double failPercentage = (totalTests == 0) ? 0 : ((double) failedTests / totalTests) * 100;
//
//        extent.createTest("Test Summary")
//               .info("Total Tests: " + totalTests)
//               .info("Tests Passed: " + passedTests)
//               .info("Tests Failed: " + failedTests)
//               .info("Tests Skipped: " + skippedTests)
//               .info("Pass Percentage: " + String.format("%.2f", passPercentage) + "%")
//               .info("Fail Percentage: " + String.format("%.2f", failPercentage) + "%");
//
//     // Full HTML with the embedded pie chart showing passed, failed, and skipped tests
//        String pieChartHtml = "<html>\r\n"
//                + "  <head>\r\n"
//                + "    <script type=\"text/javascript\" src=\"https://www.gstatic.com/charts/loader.js\"></script>\r\n"
//                + "    <script type=\"text/javascript\">\r\n"
//                + "      google.charts.load('current', {'packages':['corechart']});\r\n"
//                + "      google.charts.setOnLoadCallback(drawChart);\r\n"
//                + "\r\n"
//                + "      function drawChart() {\r\n"
//                + "\r\n"
//                + "        var data = google.visualization.arrayToDataTable([\r\n"
//                + "          ['Test Status', 'Percentage'],\r\n"
//                + "          ['Passed', " + passedTests + "],\r\n"  // Using dynamic passedTests value
//                + "          ['Failed', " + failedTests + "],\r\n"  // Using dynamic failedTests value
//                + "          ['Skipped', " + skippedTests + "]\r\n" // Using dynamic skippedTests value
//                + "        ]);\r\n"
//                + "\r\n"
//                + "        var options = {\r\n"
//                + "          title: 'Test Results',\r\n"
//                + "          is3D: true,\r\n"
//                + "          pieSliceText: 'percentage',\r\n"
//                + "          tooltip: { trigger: 'selection' },\r\n"
//                + "          pieSliceTextStyle: { fontSize: 14, color: 'white' },\r\n"
//                + "          chartArea: { left: 10, top: 10, width: '100%', height: '100%' },\r\n"
//                + "          colors: ['#4CAF50', '#F44336', '#FFC107']\r\n"  // Color for Passed, Failed, Skipped
//                + "        };\r\n"
//                + "\r\n"
//                + "        var chart = new google.visualization.PieChart(document.getElementById('piechart'));\r\n"
//                + "        chart.draw(data, options);\r\n"
//                + "      }\r\n"
//                + "    </script>\r\n"
//                + "  </head>\r\n"
//                + "  <body>\r\n"
//                + "    <div id=\"piechart\" style=\"width: 900px; height: 700px; margin: auto;\"></div>\r\n"
//                + "  </body>\r\n"
//                + "</html>";
//
//
//        String barGraphHtml = "<script src=\"https://www.gstatic.com/charts/loader.js\"></script>" +
//               "<script type=\"text/javascript\">" +
//               "google.charts.load('current', {'packages':['corechart', 'bar']});" +
//               "google.charts.setOnLoadCallback(drawBarChart);" +
//               "function drawBarChart() {" +
//               "var data = google.visualization.arrayToDataTable([['Test Status', 'Count'], " +
//               "['Passed', " + passedTests + "], ['Failed', " + failedTests + "], ['Skipped', " + skippedTests + "]" +
//               "]);" +
//               "var options = {" +
//               "    title: 'Test Status Count'," +
//               "    chartArea: {width: '40%'}, " +
//               "    hAxis: {title: 'Count', minValue: 0, textStyle: {fontSize: 14}}, " + // Customize axes
//               "    vAxis: {title: 'Test Status', textStyle: {fontSize: 14}}, " +
//               "    colors: ['#4CAF50', '#F44336', '#FFC107'], " + // Use colors for the bars
//               "    bars: 'horizontal', " + // Make the bars horizontal
//               "    backgroundColor: '#f4f4f4', " + // Set background color
//               "    fontSize: 12" +  // Make the font size consistent and readable
//               "};" +
//               "var chart = new google.visualization.BarChart(document.getElementById('barchart'));" +
//               "chart.draw(data, options);" +
//               "}" +
//               "</script>" +
//               "<div id=\"barchart\" style=\"width: 600px; height: 400px; margin: auto;\"></div>";
//
//        // Attach the PieChart and BarGraph HTML to the report
//        extent.setSystemInfo("PieChart", pieChartHtml);
//        extent.setSystemInfo("BarGraph", barGraphHtml);
//
//        // Ensure the report is completely written
//        extent.flush();
//
//        // Prepare email with final report
//        String reportPath = "C:\\Users\\chandan.gaun_spicemo\\eclipse-workspace\\SpicePay\\test-output\\ReportNew.html";
//        File reportFile = new File(reportPath);
//
//        if (reportFile.exists()) {
//            // Send final email with attached report and failure details (if any)
//            if (failedTests > 0) {
//                EmailUtils.sendEmailWithAttachments("Test Execution Report",
//                        "Some tests have failed. Please find the attached report and failure details.",
//                        reportPath, null);
//            } else {
//                EmailUtils.sendEmailWithAttachments("Test Execution Report",
//                        "All tests have passed. Please find the attached report.",
//                        reportPath, null);
//            }
//        } else {
//            logger.error("Report file does not exist: " + reportPath);
//        }
//    }
//
//    // Return the current ExtentTest instance
//    public static ExtentTest getExtentTest() {
//        return extentTest.get();
//    }
//
//    // Helper method to capture a screenshot (assumes WebDriver instance is available)
//       }
