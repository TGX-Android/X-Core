/*
 * This file is a part of X-Core
 * Copyright © Vyacheslav Krylov 2014
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 *
 * File created on 11/03/2017
 */

package me.vkryl.core;

import java.util.HashMap;

public final class CurrencyUtils {
  private CurrencyUtils () { }

  public static final int FLAG_SYMBOL_LEFT = 1;
  public static final int FLAG_SPACE_BETWEEN = 1 << 1;

  public static class Currency {
    public final String symbol;
    public final String shortSymbol;

    public final String thousandSeparator;
    public final String decimalSeparator;
    public final int exp;
    public final int flags;

    public Currency (String symbol, String shortSymbol, String thousandSeparator, String decimalSeparator, int exp, int flags) {
      this.symbol = symbol;
      this.shortSymbol = shortSymbol;
      this.thousandSeparator = thousandSeparator;
      this.decimalSeparator = decimalSeparator;
      this.exp = exp;
      this.flags = flags;
    }
  }

  public static final HashMap<String, Currency> MAP = generateMap();
  public static final Currency DEFAULT_CURRENCY = new Currency("$", null, ",", ".", 2, FLAG_SYMBOL_LEFT);

  private static HashMap<String, Currency> generateMap () {
    HashMap<String, Currency> map = new HashMap<>();

    map.put("AED", new Currency("AED", "د.إ.‏", ",", ".", 2, FLAG_SYMBOL_LEFT | FLAG_SPACE_BETWEEN));
    map.put("AFN", new Currency("AFN", "؋", ",", ".", 2, FLAG_SYMBOL_LEFT));
    map.put("ALL", new Currency("ALL", "Lek", ".", ",", 2, 0));
    map.put("AMD", new Currency("AMD", "դր.", ",", ".", 2, FLAG_SPACE_BETWEEN));
    map.put("ARS", new Currency("ARS", "$", ".", ",", 2, FLAG_SYMBOL_LEFT | FLAG_SPACE_BETWEEN));
    map.put("AUD", new Currency("AU$", "$", ",", ".", 2, FLAG_SYMBOL_LEFT));
    map.put("AZN", new Currency("AZN", "ман.", " ", ",", 2, FLAG_SPACE_BETWEEN));
    map.put("BAM", new Currency("BAM", "KM", ".", ",", 2, FLAG_SPACE_BETWEEN));
    map.put("BDT", new Currency("BDT", "৳", ",", ".", 2, FLAG_SYMBOL_LEFT | FLAG_SPACE_BETWEEN));
    map.put("BGN", new Currency("BGN", "лв.", " ", ",", 2, FLAG_SPACE_BETWEEN));
    map.put("BHD", new Currency("BHD", "د.ب.‏", ",", ".", 3, FLAG_SYMBOL_LEFT | FLAG_SPACE_BETWEEN));
    map.put("BND", new Currency("BND", "$", ".", ",", 2, FLAG_SYMBOL_LEFT));
    map.put("BOB", new Currency("BOB", "Bs", ".", ",", 2, FLAG_SYMBOL_LEFT | FLAG_SPACE_BETWEEN));
    map.put("BRL", new Currency("R$", "R$", ".", ",", 2, FLAG_SYMBOL_LEFT | FLAG_SPACE_BETWEEN));
    map.put("BYN", new Currency("BYN", "BYN", " ", ",", 2, FLAG_SPACE_BETWEEN));
    map.put("CAD", new Currency("CA$", "$", ",", ".", 2, FLAG_SYMBOL_LEFT));
    map.put("CHF", new Currency("CHF", "CHF", "'", ".", 2, FLAG_SPACE_BETWEEN));
    map.put("CLP", new Currency("CLP", "$", ".", ",", 0, FLAG_SYMBOL_LEFT | FLAG_SPACE_BETWEEN));
    map.put("CNY", new Currency("CN¥", "CN¥", ",", ".", 2, FLAG_SYMBOL_LEFT));
    map.put("COP", new Currency("COP", "$", ".", ",", 2, FLAG_SYMBOL_LEFT | FLAG_SPACE_BETWEEN));
    map.put("CRC", new Currency("CRC", "₡", ".", ",", 2, FLAG_SYMBOL_LEFT));
    map.put("CZK", new Currency("CZK", "Kč", " ", ",", 2, FLAG_SPACE_BETWEEN));
    map.put("DKK", new Currency("DKK", "kr", "", ",", 2, FLAG_SPACE_BETWEEN));
    map.put("DOP", new Currency("DOP", "$", ",", ".", 2, FLAG_SYMBOL_LEFT));
    map.put("DZD", new Currency("DZD", "د.ج.‏", ",", ".", 2, FLAG_SYMBOL_LEFT | FLAG_SPACE_BETWEEN));
    map.put("EGP", new Currency("EGP", "ج.م.‏", ",", ".", 2, FLAG_SYMBOL_LEFT | FLAG_SPACE_BETWEEN));
    map.put("ETB", new Currency("ETB", "ብር", ",", ".", 2, FLAG_SYMBOL_LEFT));
    map.put("EUR", new Currency("€", "€", " ", ",", 2, FLAG_SPACE_BETWEEN));
    map.put("GBP", new Currency("£", "£", ",", ".", 2, FLAG_SYMBOL_LEFT));
    map.put("GEL", new Currency("GEL", "GEL", " ", ",", 2, FLAG_SPACE_BETWEEN));
    map.put("GHS", new Currency("GHS", "GHS", ",", ".", 2, FLAG_SYMBOL_LEFT));
    map.put("GTQ", new Currency("GTQ", "Q", ",", ".", 2, FLAG_SYMBOL_LEFT));
    map.put("HKD", new Currency("HK$", "$", ",", ".", 2, FLAG_SYMBOL_LEFT));
    map.put("HNL", new Currency("HNL", "L", ",", ".", 2, FLAG_SYMBOL_LEFT | FLAG_SPACE_BETWEEN));
    map.put("HRK", new Currency("HRK", "kn", ".", ",", 2, FLAG_SPACE_BETWEEN));
    map.put("HUF", new Currency("HUF", "Ft", " ", ",", 2, FLAG_SPACE_BETWEEN));
    map.put("IDR", new Currency("IDR", "Rp", ".", ",", 2, FLAG_SYMBOL_LEFT));
    map.put("ILS", new Currency("₪", "₪", ",", ".", 2, FLAG_SYMBOL_LEFT | FLAG_SPACE_BETWEEN));
    map.put("INR", new Currency("₹", "₹", ",", ".", 2, FLAG_SYMBOL_LEFT));
    map.put("IQD", new Currency("IQD", "د.ع.‏", ",", ".", 3, FLAG_SYMBOL_LEFT | FLAG_SPACE_BETWEEN));
    map.put("IRR", new Currency("IRR", "ريال", ",", ".", 2, FLAG_SPACE_BETWEEN));
    map.put("ISK", new Currency("ISK", "kr", ".", ",", 0, FLAG_SPACE_BETWEEN));
    map.put("JMD", new Currency("JMD", "$", ",", ".", 2, FLAG_SYMBOL_LEFT));
    map.put("JOD", new Currency("JOD", "JOD", ",", ".", 3, FLAG_SYMBOL_LEFT));
    map.put("JPY", new Currency("¥", "￥", ",", ".", 0, FLAG_SYMBOL_LEFT));
    map.put("KES", new Currency("KES", "Ksh", ",", ".", 2, FLAG_SYMBOL_LEFT));
    map.put("KGS", new Currency("KGS", "KGS", " ", ",", 2, FLAG_SPACE_BETWEEN));
    map.put("KRW", new Currency("₩", "₩", ",", ".", 0, FLAG_SYMBOL_LEFT));
    map.put("KZT", new Currency("KZT", "₸", " ", ",", 2, FLAG_SYMBOL_LEFT));
    map.put("LBP", new Currency("LBP", "ل.ل.‏", ",", ".", 2, FLAG_SYMBOL_LEFT | FLAG_SPACE_BETWEEN));
    map.put("LKR", new Currency("LKR", "රු.", ",", ".", 2, FLAG_SYMBOL_LEFT | FLAG_SPACE_BETWEEN));
    map.put("MAD", new Currency("MAD", "د.م.‏", ",", ".", 2, FLAG_SYMBOL_LEFT | FLAG_SPACE_BETWEEN));
    map.put("MDL", new Currency("MDL", "MDL", ",", ".", 2, FLAG_SPACE_BETWEEN));
    map.put("MMK", new Currency("MMK", "MMK", ",", ".", 2, FLAG_SYMBOL_LEFT));
    map.put("MNT", new Currency("MNT", "MNT", " ", ",", 2, FLAG_SYMBOL_LEFT));
    map.put("MOP", new Currency("MOP", "MOP", ",", ".", 2, FLAG_SYMBOL_LEFT));
    map.put("MUR", new Currency("MUR", "MUR", ",", ".", 2, FLAG_SYMBOL_LEFT));
    map.put("MVR", new Currency("MVR", "MVR", ",", ".", 2, FLAG_SPACE_BETWEEN));
    map.put("MXN", new Currency("MX$", "$", ",", ".", 2, FLAG_SYMBOL_LEFT));
    map.put("MYR", new Currency("MYR", "RM", ",", ".", 2, FLAG_SYMBOL_LEFT));
    map.put("MZN", new Currency("MZN", "MTn", ",", ".", 2, FLAG_SYMBOL_LEFT));
    map.put("NGN", new Currency("NGN", "₦", ",", ".", 2, FLAG_SYMBOL_LEFT));
    map.put("NIO", new Currency("NIO", "C$", ",", ".", 2, FLAG_SYMBOL_LEFT | FLAG_SPACE_BETWEEN));
    map.put("NOK", new Currency("NOK", "kr", " ", ",", 2, FLAG_SYMBOL_LEFT | FLAG_SPACE_BETWEEN));
    map.put("NPR", new Currency("NPR", "नेरू", ",", ".", 2, FLAG_SYMBOL_LEFT));
    map.put("NZD", new Currency("NZ$", "$", ",", ".", 2, FLAG_SYMBOL_LEFT));
    map.put("PAB", new Currency("PAB", "B/.", ",", ".", 2, FLAG_SYMBOL_LEFT | FLAG_SPACE_BETWEEN));
    map.put("PEN", new Currency("PEN", "S/.", ",", ".", 2, FLAG_SYMBOL_LEFT | FLAG_SPACE_BETWEEN));
    map.put("PHP", new Currency("PHP", "₱", ",", ".", 2, FLAG_SYMBOL_LEFT));
    map.put("PKR", new Currency("PKR", "₨", ",", ".", 2, FLAG_SYMBOL_LEFT));
    map.put("PLN", new Currency("PLN", "zł", " ", ",", 2, FLAG_SPACE_BETWEEN));
    map.put("PYG", new Currency("PYG", "₲", ".", ",", 0, FLAG_SYMBOL_LEFT | FLAG_SPACE_BETWEEN));
    map.put("QAR", new Currency("QAR", "ر.ق.‏", ",", ".", 2, FLAG_SYMBOL_LEFT | FLAG_SPACE_BETWEEN));
    map.put("RON", new Currency("RON", "RON", ".", ",", 2, FLAG_SPACE_BETWEEN));
    map.put("RSD", new Currency("RSD", "дин.", ".", ",", 2, FLAG_SPACE_BETWEEN));
    map.put("RUB", new Currency("RUB", "₽", " ", ",", 2, FLAG_SPACE_BETWEEN));
    map.put("SAR", new Currency("SAR", "ر.س.‏", ",", ".", 2, FLAG_SYMBOL_LEFT | FLAG_SPACE_BETWEEN));
    map.put("SEK", new Currency("SEK", "kr", ".", ",", 2, FLAG_SPACE_BETWEEN));
    map.put("SGD", new Currency("SGD", "$", ",", ".", 2, FLAG_SYMBOL_LEFT));
    map.put("SYP", new Currency("SYP", "ل.س.‏", ",", ".", 2, FLAG_SYMBOL_LEFT | FLAG_SPACE_BETWEEN));
    map.put("THB", new Currency("฿", "฿", ",", ".", 2, FLAG_SYMBOL_LEFT));
    map.put("TJS", new Currency("TJS", "TJS", " ", ",", 2, FLAG_SPACE_BETWEEN));
    map.put("TRY", new Currency("TRY", "TL", ".", ",", 2, FLAG_SPACE_BETWEEN));
    map.put("TTD", new Currency("TTD", "$", ",", ".", 2, FLAG_SYMBOL_LEFT));
    map.put("TWD", new Currency("NT$", "NT$", ",", ".", 2, FLAG_SYMBOL_LEFT));
    map.put("TZS", new Currency("TZS", "TSh", ",", ".", 2, FLAG_SYMBOL_LEFT));
    map.put("UAH", new Currency("UAH", "₴", " ", ",", 2, 0));
    map.put("UGX", new Currency("UGX", "USh", ",", ".", 0, FLAG_SYMBOL_LEFT));
    map.put("USD", new Currency("$", "$", ",", ".", 2, FLAG_SYMBOL_LEFT));
    map.put("UYU", new Currency("UYU", "$", ".", ",", 2, FLAG_SYMBOL_LEFT | FLAG_SPACE_BETWEEN));
    map.put("UZS", new Currency("UZS", "UZS", " ", ",", 2, FLAG_SPACE_BETWEEN));
    map.put("VND", new Currency("₫", "₫", ".", ",", 0, FLAG_SPACE_BETWEEN));
    map.put("YER", new Currency("YER", "ر.ي.‏", ",", ".", 2, FLAG_SYMBOL_LEFT | FLAG_SPACE_BETWEEN));
    map.put("ZAR", new Currency("ZAR", "R", ",", ".", 2, FLAG_SYMBOL_LEFT | FLAG_SPACE_BETWEEN));

    return map;
  }

  public static Currency getCurrency (String currency) {
    if (!StringUtils.isEmpty(currency)) {
      Currency data = MAP.get(currency);
      if (data != null) {
        return data;
      }
    }
    return DEFAULT_CURRENCY;
  }
}
