package utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.time.Duration;
import java.util.Properties;

public class DriverFactory {

    private static WebDriver driver;
    static Properties properties = new Properties();

    // ---- load properties (classpath first, then filesystem) ----
    static {
        loadProperties();
    }

    private static void loadProperties() {
        try {
            // 1) Try classpath (recommended: put config.properties in src/test/resources or src/main/resources)
            InputStream is = Thread.currentThread()
                    .getContextClassLoader()
                    .getResourceAsStream("config.properties");

            if (is == null) {
                // 2) Fallback: try from project root
                String rootPath = System.getProperty("user.dir");
                File file = new File(rootPath, "config.properties");
                if (file.exists()) {
                    is = new FileInputStream(file);
                }
            }

            if (is != null) {
                properties.load(is);
                is.close();
            } else {
                System.err.println("[WARN] config.properties not found on classpath or project root. Using defaults.");
            }
        } catch (Exception e) {
            System.err.println("[WARN] Failed to load config.properties. Using defaults. " + e.getMessage());
        }

        // ---- sensible defaults (used if key missing) ----
        properties.putIfAbsent("browser", "chrome");
        properties.putIfAbsent("baseUrl", "https://www.saucedemo.com/");
        properties.putIfAbsent("headless", "false");
        properties.putIfAbsent("implicitWaitSec", "10");
        properties.putIfAbsent("pageLoadTimeoutSec", "60");
    }

    public static WebDriver getDriver() {
        if (driver == null) {
            String browser = getProperty("browser", "chrome").toLowerCase();
            boolean headless = Boolean.parseBoolean(getProperty("headless", "false"));
            long implicitWait = Long.parseLong(getProperty("implicitWaitSec", "10"));
            long pageLoadTimeout = Long.parseLong(getProperty("pageLoadTimeoutSec", "60"));

            switch (browser) {
                case "chrome": {
                    WebDriverManager.chromedriver().setup();
                    ChromeOptions options = new ChromeOptions();
                    options.setPageLoadStrategy(PageLoadStrategy.NORMAL);
                    // stabilize + block notifications/popups
                    options.addArguments("--start-maximized");
                    options.addArguments("--disable-notifications");
                    options.addArguments("--disable-popup-blocking");
                    options.addArguments("--remote-allow-origins=*");
                    if (headless) options.addArguments("--headless=new");
                    driver = new ChromeDriver(options);
                    break;
                }
                case "firefox": {
                    WebDriverManager.firefoxdriver().setup();
                    FirefoxOptions options = new FirefoxOptions();
                    options.setPageLoadStrategy(PageLoadStrategy.NORMAL);
                    if (headless) options.addArguments("-headless");
                    driver = new FirefoxDriver(options);
                    break;
                }
                case "edge": {
                    WebDriverManager.edgedriver().setup();
                    EdgeOptions options = new EdgeOptions();
                    options.setPageLoadStrategy(PageLoadStrategy.NORMAL);
                    if (headless) options.addArguments("--headless=new");
                    driver = new EdgeDriver(options);
                    break;
                }
                default:
                    throw new RuntimeException("Invalid browser in config.properties: " + browser);
            }

            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitWait));
            driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(pageLoadTimeout));
            try {
                driver.manage().window().maximize();
            } catch (Exception ignored) { /* some headless envs */ }
        }
        return driver;
    }

    public static void quitDriver() {
        if (driver != null) {
            try {
                driver.quit();
            } finally {
                driver = null;
            }
        }
    }

    public static String getProperty(String key) {
        return properties.getProperty(key);
    }

    public static String getProperty(String key, String def) {
        String v = properties.getProperty(key);
        return (v == null || v.isBlank()) ? def : v;
    }
}
