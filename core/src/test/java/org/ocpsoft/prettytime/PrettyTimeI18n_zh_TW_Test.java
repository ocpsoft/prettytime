package org.ocpsoft.prettytime;

import static org.junit.Assert.assertEquals;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.ocpsoft.prettytime.format.SimpleTimeFormat;
import org.ocpsoft.prettytime.impl.ResourcesTimeFormat;
import org.ocpsoft.prettytime.units.Hour;

/**
 * Created by edward_chiang on 13/6/27.
 */
public class PrettyTimeI18n_zh_TW_Test
{
   private final SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy");
   private Locale locale;

   @Before
   public void setUp() throws Exception
   {
      locale = Locale.TRADITIONAL_CHINESE;
      Locale.setDefault(Locale.TRADITIONAL_CHINESE);
   }

   @Test
   public void testPrettyTime()
   {
      PrettyTime p = new PrettyTime(locale);
      assertEquals("剛剛", p.format(new Date()));
   }

   @Test
   public void testPrettyTimeCenturies()
   {
      PrettyTime p = new PrettyTime(new Date(3155692597470L * 3L), locale);
      assertEquals("3世紀前", p.format(new Date(0)));

      p = new PrettyTime(new Date(0), locale);
      assertEquals("3世紀後", p.format(new Date(3155692597470L * 3L)));
   }

   @Test
   public void testCeilingInterval() throws Exception
   {
      Date then = format.parse("20/5/2009");
      Date ref = format.parse("17/6/2009");
      PrettyTime t = new PrettyTime(ref, locale);
      assertEquals("1個月前", t.format(then));
   }

   @Test
   public void testNullDate() throws Exception
   {
      PrettyTime t = new PrettyTime(locale);
      Date date = null;
      assertEquals("剛剛", t.format(date));
   }

   @Test
   public void testRightNow() throws Exception
   {
      PrettyTime t = new PrettyTime(locale);
      assertEquals("剛剛", t.format(new Date()));
   }

   @Test
   public void testRightNowVariance() throws Exception
   {
      PrettyTime t = new PrettyTime(new Date(0), locale);
      assertEquals("剛剛", t.format(new Date(600)));
   }

   @Test
   public void testMinutesFromNow() throws Exception
   {
      PrettyTime t = new PrettyTime(new Date(0), locale);
      assertEquals("12分鐘後", t.format(new Date(1000 * 60 * 12)));
   }

   @Test
   public void testHoursFromNow() throws Exception
   {
      PrettyTime t = new PrettyTime(new Date(0), locale);
      assertEquals("3小時後", t.format(new Date(1000 * 60 * 60 * 3)));
   }

   @Test
   public void testDaysFromNow() throws Exception
   {
      PrettyTime t = new PrettyTime(new Date(0), locale);
      assertEquals("3天後", t.format(new Date(1000 * 60 * 60 * 24 * 3)));
   }

   @Test
   public void testWeeksFromNow() throws Exception
   {
      PrettyTime t = new PrettyTime(new Date(0), locale);
      assertEquals("3週後", t.format(new Date(1000 * 60 * 60 * 24 * 7 * 3)));
   }

   @Test
   public void testMonthsFromNow() throws Exception
   {
      PrettyTime t = new PrettyTime(new Date(0), locale);
      assertEquals("3個月後", t.format(new Date(2629743830L * 3L)));
   }

   @Test
   public void testYearsFromNow() throws Exception
   {
      PrettyTime t = new PrettyTime(new Date(0), locale);
      assertEquals("3年後", t.format(new Date(2629743830L * 12L * 3L)));
   }

   @Test
   public void testDecadesFromNow() throws Exception
   {
      PrettyTime t = new PrettyTime(new Date(0), locale);
      assertEquals("30年後", t.format(new Date(315569259747L * 3L)));
   }

   @Test
   public void testCenturiesFromNow() throws Exception
   {
      PrettyTime t = new PrettyTime(new Date(0), locale);
      assertEquals("3世紀後", t.format(new Date(3155692597470L * 3L)));
   }

   /*
    * Past
    */
   @Test
   public void testMomentsAgo() throws Exception
   {
      PrettyTime t = new PrettyTime(new Date(6000), locale);
      assertEquals("片刻之前", t.format(new Date(0)));
   }

   @Test
   public void testMinutesAgo() throws Exception
   {
      PrettyTime t = new PrettyTime(new Date(1000 * 60 * 12), locale);
      assertEquals("12分鐘前", t.format(new Date(0)));
   }

   @Test
   public void test1HourAgo() throws Exception
   {
      PrettyTime t = new PrettyTime(new Date(1000 * 60 * 60 * 1), locale);
      assertEquals("1小時前", t.format(new Date(0)));
   }

   @Test
   public void test3HoursAgo() throws Exception
   {
      PrettyTime t = new PrettyTime(new Date(1000 * 60 * 60 * 3), locale);
      assertEquals("3小時前", t.format(new Date(0)));
   }

   @Test
   public void test6HoursAgo() throws Exception
   {
      PrettyTime t = new PrettyTime(new Date(1000 * 60 * 60 * 6), locale);
      assertEquals("6小時前", t.format(new Date(0)));
   }

   @Test
   public void testDaysAgo() throws Exception
   {
      PrettyTime t = new PrettyTime(new Date(1000 * 60 * 60 * 24 * 3), locale);
      assertEquals("3天前", t.format(new Date(0)));
   }

   @Test
   public void testWeeksAgo() throws Exception
   {
      PrettyTime t = new PrettyTime(new Date(1000 * 60 * 60 * 24 * 7 * 3), locale);
      assertEquals("3週前", t.format(new Date(0)));
   }

   @Test
   public void testMonthsAgo() throws Exception
   {
      PrettyTime t = new PrettyTime(new Date(2629743830L * 3L), locale);
      assertEquals("3個月前", t.format(new Date(0)));
   }

   @Test
   public void testYearsAgo() throws Exception
   {
      PrettyTime t = new PrettyTime(new Date(2629743830L * 12L * 3L), locale);
      assertEquals("3年前", t.format(new Date(0)));
   }

   @Test
   public void test8YearsAgo() throws Exception
   {
      PrettyTime t = new PrettyTime(new Date(2629743830L * 12L * 8L), locale);
      assertEquals("8年前", t.format(new Date(0)));
   }

   @Test
   public void testDecadesAgo() throws Exception
   {
      PrettyTime t = new PrettyTime(new Date(315569259747L * 3L), locale);
      assertEquals("30年前", t.format(new Date(0)));
   }

   @Test
   public void test8DecadesAgo() throws Exception
   {
      PrettyTime t = new PrettyTime(new Date(315569259747L * 8L), locale);
      assertEquals("80年前", t.format(new Date(0)));
   }

   @Test
   public void testCenturiesAgo() throws Exception
   {
      PrettyTime t = new PrettyTime(new Date(3155692597470L * 3L), locale);
      assertEquals("3世紀前", t.format(new Date(0)));
   }

   @Test
   public void testSimplifiedChinese()
   {
      PrettyTime t = new PrettyTime(new Date(0), Locale.SIMPLIFIED_CHINESE);
      assertEquals("1天前", t.format(new Date(-1000 * 60 * 60 * 24)));
      assertEquals("3小时前", t.format(new Date(-1000 * 60 * 60 * 3)));
      assertEquals("10年后", t.format(new Date(315569259747L)));
      assertEquals("刚刚", t.format(new Date(0)));
      assertEquals("刚刚", t.formatUnrounded(new Date(0)));
   }

   @Test
   public void testRegionalUnits()
   {
      PrettyTime t = new PrettyTime(new Date(0), locale);
      assertEquals("59分鐘前", t.format(new Date(-1000 * 60 * 59)));

      t.setLocale(new Locale("zh", "HK"));
      assertEquals("1日前", t.format(new Date(-1000 * 60 * 60 * 24)));
      assertEquals("2星期後", t.format(new Date(1000 * 60 * 60 * 24 * 14)));

      t.setLocale(new Locale("zh", "SG"));
      assertEquals("2周后", t.format(new Date(1000 * 60 * 60 * 24 * 14)));
   }

   @Test
   public void testPreciseDuration()
   {
      PrettyTime t = new PrettyTime(new Date(0), Locale.CHINESE);
      Date then = new Date(1000 * 60 * 105);
      assertEquals("2小时后", t.format(then));
      assertEquals("1小时后", t.formatUnrounded(then));

      List<Duration> durations = t.calculatePreciseDuration(then);
      assertEquals("1小时 45分钟后", t.format(durations));
      assertEquals("1小时 45分钟后", t.formatUnrounded(durations));
      assertEquals("1小时 45分钟", t.formatDuration(durations));
   }

   @Test
   public void testSwitchBetweenChineseAndEnglish()
   {
      PrettyTime t = new PrettyTime(new Date(0), Locale.CHINESE);
      Date earlier = new Date(-1000 * 60 * 60);
      Date later = new Date(1000 * 60 * 60);
      assertEquals("1小时后", t.format(later));

      t.setLocale(Locale.ENGLISH);
      assertEquals("1 hour ago", t.format(earlier));
      assertEquals("1 hour from now", t.formatUnrounded(later));

      t.setLocale(locale);
      assertEquals("1小時前", t.formatUnrounded(earlier));
      assertEquals("1小時後", t.format(later));
   }

   @Test
   public void testCustomChineseHourFormat()
   {
      PrettyTime t = new PrettyTime(new Date(0), Locale.SIMPLIFIED_CHINESE);
      ResourcesTimeFormat hours = (ResourcesTimeFormat) t.getFormat(t.getUnit(Hour.class));
      Date later = new Date(1000 * 60 * 80);
      hours.setRoundingTolerance(20);
      assertEquals("2小时后", t.format(later));
      assertEquals("1小时后", t.formatUnrounded(later));

      hours.setPattern("T%n %u").setSingularName("clock hour").setPluralName("clock hours");
      assertEquals("T2 clock hours后", t.format(later));
      assertEquals("T1 clock hour后", t.formatUnrounded(later));
      assertEquals("T2 clock hours", t.formatDuration(later));

      hours.setPattern("%n %u ");
      assertEquals("2 clock hours 后", t.format(later));
      assertEquals("1 clock hour 后", t.formatUnrounded(later));
   }

   @Test
   public void testCustomAffixes()
   {
      PrettyTime t = new PrettyTime(new Date(0), locale);
      ResourcesTimeFormat hours = (ResourcesTimeFormat) t.getFormat(t.getUnit(Hour.class));
      Date earlier = new Date(-1000 * 60 * 60 * 2);
      Date later = new Date(1000 * 60 * 60);
      hours.setFutureSuffix("後");
      assertEquals("1小時 後", t.format(later));
      assertEquals("1小時 後", t.formatUnrounded(later));

      hours.setFuturePrefix("about").setFutureSuffix("from now");
      assertEquals("about 1小時 from now", t.format(later));
      assertEquals("2小時前", t.formatUnrounded(earlier));

      hours.setPastPrefix("roughly").setPastSuffix("before noon");
      assertEquals("roughly 2小時 before noon", t.formatUnrounded(earlier));
   }

   @Test
   public void testCustomSuffixSetter()
   {
      PrettyTime t = new PrettyTime(new Date(0), Locale.CHINESE);
      Hour unit = t.getUnit(Hour.class);
      ResourcesTimeFormat hours = new ResourcesTimeFormat(unit)
      {
         @Override
         public SimpleTimeFormat setFutureSuffix(String suffix)
         {
            return super.setFutureSuffix("custom " + suffix);
         }
      };
      t.registerUnit(unit, hours);

      Date later = new Date(1000 * 60 * 60);
      assertEquals("1小时 custom 后", t.format(later));
      assertEquals("1小时前", t.formatUnrounded(new Date(-1000 * 60 * 60)));
      hours.setFutureSuffix("后");
      assertEquals("1小时 custom 后", t.formatUnrounded(later));
      t.setLocale(Locale.CHINESE);
      assertEquals("1小时 custom 后", t.format(later));
   }

   @Test
   public void testUnroundedFollowsSimpleTimeFormatDecoration()
   {
      PrettyTime t = new PrettyTime(new Date(0), Locale.SIMPLIFIED_CHINESE);
      Hour unit = t.getUnit(Hour.class);
      ResourcesTimeFormat hours = new ResourcesTimeFormat(unit)
      {
         @Override
         public String decorate(Duration duration, String time)
         {
            return "[" + super.decorate(duration, time) + "]";
         }
      };
      hours.setFutureSingularName("个小时").setFuturePluralName("个小时");
      t.registerUnit(unit, hours);

      Date later = new Date(1000 * 60 * 105);
      assertEquals("[2个小时后]", t.format(later));

      Duration duration = t.approximateDuration(later);
      assertEquals(unroundedControl(duration, "1个小时后", "[1个小时后]"), t.formatUnrounded(later));
   }

   @Test
   public void testCustomDecoratorCanKeepASpacedSuffix()
   {
      PrettyTime t = new PrettyTime(new Date(0), Locale.CHINESE);
      Duration duration = t.approximateDuration(new Date(1000 * 60 * 60));
      ResourcesTimeFormat hours = new ResourcesTimeFormat(t.getUnit(Hour.class))
      {
         @Override
         public String decorate(Duration duration, String time)
         {
            return time + " 后";
         }
      }.setLocale(Locale.CHINESE);

      assertEquals("1小时 后", hours.decorate(duration, "1小时"));
      assertEquals(unroundedControl(duration, "1小时后", "1小时 后"), hours.decorateUnrounded(duration, "1小时"));
   }

   private String unroundedControl(Duration duration, String time, final String custom)
   {
      return new SimpleTimeFormat()
      {
         @Override
         public String decorate(Duration duration, String time)
         {
            return custom;
         }
      }.decorateUnrounded(duration, time);
   }

   @After
   public void tearDown() throws Exception
   {
      Locale.setDefault(locale);
   }
}
