/*
 * Copyright 2012 <a href="mailto:lincolnbaxter@gmail.com">Lincoln Baxter, III</a>
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.ocpsoft.prettytime.format;

import java.util.Locale;
import java.util.regex.Pattern;

import org.ocpsoft.prettytime.Duration;
import org.ocpsoft.prettytime.LocaleAware;
import org.ocpsoft.prettytime.TimeFormat;
import org.ocpsoft.prettytime.TimeUnit;

/**
 * Represents a simple method of formatting a specific {@link Duration} of time
 *
 * @author <a href="mailto:lincolnbaxter@gmail.com">Lincoln Baxter, III</a>
 */
public class SimpleTimeFormat implements TimeFormat, LocaleAware<SimpleTimeFormat>
{
   private static final String NEGATIVE = "-";
   public static final String SIGN = "%s";
   public static final String QUANTITY = "%n";
   public static final String UNIT = "%u";

   private static final Pattern PATTERN_MULTIPLE_WHITESPACES = Pattern.compile("\\s{2,}");

   private Locale locale;

   private String singularName = "";
   private String pluralName = "";
   private String futureSingularName = "";
   private String futurePluralName = "";
   private String pastSingularName = "";
   private String pastPluralName = "";

   private String pattern = "";
   private String futurePrefix = "";
   private String futureSuffix = "";
   private String pastPrefix = "";
   private String pastSuffix = "";
   private boolean attachFutureSuffix;
   private boolean attachPastSuffix;
   private int roundingTolerance = 50;

   @Override
   public SimpleTimeFormat setLocale(Locale locale)
   {
      this.locale = locale;
      return this;
   }

   @Override
   public String format(final Duration duration)
   {
      return format(duration, true);
   }

   @Override
   public String formatUnrounded(Duration duration)
   {
      return format(duration, false);
   }

   @Override
   public String decorate(Duration duration, String time)
   {
      StringBuilder result = new StringBuilder();
      if (duration.isInPast()) {
         result.append(pastPrefix).append(" ").append(time)
                  .append(suffixSeparator(time, attachPastSuffix)).append(pastSuffix);
      }
      else {
         result.append(futurePrefix).append(" ").append(time)
                  .append(suffixSeparator(time, attachFutureSuffix)).append(futureSuffix);
      }
      return PATTERN_MULTIPLE_WHITESPACES.matcher(result).replaceAll(" ").trim();
   }

   @Override
   public String decorateUnrounded(Duration duration, String time)
   {
      // This format does not need to know about rounding during decoration.
      return decorate(duration, time);
   }

   private String format(final Duration duration, final boolean round)
   {
      String sign = getSign(duration);
      String unit = getGramaticallyCorrectName(duration, round);
      long quantity = getQuantity(duration, round);

      return applyPattern(sign, unit, quantity);
   }

   private static String suffixSeparator(String time, boolean attach)
   {
      // Keep the usual whitespace folding if a custom pattern already ends in whitespace.
      if (!attach || (time != null && !time.isEmpty() && time.charAt(time.length() - 1) <= ' '))
         return " ";
      return "";
   }

   private String applyPattern(final String sign, final String unit, final long quantity)
   {
      String result = getPattern(quantity).replace(SIGN, sign);
      String formatted = (this.locale != null)
               ? String.format(this.locale, "%d", quantity)
               : String.format("%d", quantity);

      result = result.replace(QUANTITY, formatted);
      result = result.replace(UNIT, unit);
      return result;
   }

   protected String getPattern(final long quantity)
   {
      return pattern;
   }

   public String getPattern()
   {
      return pattern;
   }

   protected long getQuantity(Duration duration, boolean round)
   {
      return Math.abs(round ? duration.getQuantityRounded(roundingTolerance) : duration.getQuantity());
   }

   protected String getGramaticallyCorrectName(final Duration d, final boolean round)
   {
      String result = getSingularName(d);
      if (isPlural(d, round)) {
         result = getPluralName(d);
      }
      return result;
   }

   protected boolean isPlural(final Duration d, final boolean round)
   {
      final long quantity = Math.abs(getQuantity(d, round));
      return (quantity == 0) || (quantity > 1);
   }

   private String getSign(final Duration d)
   {
      if (d.getQuantity() < 0) {
         return NEGATIVE;
      }
      return "";
   }

   private String getSingularName(Duration duration)
   {
      if (duration.isInFuture() && futureSingularName != null && futureSingularName.length() > 0)
         return futureSingularName;
      else if (duration.isInPast() && pastSingularName != null && pastSingularName.length() > 0)
         return pastSingularName;
      else
         return singularName;
   }

   private String getPluralName(Duration duration)
   {
      if (duration.isInFuture() && futurePluralName != null && futureSingularName.length() > 0)
         return futurePluralName;
      else if (duration.isInPast() && pastPluralName != null && pastSingularName.length() > 0)
         return pastPluralName;
      else
         return pluralName;
   }

   /*
    * Builder Setters
    */

   public SimpleTimeFormat setPattern(final String pattern)
   {
      this.pattern = pattern;
      return this;
   }

   /**
    * Attach only default suffixes that a subclass has not changed in its setters.
    */
   protected void setSuffixSpacing(boolean attach, String defaultFutureSuffix, String defaultPastSuffix)
   {
      attachFutureSuffix = attach && futureSuffix.equals(defaultFutureSuffix);
      attachPastSuffix = attach && pastSuffix.equals(defaultPastSuffix);
   }

   public SimpleTimeFormat setFuturePrefix(final String futurePrefix)
   {
      this.futurePrefix = futurePrefix.trim();
      return this;
   }

   public SimpleTimeFormat setFutureSuffix(final String futureSuffix)
   {
      this.futureSuffix = futureSuffix.trim();
      attachFutureSuffix = false;
      return this;
   }

   public SimpleTimeFormat setPastPrefix(final String pastPrefix)
   {
      this.pastPrefix = pastPrefix.trim();
      return this;
   }

   public SimpleTimeFormat setPastSuffix(final String pastSuffix)
   {
      this.pastSuffix = pastSuffix.trim();
      attachPastSuffix = false;
      return this;
   }

   /**
    * The percentage of the current {@link TimeUnit}.getMillisPerUnit() for which the quantity may be rounded up by one.
    */
   public SimpleTimeFormat setRoundingTolerance(final int roundingTolerance)
   {
      this.roundingTolerance = roundingTolerance;
      return this;
   }

   public SimpleTimeFormat setSingularName(String name)
   {
      this.singularName = name;
      return this;
   }

   public SimpleTimeFormat setPluralName(String pluralName)
   {
      this.pluralName = pluralName;
      return this;
   }

   public SimpleTimeFormat setFutureSingularName(String futureSingularName)
   {
      this.futureSingularName = futureSingularName;
      return this;
   }

   public SimpleTimeFormat setFuturePluralName(String futurePluralName)
   {
      this.futurePluralName = futurePluralName;
      return this;
   }

   public SimpleTimeFormat setPastSingularName(String pastSingularName)
   {
      this.pastSingularName = pastSingularName;
      return this;
   }

   public SimpleTimeFormat setPastPluralName(String pastPluralName)
   {
      this.pastPluralName = pastPluralName;
      return this;
   }

   @Override
   public String toString()
   {
      return "SimpleTimeFormat [pattern=" + pattern + ", futurePrefix=" + futurePrefix + ", futureSuffix="
               + futureSuffix + ", pastPrefix=" + pastPrefix + ", pastSuffix=" + pastSuffix + ", roundingTolerance="
               + roundingTolerance + "]";
   }
}
