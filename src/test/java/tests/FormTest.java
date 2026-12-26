package tests;

import base.BaseTest;
import functionality.FormFunctionality;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.DBReader;
import org.testng.SkipException;
import utils.ExcelReader;
import java.util.Map;

public class FormTest extends BaseTest {
    // WHY extends BaseTest: inherits driver, browser launch, URL open, close

    @Test(priority = 1, groups = {"smoke", "regression"})
    public void validUserTest() {
        Map<String, String> data = DBReader.getDataByTC("TC01");
        //System.out.println("DB DATA = " + data);
        FormFunctionality form = new FormFunctionality(driver);
        // WHY: check Test Manager flag first; No means skip this test
        if ("No".equalsIgnoreCase(ExcelReader.getExecutionMap().get("TC01"))) {
            throw new SkipException("TC01 Execution = No in Test Manager");
        }
        System.out.println("TC01 Reports flag = " + ExcelReader.getReportsMap().get("TC01"));
        form.fillForm(data.get("firstName"), data.get("lastName"),
                data.get("email"), data.get("mobile"));
        form.submitForm();
        Assert.assertEquals(form.getSuccessTitle(), "Thanks for submitting the form");
    }

    @Test(priority = 2, groups = {"regression"})
    public void invalidUserTest() {
        Map<String, String> data = DBReader.getDataByTC("TC03");
        FormFunctionality form = new FormFunctionality(driver);
        // WHY: check Test Manager flag first; No means skip this test
        if ("No".equalsIgnoreCase(ExcelReader.getExecutionMap().get("TC03"))) {
            throw new SkipException("TC01 Execution = No in Test Manager");
        }
        System.out.println("TC03 Reports flag = " + ExcelReader.getReportsMap().get("TC03"));
        form.fillForm(data.get("firstName"), data.get("lastName"),
                data.get("email"), data.get("mobile"));
        form.submitForm();
        Assert.assertTrue(driver.getCurrentUrl().contains("automation-practice-form"));
    }
}