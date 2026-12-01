
package demo;

import java.net.MalformedURLException;

public class App {

    public void getGreeting() throws InterruptedException, MalformedURLException {

        System.setProperty(
            "java.util.logging.config.file",
            "logging.properties"
        );

        TestCases tests = new TestCases();

        try {
            // TC01 - Verify Stack Overflow Homepage URL
            tests.testCase01();

            // TC02 - Search Python List Comprehension
            tests.testCase02();

            // TC03 - Verify JavaScript Tag Filtering
            tests.testCase03();

            // TC04 - Verify Sorting by Score
            tests.testCase04();

        } finally {
            // Close browser after test execution
            tests.endTest();
        }
    }

    public static void main(String[] args)
            throws InterruptedException, MalformedURLException {

        new App().getGreeting();
    }
}
