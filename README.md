# پروژه ماشین حساب با روش BDD

## توضیحات

این پروژه یک ماشین حساب ساده است که با استفاده از روش **Behavior Driven Development (BDD)** پیاده‌سازی شده است. این پروژه از ابزارهای Cucumber و Gherkin برای نوشتن تست‌های رفتاری استفاده می‌کند.

## ویژگی‌های پروژه

- انجام عملیات ریاضی پایه: جمع، تفریق، ضرب و تقسیم
- پشتیبانی از اعداد اعشاری (Double)
- مدیریت خطاها (تقسیم بر صفر و عملگر نامعتبر)
- پیاده‌سازی کامل BDD با Cucumber

## پلاگین‌های مورد نیاز برای IntelliJ

1. [Cucumber for Java](https://plugins.jetbrains.com/plugin/7212-cucumber-for-java)
2. [Gherkin](https://plugins.jetbrains.com/plugin/9164-gherkin)

## نحوه اجرا

### 1. کلون کردن پروژه
bash
git clone [آدرس repository شما]
cd calculator-bdd

### 2. نصب وابستگی‌ها
bash
mvn clean install

### 3. اجرای تست‌ها
bash
mvn test

یا در IntelliJ:
- کلیک راست روی `CucumberTestRunner.java`
- انتخاب `Run 'CucumberTestRunner'`

## عملیات پشتیبانی شده

| عملگر | توضیحات | مثال |
|-------|---------|------|
| `+` | جمع | `5.0 + 3.0 = 8.0` |
| `-` | تفریق | `10.0 - 3.0 = 7.0` |
| `*` | ضرب | `4.0 * 5.0 = 20.0` |
| `/` | تقسیم | `15.0 / 3.0 = 5.0` |

## مدیریت خطاها

- **تقسیم بر صفر**: پرتاب `ArithmeticException` با پیام "Division by zero is not allowed"
- **عملگر نامعتبر**: پرتاب `IllegalArgumentException` با پیام مناسب

## سناریوهای تست

پروژه شامل سناریوهای تست زیر است:

1. **تست‌های پایه**: جمع، تفریق، ضرب، تقسیم
2. **تست خطاها**: تقسیم بر صفر، عملگر نامعتبر
3. **تست‌های چندگانه**: استفاده از Scenario Outline برای تست موارد متعدد

## ساختار کد

### کلاس Calculator
```java
public double calculate(double operand1, String operator, double operand2)
```
- **ورودی**: دو عدد و یک عملگر
- **خروجی**: نتیجه محاسبه
- **استثناها**: ArithmeticException, IllegalArgumentException

### Step Definitions
کلاس `CalculatorStepDefs` شامل mapping بین Gherkin steps و کد Java است.

---

**نکته**: برای اجرای موفق پروژه، حتماً پلاگین‌های Cucumber و Gherkin را در IntelliJ نصب کنید.
