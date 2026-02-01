package com.api.framework.util;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.CodeLanguage;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

/**
 * Utility class for reporting
 */
public class ReportUtils {

    public static void logResponse(ExtentTest test, String resBody, boolean statusFlag) {
        if (statusFlag) {
            test.log(Status.PASS, MarkupHelper.createLabel("RESPONSE", ExtentColor.BLUE));
            test.pass(MarkupHelper.createCodeBlock(resBody, CodeLanguage.JSON));
            System.out.println("Passed");
        } else {
            test.log(Status.FAIL, MarkupHelper.createLabel("RESPONSE", ExtentColor.BLUE));
            test.fail(MarkupHelper.createCodeBlock(resBody, CodeLanguage.JSON));
            System.out.println("Failed");
        }
    }

}

