/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/EmptyTestNGTest.java to edit this template
 */
package datastoragepart3;

import static org.testng.Assert.*;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 *
 * @author RC_Student_Lab
 */
public class LoginHelperNGTest {
    
    public LoginHelperNGTest() {
    }

    @BeforeClass
    public static void setUpClass() throws Exception {
    }

    @AfterClass
    public static void tearDownClass() throws Exception {
    }

    @BeforeMethod
    public void setUpMethod() throws Exception {
    }

    @AfterMethod
    public void tearDownMethod() throws Exception {
    }

    /**
     * Test of userNameCheck method, of class LoginHelper.
     */
    @Test
    public void testUserNameCheck() {
        System.out.println("userNameCheck");
        String username = "";
        LoginHelper instance = new LoginHelper();
        boolean expResult = false;
        boolean result = instance.userNameCheck(username);
        assertEquals(result, expResult);
        // TODO review the generated test code and remove the default call to fail.
//        fail("The test case is a prototype.");
    }

    /**
     * Test of passwordCheck method, of class LoginHelper.
     */
    @Test
    public void testPasswordCheck() {
        System.out.println("passwordCheck");
        String password = "";
        LoginHelper instance = new LoginHelper();
        boolean expResult = false;
        boolean result = instance.passwordCheck(password);
        assertEquals(result, expResult);
        // TODO review the generated test code and remove the default call to fail.
//        fail("The test case is a prototype.");
    }

    /**
     * Test of cellphoneNumberCheck method, of class LoginHelper.
     */
    @Test
    public void testCellphoneNumberCheck() {
        System.out.println("cellphoneNumberCheck");
        String cellphoneNumber = "";
        LoginHelper instance = new LoginHelper();
        boolean expResult = false;
        boolean result = instance.cellphoneNumberCheck(cellphoneNumber);
        assertEquals(result, expResult);
        // TODO review the generated test code and remove the default call to fail.
//        fail("The test case is a prototype.");
    }

    /**
     * Test of Registration method, of class LoginHelper.
     */
    @Test
    public void testRegistration() {
        System.out.println("Registration");
        LoginHelper instance = new LoginHelper();
        instance.Registration();
        // TODO review the generated test code and remove the default call to fail.
//        fail("The test case is a prototype.");
    }

    /**
     * Test of Login method, of class LoginHelper.
     */
    @Test
    public void testLogin() {
        System.out.println("Login");
        LoginHelper instance = new LoginHelper();
        instance.Login();
        // TODO review the generated test code and remove the default call to fail.
//        fail("The test case is a prototype.");
    }

    /**
     * Test of sendMessage method, of class LoginHelper.
     */
    @Test
    public void testSendMessage() {
        System.out.println("sendMessage");
        LoginHelper instance = new LoginHelper();
        instance.sendMessage();
        // TODO review the generated test code and remove the default call to fail.
//        fail("The test case is a prototype.");
    }

    /**
     * Test of checkMessageId method, of class LoginHelper.
     */
    @Test
    public void testCheckMessageId() {
        System.out.println("checkMessageId");
        LoginHelper instance = new LoginHelper();
        String expResult = "";
        String result = instance.checkMessageId();
        assertEquals(result, expResult);
        // TODO review the generated test code and remove the default call to fail.
//        fail("The test case is a prototype.");
    }

    /**
     * Test of createMessageHash method, of class LoginHelper.
     */
    @Test
    public void testCreateMessageHash() {
        System.out.println("createMessageHash");
        String messageId = "";
        int messageNum = 0;
        String message = "";
        LoginHelper instance = new LoginHelper();
        String expResult = "";
        String result = instance.createMessageHash(messageId, messageNum, message);
        assertEquals(result, expResult);
        // TODO review the generated test code and remove the default call to fail.
//        fail("The test case is a prototype.");
    }

    /**
     * Test of returnTotalMessages method, of class LoginHelper.
     */
    @Test
    public void testReturnTotalMessages() {
        System.out.println("returnTotalMessages");
        LoginHelper instance = new LoginHelper();
        int expResult = 0;
        int result = instance.returnTotalMessages();
        assertEquals(result, expResult);
        // TODO review the generated test code and remove the default call to fail.
//        fail("The test case is a prototype.");
    }

    /**
     * Test of printMessages method, of class LoginHelper.
     */
    @Test
    public void testPrintMessages() {
        System.out.println("printMessages");
        LoginHelper instance = new LoginHelper();
        instance.printMessages();
        // TODO review the generated test code and remove the default call to fail.
//        fail("The test case is a prototype.");
    }

    /**
     * Test of messageManagement method, of class LoginHelper.
     */
    @Test
    public void testMessageManagement() {
        System.out.println("messageManagement");
        LoginHelper instance = new LoginHelper();
        instance.messageManagement();
        // TODO review the generated test code and remove the default call to fail.
//        fail("The test case is a prototype.");
    }

    /**
     * Test of searchById method, of class LoginHelper.
     */
    @Test
    public void testSearchById() {
        System.out.println("searchById");
        LoginHelper instance = new LoginHelper();
        instance.searchById();
        // TODO review the generated test code and remove the default call to fail.
//        fail("The test case is a prototype.");
    }

    /**
     * Test of deleteMessageByHash method, of class LoginHelper.
     */
    @Test
    public void testDeleteMessageByHash() {
        System.out.println("deleteMessageByHash");
        LoginHelper instance = new LoginHelper();
        instance.deleteMessageByHash();
        // TODO review the generated test code and remove the default call to fail.
//        fail("The test case is a prototype.");
    }

    /**
     * Test of searchMessage method, of class LoginHelper.
     */
    @Test
    public void testSearchMessage() {
        System.out.println("searchMessage");
        String keyword = "";
        LoginHelper instance = new LoginHelper();
        instance.searchMessage(keyword);
        // TODO review the generated test code and remove the default call to fail.
//        fail("The test case is a prototype.");
    }

    /**
     * Test of searchMessagesByRecipient method, of class LoginHelper.
     */
    @Test
    public void testSearchMessagesByRecipient() {
        System.out.println("searchMessagesByRecipient");
        LoginHelper instance = new LoginHelper();
        instance.searchMessagesByRecipient();
        // TODO review the generated test code and remove the default call to fail.
//        fail("The test case is a prototype.");
    }
    
}
