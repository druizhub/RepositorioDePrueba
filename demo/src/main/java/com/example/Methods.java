package com.example;

import javax.imageio.ImageIO;
import org.json.JSONArray;
import org.json.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.HasAuthentication;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import java.awt.Rectangle;
import java.awt.Toolkit;
import java.awt.Robot;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.logging.FileHandler;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;
import java.util.function.Predicate;

public class Methods {

    public static String createFolder(){
        LocalDate date = LocalDate.now();
        LocalTime time = LocalTime.now();
        File path = new File(System.getProperty("user.dir")+"/Evidences/Evidence "+date+" "+time.getHour()+"-"+time.getMinute()+"-"+time.getSecond());
        File logPath = new File(System.getProperty("user.dir")+"/Evidences/Logs");
        logPath.mkdirs();

        if (!path.exists()) {
            if (path.mkdirs()) {
                log("Successfully created directory: " + path.getAbsolutePath());
            } else {
                log("Error in create the directory: " + path.getAbsolutePath());
            }
        } else {
            log("Directory already exist: " + path.getAbsolutePath());
        }
        return path.getAbsolutePath();
    }

    public static void takeScreenshot(String folder){
        LocalTime time = LocalTime.now();
        try {
            Thread.sleep(120);
            Robot r = new Robot();
            String path = folder+"\\Screentshot "+time.getHour()+"-"+time.getMinute()+"-"+time.getSecond()+".jpg";
            Rectangle capture = new Rectangle(Toolkit.getDefaultToolkit().getScreenSize());
            BufferedImage Image = r.createScreenCapture(capture);
            ImageIO.write(Image, "jpg", new File(path));
            log("Screenshot saved in: " + path);
        }
        catch (Exception ex) {
            System.out.println("Error "+ex);
        }
    }

    public static void result (String folder, String text) {
        try {
            // Create a File object to represent the file.
            File file = new File(folder+"\\Result.txt");

            // Create a FileWriter object to write to the file.
            FileWriter writer = new FileWriter(file);

            // Write the content to the file.
            writer.write(text);
            Methods.log("It was successfully created using Java code.");

            // Close the writer.
            writer.close();
            log("The file has been successfully created and written.");
            log(file.getAbsolutePath());

        } catch (IOException e) {
            log("An error occurred while creating or writing the file.");
            System.out.println("Error "+e);
        }
    }

    public static void log(String text){
        Logger logger = Logger.getLogger("log");
        LocalDate date = LocalDate.now();

        try {
            FileHandler fh = new FileHandler(System.getProperty("user.dir")+"/Evidences/Logs/log "+date+".txt", true);
            logger.addHandler(fh);
            SimpleFormatter formatter = new SimpleFormatter();
            fh.setFormatter(formatter);
            logger.info(text);
            fh.close();
        } catch (SecurityException | IOException e) {
            System.out.println("Error log "+e);
        }

    }

    public boolean loginFlow() throws InterruptedException{
        String folder= Methods.createFolder();
        log("**************************LOGIN FLOW****************************************************************************************************************");
        LocalTime time = LocalTime.now();
        long startTime = System.nanoTime();
        log("The test case started at: "+time.getHour()+":"+time.getMinute()+":"+time.getSecond());

        WebDriver driver = new ChromeDriver();
        Predicate<URI> uriPredicate = uri -> uri.getHost().contains("dev.elpalaciodehierro.com");
        ((HasAuthentication) driver).register(uriPredicate, () -> new org.openqa.selenium.UsernameAndPassword(
                "storefront", "7A34E7I")
        );
        driver.get("https://dev.elpalaciodehierro.com");

        boolean status = false;
        String [] dataJson = json();
        String mail = dataJson[0]; System.out.println("The Mail is : "+mail);
        String pass = dataJson[1]; System.out.println("The Password is : "+pass);
        String name = dataJson[2]; System.out.println("The Name is : "+name);

        driver.manage().window().maximize();
        takeScreenshot(folder);
        Thread.sleep(3000);
        
        try {
            WebElement link = driver.findElement(By.partialLinkText("INICIAR SESIÓN"));
            log("The object was found");
            link.click();
            Thread.sleep(1000);
            link = driver.findElement(By.name("dwfrm_profile_login_email"));
            log("The object was found using the name");
            link.click();
            link.sendKeys(mail);
            Thread.sleep(1000);
            takeScreenshot(folder);
            link = driver.findElement(By.name("dwfrm_profile_login_password"));
            log("The object was found using the name");
            link.click();
            link.sendKeys(pass);
            takeScreenshot(folder);
            link.submit();
            Thread.sleep(1000);
            takeScreenshot(folder);
            Thread.sleep(3000);

        long endTime = System.nanoTime();
        long duration = (endTime - startTime);
        String result =  "Test case successfully completed with a duration of: " + duration / 1_000_000 + " ms";
        result(folder, result);
        log(result);
        log("*****************************RESULT LOGIN FLOW********************************************************************************************************");
        status=true;
        }       catch (Exception e) {
            log("Fail in the flow: "+e);
            log("*****************************RESULT LOGIN FLOW********************************************************************************************************");
            status=false;
        }
        return status;
    }
    
    public static boolean registerAccount() {
          log("****************************LOGIN REGISTER ACCOUNT***********************************************************************************");

          String [] dataJson = json();
          String mail = dataJson[0]; System.out.println("The Mail is : "+mail);
          String pass = dataJson[1]; System.out.println("The Password is : "+pass);
          String name = dataJson[2]; System.out.println("The Name is : "+name);


          LocalTime time = LocalTime.now();
          long startTime = System.nanoTime();
          String folder= Methods.createFolder();
          log("The test case started at: "+time.getHour()+":"+time.getMinute()+":"+time.getSecond());
          WebDriver driver = new ChromeDriver();
          driver.get("https://www.amazon.com");

          driver.manage().window().maximize();
          takeScreenshot(folder);
          try {
              WebElement element = driver.findElement(By.id("nav-link-accountList"));
              log("The object was found using the short ID");
              element.click();
              Thread.sleep(1000);
              takeScreenshot(folder);
              element = driver.findElement(By.id("ap_email_login"));
              element.sendKeys(mail);
              Thread.sleep(1000);
              takeScreenshot(folder);
              element = driver.findElement(By.id("continue"));
              element.click();
              takeScreenshot(folder);
              Thread.sleep(2000);
              element = driver.findElement(By.xpath("//input[@aria-labelledby='intention-submit-button-announce']"));
              element.click();
              Thread.sleep(1000);
              element = driver.findElement(By.id("ap_customer_name"));
              element.sendKeys(name);
              Thread.sleep(1000);
              takeScreenshot(folder);
              element = driver.findElement(By.id("ap_password"));
              element.sendKeys(pass);
              Thread.sleep(500);
              takeScreenshot(folder);
              element = driver.findElement(By.id("ap_password_check"));
              element.sendKeys(pass);
              Thread.sleep(500);
              takeScreenshot(folder);
              element = driver.findElement(By.id("continue"));
              element.click();
              Thread.sleep(1000);
              takeScreenshot(folder);
              element = driver.findElement(By.id("cvf-input-code"));
              element.sendKeys("123456");
              Thread.sleep(500);
              takeScreenshot(folder);
              element = driver.findElement(By.xpath("//input[@aria-describedby='legalTextRow']"));
              element.click();
              Thread.sleep(1000);
              takeScreenshot(folder);

              try {
                  element = driver.findElement(By.xpath("//div[contains(text(),'Código no válido. Comprueba tu código e inténtalo nuevamente.')]"));
                  element.click();
                  System.out.println("The intent of creation account was successfully.");
                  long endTime = System.nanoTime();
                  long duration = (endTime - startTime);
                  String result =  "Flow of registry completed with a duration of: " + duration / 1_000_000 + " ms";
                  result(folder, result);
                  log(result);
                  System.out.println(result);
                  return true;
              } catch (Exception e) {
                  String result = "The account could not be created by the next reason "+e;
                  result(folder, result);
                  log(result);
                  log("*************************RESULT REGISTER ACCOUNT**************************************************************************************************");
                  System.out.println(result);
                  return false;
              }

          }
          catch (Exception e) {
              log("Fail in the flow: "+e);
              System.out.println("Fail in the registered flow: "+e);
              return false;
          }

      }

    @Override
    public String toString() {
        return "Methods []";
    }

    public static String[] json() {
        String name = "";
        String mail = "";
        String pass = "";
        try {
            String file = System.getProperty("user.dir") + "/demo/src/sources/data.json";
            String data = new String(Files.readAllBytes(Path.of(file)));
            JSONArray jsonArray = new JSONArray(data);

            for (int i = 0; i < jsonArray.length(); i++) {

                String str = jsonArray.get(i).toString();
                JSONObject object1 = new JSONObject(str);

                name = object1.getString("name");
                mail = object1.getString("mail");
                pass = object1.getString("pass");
            }
        } catch (Exception e) {
            System.out.println(e + "");
        }
        return new String[] {mail, pass, name};
    }
}