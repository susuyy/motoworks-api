package com.ht.feignapi.util;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class DateStrUtil {

    /**
     * 获取当前时间
     *
     * @return
     */
    public static String nowDateStr() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        return simpleDateFormat.format(new Date());
    }

    /**
     * 获取当前时间ymdhms
     *
     * @return
     */
    public static String nowDateStrTightness() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmss");
        return simpleDateFormat.format(new Date());
    }

    /**
     * 获取当前时间
     *
     * @return
     */
    public static String nowDateStrYearMoonDay() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        return simpleDateFormat.format(new Date());
    }

    /**
     * 获取当月时间
     *
     * @return
     */
    public static String nowDateStrYearMonth() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM");
        return simpleDateFormat.format(new Date());
    }

    /**
     * 转化Date
     *
     * @return
     */
    public static String dateToStr(Date date) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm");
        return simpleDateFormat.format(date);
    }

    /**
     * 转化Date
     *
     * @return
     */
    public static String dateToStrSs(Date date) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        return simpleDateFormat.format(date);
    }

    /**
     * 转化Date
     *
     * @return
     */
    public static String dateToStrYM(Date date) {
        SimpleDateFormat simpleDateFormatNew = new SimpleDateFormat("yyyy-MM");
        return simpleDateFormatNew.format(date);
    }

    /**
     * 转化Date
     *
     * @return
     */
    public static Date strToDate(String strTime) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        try {
            return simpleDateFormat.parse(strTime);
        } catch (ParseException e) {
            return null;
        }
    }

    /**
     * 获取当前时间HHmmSS
     *
     * @return
     */
    public static String nowDateStrHHmmSS() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm:ss");
        return simpleDateFormat.format(new Date());
    }

    /**
     * 获取当前时间MMdd
     *
     * @return
     */
    public static String nowDateStrMMdd() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MM-dd");
        return simpleDateFormat.format(new Date());
    }

    /**
     * 转换时间格式
     *
     * @return
     */
    public static String changeDateModel(String dateStr) {
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy/MM/dd");
            Date parse = simpleDateFormat.parse(dateStr);

            SimpleDateFormat simpleDateFormatTwo = new SimpleDateFormat("yyyy-MM-dd");
            String format = simpleDateFormatTwo.format(parse);

            return format;
        } catch (ParseException e) {
            e.printStackTrace();
            return "0000-00-00";
        }
    }

    /**
     * 转换时间格式
     *
     * @return
     */
    public static String changeDateDestroyModel(String dateStr) {
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy/M");
            Date parse = simpleDateFormat.parse(dateStr);

            SimpleDateFormat simpleDateFormatTwo = new SimpleDateFormat("yyyy-MM");
            String format = simpleDateFormatTwo.format(parse);

            return format;
        } catch (ParseException e) {
            e.printStackTrace();
            return "0000-00-00";
        }
    }


    /**
     * 转换时间格式
     *
     * @return
     */
    public static String changeDateModelOri(String dateStr) {
        return dateStr.split(" ")[0];
    }

    /**
     * 转换时间格式
     *
     * @return
     */
    public static String changeDateModelXKY(String dateStr) {
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd");
            Date parse = simpleDateFormat.parse(dateStr);

            SimpleDateFormat simpleDateFormatTwo = new SimpleDateFormat("yyyy-MM-dd");
            String format = simpleDateFormatTwo.format(parse);

            return format;
        } catch (ParseException e) {
            e.printStackTrace();
            return "0000-00-00";
        }
    }


    public static String getLastTime(String statTime) {
        // 定义日期格式
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        // 解析字符串为 LocalDate 对象
        LocalDate date = LocalDate.parse(statTime, formatter);

        // 获取前一天的日期
        LocalDate previousDay = date.minusDays(1);

        // 格式化前一天日期为字符串
        return previousDay.format(formatter);

    }

    public static int getAfterMonthDays(String statTime) {
        // 将字符串转换为 LocalDate
        LocalDate currentDate = LocalDate.parse(statTime);

        return currentDate.getDayOfMonth();
    }

    public static List<String> getDateRange(String startDateStr, String endDateStr) {
        List<String> dateList = new ArrayList<>();

        LocalDate startDate = LocalDate.parse(startDateStr);
        LocalDate endDate = LocalDate.parse(endDateStr);

        while (!startDate.isAfter(endDate)) {
            dateList.add(startDate.toString());
            startDate = startDate.plusDays(1);
        }

        return dateList;
    }

    /**
     * 获取传入时间距离当前时间 差几个月 自然月
     * @param inputDateTime
     * @return
     */
    public static String getMonthDays(String inputDateTime) {


        // 定义日期时间格式
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        // 解析输入的日期时间字符串为 LocalDateTime 对象
        LocalDateTime inputDateTimeObj = LocalDateTime.parse(inputDateTime, formatter);

        // 获取输入日期的 LocalDate 部分
        LocalDate inputDate = inputDateTimeObj.toLocalDate();

        // 获取当前日期的 LocalDate 部分
        LocalDate currentDate = LocalDate.now();

        // 计算两个日期之间相差的年份和月份
        Period period = Period.between(inputDate, currentDate);

        int monthDays = period.getYears() * 12 + period.getMonths();

        return monthDays+"";
    }


    public static void main(String[] args) {
        List<String> list = fixTimeScope();

        System.out.println(list.size());
    }



    public static List<String> fixTimeScope() {
        LocalDate startDate = LocalDate.of(2015, 8, 1);
        LocalDate endDate = LocalDate.now();

        LocalDate currentDate = startDate;

        List<String> list = new ArrayList<>();

        // 循环直到currentDate达到或超过endDate
        while (!currentDate.isAfter(endDate)) {
//            System.out.println(currentDate);
            list.add(currentDate.toString());

            // 增加90天
            currentDate = currentDate.plus(90, ChronoUnit.DAYS);

            // 如果增加90天后超过了endDate，我们需要回退到endDate
            if (currentDate.isAfter(endDate)) {
                currentDate = endDate;
                break; // 退出循环，因为我们已经打印了或即将打印endDate
            }
        }

//        System.out.println(endDate);
        list.add(endDate.toString());

        return list;
    }


}

