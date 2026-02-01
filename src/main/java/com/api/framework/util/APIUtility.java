package com.api.framework.util;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Scanner;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import io.restassured.RestAssured;
import io.restassured.config.LogConfig;
import io.restassured.filter.log.LogDetail;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

/**
 * Utility class for API request execution and logging
 */
public class APIUtility {

    public final static String POST = "POST";
    public final static String PUT = "PUT";
    public final static String PATCH = "PATCH";
    public final static String GET = "GET";
    public final static String DELETE = "DELETE";

    public static Response executeRequestAndLogCurl(String method, RequestSpecification request, ExtentTest test) {

        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        PrintStream printStream = new PrintStream(outputStream);
        RestAssured.config = RestAssured.config().logConfig(LogConfig.logConfig().defaultStream(printStream));
        request = request.filter(new RequestLoggingFilter(LogDetail.ALL, true, printStream));

        Response res = null;

        switch (method) {
        case "GET":
            res = request.get();
            break;

        case "POST":
            res = request.post();
            break;

        case "PATCH":
            res = request.patch();
            break;

        case "PUT":
            res = request.put();
            break;

        case "DELETE":
            res = request.delete();
            break;
        }

        String reqMethod = parseValue(outputStream.toString(), "Request method:");
        String url = parseValue(outputStream.toString(), "Request URI:");
        String headers = parseHeaders(outputStream.toString());
        String body = parseBody(outputStream.toString());

        test.log(Status.PASS, MarkupHelper.createLabel("REQUEST DETAILS", ExtentColor.ORANGE));
        test.info("URL   : " + url + "<br>" + "Method: " + reqMethod + "<br>" + "Header: " + headers + "<br>"
                + "Body  : " + body + "<br>" + "Curl  : " + generateCurlCommand(reqMethod, url, headers, body));

        return res;
    }

    public static Response executeGetRequestAndLogCurl(RequestSpecification request, ExtentTest test) {

        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        PrintStream printStream = new PrintStream(outputStream);
        RestAssured.config = RestAssured.config().logConfig(LogConfig.logConfig().defaultStream(printStream));
        request = request.filter(new RequestLoggingFilter(LogDetail.ALL, true, printStream));

        Response res = request.get();

        String method = parseValue(outputStream.toString(), "Request method:");
        String url = parseValue(outputStream.toString(), "Request URI:");
        String headers = parseHeaders(outputStream.toString());
        String body = parseBody(outputStream.toString());

        test.log(Status.PASS, MarkupHelper.createLabel("REQUEST DETAILS", ExtentColor.BLUE));
        test.info("URL   : " + url + "<br>" + "Method: " + method + "<br>" + "Header: " + headers + "<br>" + "Body  : "
                + body + "<br>" + "Curl  : " + generateCurlCommand(method, url, headers, body));

        return res;
    }

    public static Response executePostRequestAndLogCurl(RequestSpecification request, ExtentTest test) {

        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        PrintStream printStream = new PrintStream(outputStream);
        RestAssured.config = RestAssured.config().logConfig(LogConfig.logConfig().defaultStream(printStream));
        request = request.filter(new RequestLoggingFilter(LogDetail.ALL, true, printStream));

        Response res = request.post();

        String method = parseValue(outputStream.toString(), "Request method:");
        String url = parseValue(outputStream.toString(), "Request URI:");
        String headers = parseHeaders(outputStream.toString());
        String body = parseBody(outputStream.toString());

        test.log(Status.INFO, MarkupHelper.createLabel("REQUEST DETAILS", ExtentColor.ORANGE));
        test.info("URL   : " + url + "<br>" + "Method: " + method + "<br>" + "Header: " + headers + "<br>" + "Body  : "
                + body + "<br>" + "Curl  : " + generateCurlCommand(method, url, headers, body));

        return res;
    }

    public static String generateCurlCommand(String method, String url, String headers, String body) {
        StringBuilder curlCommand = new StringBuilder();

        curlCommand.append("curl ");

        if (method != null) {
            curlCommand.append("-X ").append(method).append(" ");
        }

        if (url != null) {
            curlCommand.append("'").append(url).append("' ");
        }

        if (headers != null && !headers.isEmpty()) {
            curlCommand.append(headers).append(" ");
        }

        if (body != null && !body.isEmpty()) {
            curlCommand.append(body).append(" ");
        }

        return curlCommand.toString().trim();
    }

    public static String parseValue(String input, String key) {
        int startIndex = input.indexOf(key);
        if (startIndex != -1) {
            int endIndex = input.indexOf("\n", startIndex);
            if (endIndex != -1) {
                return input.substring(startIndex + key.length(), endIndex).trim();
            }
        }
        return "<none>";
    }

    public static String parseHeaders(String input) {
        StringBuilder headers = new StringBuilder();
        String headerPrefix = "Headers:";
        String line;
        boolean insideHeaders = false;
        Scanner scanner = new Scanner(input);
        while (scanner.hasNextLine()) {
            line = scanner.nextLine().trim();
            if (line.startsWith(headerPrefix)) {
                insideHeaders = true;
                continue;
            }
            if (insideHeaders) {
                if (!line.contains("<none>")) {
                    if (line.isEmpty() || line.contains("Cookies") || line.contains("Body")) {
                        break;
                    }
                    headers.append("-H '").append(line).append("' ");
                }
            }
        }
        scanner.close();
        return headers.toString().replace("=", ":");
    }

    public static String parseBody(String input) {
        StringBuilder body = new StringBuilder();
        String headerPrefix = "Body:";
        String line;
        boolean insideHeaders = false;
        body.append("-d '");
        Scanner scanner = new Scanner(input);
        while (scanner.hasNextLine()) {
            line = scanner.nextLine().trim();
            if (line.startsWith(headerPrefix)) {
                insideHeaders = true;
                continue;
            }
            if (insideHeaders) {
                if (!line.contains("<none>")) {
                    if (line.isEmpty()) {
                        break;
                    }
                    body.append(line);
                }
            }
        }
        body.append("' ");
        scanner.close();

        if (body.toString().trim().equals("-d ''")) {
            return "";
        }
        return body.toString().trim();
    }
}

