package Utility;


import Base.BaseClass;
import com.aventstack.chaintest.plugins.ChainTestListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ChainTestReportListenerManager extends BaseClass implements ITestListener {

    public void onTestStart(ITestResult result) {
        ChainTestListener.log("Started Test Execution : " + result.getTestClass().getName() + " - " + result.getMethod().getMethodName());
    }

    public void onTestSuccess(ITestResult result) {
        ChainTestListener.log(result.getName() + " : Test case Passed");
    }

    public void onTestFailure(ITestResult result) {
        ChainTestListener.log(result.getName() + " : Test case Failed");
    }

    public void onTestSkipped(ITestResult result) {
        ChainTestListener.log(result.getName() + " : Test case Skipped");
     }


}
