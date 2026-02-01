package com.api.framework.util;

import org.aeonbits.owner.ConfigFactory;
import org.testng.ITestContext;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.AnalysisStrategy;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.ViewName;
import com.api.framework.config.Environment;
import com.api.framework.helper.CommonFunctions;

/**
 * Base test class for API automation framework
 */
public class BaseTest {
    public static ExtentReports extent;
    public static ExtentTest test;
    public ThreadLocal<ExtentTest> extenttest = new ThreadLocal<ExtentTest>();
    Environment env = ConfigFactory.create(Environment.class);
    CommonFunctions cf = new CommonFunctions();
    SlackIntegration slack;

    @BeforeSuite
    public void setUp() throws Exception {
        ExtentSparkReporter spark = new ExtentSparkReporter("HTMLReport/API_AutomationReport.html")
                .viewConfigurer().viewOrder()
                .as(new ViewName[] { ViewName.DASHBOARD, ViewName.CATEGORY, ViewName.TEST, ViewName.EXCEPTION })
                .apply();
        extent = new ExtentReports();

        extent.attachReporter(spark);
        extent.setSystemInfo("Product", env.productName());
        extent.setSystemInfo("Environment", env.environment());
        extent.setSystemInfo("User Name", env.userName());
        extent.setAnalysisStrategy(AnalysisStrategy.TEST);
        spark.loadXMLConfig("html-config.xml");
    }

    @AfterMethod
    public void getResult(ITestResult result) throws Exception {

        if (result.getStatus() == ITestResult.FAILURE) {
            test.log(Status.FAIL, MarkupHelper.createLabel(result.getName() + " Test case FAILED due to below issues:",
                    ExtentColor.RED));
            test.fail(result.getThrowable());

        } else if (result.getStatus() == ITestResult.SUCCESS) {
            test.log(Status.PASS, MarkupHelper.createLabel(result.getName() + " Test Case PASSED", ExtentColor.GREEN));

        } else {
            test.log(Status.SKIP,
                    MarkupHelper.createLabel(result.getName() + " Test Case SKIPPED", ExtentColor.ORANGE));
            test.skip(result.getThrowable());
        }
    }

    @AfterSuite
    public void tearDown(ITestContext context) throws Exception {
        extent.flush();
        int passed = context.getPassedTests().getAllResults().size();
        int failed = context.getFailedTests().getAllResults().size();
        int skipped = context.getSkippedTests().getAllResults().size();
        int total = passed + failed + skipped;
        
        if (env.enableSlackNotifications() && env.slackWebhookUrl() != null && !env.slackWebhookUrl().isEmpty()) {
            slack = new SlackIntegration(env.slackWebhookUrl(), env.slackChannel());
            slack.sendMessagetoSlack(slack.SlackMessagetosend(total, passed, failed, skipped));
        }
    }
}

