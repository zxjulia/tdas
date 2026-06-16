package com.newland.modules.tdas.utils;

import com.newland.modules.tdasapi.entity.ConvensionsVo;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAdjusters;
import java.util.*;

/**
 * @author ：zengxx
 * @date ：Created in 2021/11/23 19:52
 * @description：date utils
 * @modified By：
 * @version: $
 */
public class DateUtils {
		private static final Logger logger = LoggerFactory.getLogger(org.fty.web.base.util.DateUtils.class);
		private static ZoneId DEFAULT_ZONEID = ZoneId.systemDefault();

		public static final String DEFAULT_FMT = "yyyy-MM-dd HH:mm:ss";
		public static final String DEFAULT_FMT_T = "yyyy-MM-dd'T'HH:mm:ss";
		public static final String DEFAULT_FMT_SHORT = "yyyyMMddHHmmss";
		public static final String DEFAULT_FMT_SHORT_MILLION = "yyyyMMddHHmmssSSS";
		public static final String DEFAULT_FMT_DAY = "yyyyMMdd";

	    public static final String DEFAULT_FMT_HOUR = "yyyyMMddHH";
		public static final DateTimeFormatter FMT_DAY_SHORT = DateTimeFormatter.ofPattern("yyyyMMdd");

		public static final Long DAY_SECONDS = 86400L;

		public static LocalDate converToLocalDate(String strDate){
				return converToLocalDate(strDate, null);
		}

		public static LocalDate converToLocalDate(String strDate, String pattern ){
				if(pattern==null || pattern.trim().equals("")) {
						pattern = DEFAULT_FMT_DAY;
				}
				DateTimeFormatter fmt = DateTimeFormatter.ofPattern(pattern);
				return LocalDate.parse(strDate, fmt);
		}

		//指定时间的若干天之前或之后
		public static LocalDate daysDelta(LocalDate time, int daysDelta){
				return time.plusDays(daysDelta);
		}

	public static LocalDateTime hoursDelta(LocalDateTime time, int hourDelta){
		return time.plusHours(hourDelta);
	}

		//指定时间的若干月之前或之后
		public static LocalDate monthDelta(LocalDate time, int monthsDelta)
		{
				return time.plusMonths(monthsDelta);
		}

		public static String format(){
				return format(null, null);
		}
		public static String format(String pattern){
				return format(null, pattern);
		}

		public static String format(LocalDate dateTime){
				return format(dateTime, null);
		}
		public static String format(LocalDate dateTime, String pattern){
				if(dateTime==null) {
						dateTime = LocalDate.now();
				}

				if(pattern==null || pattern.trim().equals("")) {
						pattern = DEFAULT_FMT_DAY;
				}
				DateTimeFormatter fmt = DateTimeFormatter.ofPattern(pattern);
				return dateTime.format(fmt);
		}
		public static Long getMonth(){
			String date = zeroZoneDate();
			String month = date.substring(0,6);
			return Long.valueOf(month);
		}
	public static Long getYear(){
		String date = zeroZoneDate();
		String year = date.substring(0,4);
		return Long.valueOf(year);
	}
	public static String formatDateTime(LocalDateTime dateTime, String pattern){
		if(dateTime==null) {
			dateTime = LocalDateTime.now();
		}

		if(pattern==null || pattern.trim().equals("")) {
			pattern = DEFAULT_FMT_DAY;
		}
		DateTimeFormatter fmt = DateTimeFormatter.ofPattern(pattern);
		return dateTime.format(fmt);
	}

		/**
		 * 获取当前时区的日期
		 * @return
		 */
		public static String zeroZoneDate(){
			LocalDateTime zeroZone = LocalDateTime.now();
			return zeroZone.format(FMT_DAY_SHORT);
		}
	/**
	 * 获取当前的0时区时间
	 * @return
	 */
	public static String zeroZoneTime(String format){
		LocalDateTime zeroZone = LocalDateTime.now(ZoneId.of("Z"));
		if(StringUtils.isBlank(format)) {
			return zeroZone.format(DateTimeFormatter.ofPattern(DEFAULT_FMT_SHORT));
		} else {
			return zeroZone.format(DateTimeFormatter.ofPattern(format));
		}
	}

	public static long getTodayStartTime() {
		Calendar calendar = Calendar.getInstance();
		calendar.setTime(new Date());
		calendar.set(Calendar.HOUR_OF_DAY, 0);
		calendar.set(Calendar.MINUTE, 0);
		calendar.set(Calendar.SECOND, 0);
		return calendar.getTime().getTime()/1000;
	}

	public static long getMonthStartTime() {
		Calendar calendar = Calendar.getInstance();
		calendar.setTime(new Date());
		calendar.set(Calendar.DAY_OF_MONTH, 1);
		calendar.set(Calendar.HOUR_OF_DAY, 0);
		calendar.set(Calendar.MINUTE, 0);
		calendar.set(Calendar.SECOND, 0);
		return calendar.getTime().getTime()/1000;
	}

	public static List<String> getMonthList(String beginDate,String endDate){
			LocalDate beginTime = DateUtils.converToLocalDate(beginDate);
			beginTime = beginTime.with(TemporalAdjusters.firstDayOfMonth());
			LocalDate endTime = DateUtils.converToLocalDate(endDate);
			endTime = endTime.with(TemporalAdjusters.lastDayOfMonth());
			List<String> summaryMonthList = new ArrayList<>();
			while(beginTime.isBefore(endTime)){
					summaryMonthList.add(DateUtils.format(beginTime).substring(0,6));
					beginTime = beginTime.plusMonths(1);
			}
			return summaryMonthList;
	}

	/**
	 * 时间戳转 0 时区时间文本
	 * @param timestampSecond 时间戳，秒级
	 * @param pattern
	 * @return
	 */
	public static String formatZeroZoneDateStrFromTimestamp(long timestampSecond, String pattern){

		return formatDateByZone(timestampSecond, pattern, "UTC");
	}

	public static String formatDateByZone(long timestampSecond, String pattern, String zoneId){
		SimpleDateFormat format = new SimpleDateFormat(pattern);
		format.setTimeZone(TimeZone.getTimeZone(zoneId));
		return format.format(new Date(timestampSecond * 1000));
	}

	/**
	 * 获取当年的周偏移量的日期
	 * @param weekDelta  周偏移量
	 * @param dayOfWeek  一周的第几天
	 * @return
	 */
	public static LocalDate getCurrentYearWeekDelta(int weekDelta, int dayOfWeek){
		return getYearWeekDelta(null, weekDelta, dayOfWeek);
	}

	public static LocalDate getYearWeekDelta(Integer year, int weekDelta, int dayOfWeek){
		Calendar calendar = Calendar.getInstance();
		if(year == null) {
			year = calendar.get(Calendar.YEAR);
		}
		calendar.clear();
		calendar.set(Calendar.YEAR, year);
		calendar.roll(Calendar.DAY_OF_YEAR, -1);
		calendar.setWeekDate(year, weekDelta, dayOfWeek);
		return calendar.getTime().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
	}
	public static Long getCurrentYearWeekDeltaTimestamp(int weekDelta, int dayOfWeek){
		Calendar calendar = Calendar.getInstance();
		int year = calendar.get(Calendar.YEAR);
		calendar.clear();
		calendar.set(Calendar.YEAR, year);
		calendar.roll(Calendar.DAY_OF_YEAR, -1);
		calendar.setWeekDate(year, weekDelta, dayOfWeek);
		return calendar.getTime().toInstant().getEpochSecond();
	}

	public static List dayslist(String endTime,int range){
		LocalDate endDateTime = DateUtils.converToLocalDate(endTime);
		LocalDate beginDateTime = DateUtils.daysDelta(endDateTime,1-range);
		List<String> summaryDateList = new ArrayList<>();
		for(int i =0 ;i < range; i++){
			LocalDate summary = DateUtils.daysDelta(beginDateTime,i);
			String beginDate = DateUtils.format(summary);
			ConvensionsVo convensionsVo = new ConvensionsVo();
			convensionsVo.setSummaryDate(beginDate);
			convensionsVo.setDeviceUpTime(0L);
			convensionsVo.setDeviceUsageCount(0L);
			summaryDateList.add(beginDate);
		}
		return summaryDateList;
	}

	public static List dayslist(String beginTime,String endTime){
		LocalDate endDateTime = DateUtils.converToLocalDate(endTime);
		LocalDate beginDateTime = DateUtils.converToLocalDate(beginTime);
		List<String> summaryDateList = new ArrayList<>();
		for( ;beginDateTime.compareTo(endDateTime) <= 0 ; ){
			String beginDate = DateUtils.format(beginDateTime);
			ConvensionsVo convensionsVo = new ConvensionsVo();
			convensionsVo.setSummaryDate(beginDate);
			convensionsVo.setDeviceUpTime(0L);
			convensionsVo.setDeviceUsageCount(0L);
			summaryDateList.add(beginDate);
			beginDateTime = DateUtils.daysDelta(beginDateTime,1);
		}
		return summaryDateList;
	}

	/**
	 * 判断给定的时间间隔（以毫秒为单位）是否大于24小时且小于48小时。
	 *
	 * @param timeInMillis 时间间隔，单位为毫秒。
	 * @return 如果时间间隔大于24小时且小于48小时，则返回 true；否则返回 false。
	 */
	public static boolean isBetween24And48Hours(long timeInMillis) {
		// 计算24小时和48小时对应的毫秒数
		long twentyFourHoursInMilli = 24 * 60 * 60 * 1000;
		long fortyEightHoursInMilli =  48 * 60 * 60 * 1000;

		// 执行比较
		return timeInMillis > twentyFourHoursInMilli && timeInMillis < fortyEightHoursInMilli;
	}
	/**
	 * 获取当前日期，格式为yyyyMMdd，并返回其Long类型值。
	 *
	 * @return 格式为yyyyMMdd的当前日期的Long值。例如：20260311
	 */
	public static long getCurrentDayAsLong() {
		// 获取当前日期
		LocalDate now = LocalDate.now();
		// 将日期格式化为 "yyyyMMdd" 字符串
		String formattedDate = now.format(FMT_DAY_SHORT);
		// 将字符串转换为 long 类型并返回
		return Long.parseLong(formattedDate);
	}


	public static long getYesterdayAsLong() {
		// 获取昨天的日期
		LocalDate yesterday = LocalDate.now().minusDays(1);
		// 将日期格式化为 "yyyyMMdd" 字符串
		String formattedDate = yesterday.format(FMT_DAY_SHORT);
		// 将字符串转换为 long 类型并返回
		return Long.parseLong(formattedDate);
	}


	public static long getCurrentYearMonth() {
		LocalDate now = LocalDate.now();
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMM");
		return Long.parseLong(now.format(formatter));
	}

	public static long getNextYearMonth() {
		LocalDate nextMonth = LocalDate.now().plusMonths(1);
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMM");
		return Long.parseLong(nextMonth.format(formatter));
	}

	public static long getYearMonth(LocalDate month) {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMM");
		return Long.parseLong(month.format(formatter));
	}

	/**
	 * 获取昨天开始时间戳（昨天 00:00:00）
	 */
	public static Long getYesterdayStartTimestamp() {
		LocalDate yesterday = LocalDate.now().minusDays(1);
		LocalDateTime startOfDay = yesterday.atStartOfDay();
		return startOfDay.atZone(ZoneId.systemDefault()).toInstant().getEpochSecond();
	}

	/**
	 * 获取今天0点时间戳（今天 00:00:00）
	 */
	public static Long getTodayStartTimestamp() {
		LocalDate today = LocalDate.now();
		LocalDateTime startOfDay = today.atStartOfDay();
		return startOfDay.atZone(ZoneId.systemDefault()).toInstant().getEpochSecond();
	}
}
