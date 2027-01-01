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
 */

package me.vkryl.core

import java.math.BigDecimal
import java.util.Currency
import java.util.Locale
import java.util.concurrent.ConcurrentHashMap
import kotlin.math.abs

class AmountFormat(
  private val language: String,
  private val isRtlLanguage: Boolean,
  private val drawsSign: (String) -> Boolean
) {
  fun signOrCode(currency: String): String = signOf(currency) ?: currency

  fun format(currency: String, amount: Long, keepZeroFraction: Boolean): String {
    val data = CurrencyUtils.getCurrency(currency)
    val value = valueOf(data, abs(amount), currencyExp(currency), keepZeroFraction)
    val minus = if (amount < 0) MINUS else ""
    val sign = signOf(currency) ?: return minus + currency + NBSP + value
    val hasSpace = sign == currency ||
      BitwiseUtils.hasFlag(data.flags, CurrencyUtils.FLAG_SPACE_BETWEEN)
    val space = if (hasSpace) NBSP else ""
    val isSignFirst = BitwiseUtils.hasFlag(data.flags, CurrencyUtils.FLAG_SYMBOL_LEFT)
    if (amount < 0 && sign.any(::isRightToLeft)) {
      // The marks keep the minus at the number, not among right-to-left letters
      val number = LEFT_TO_RIGHT_MARK + minus + value
      return if (isSignFirst) sign + space + number else RIGHT_TO_LEFT_MARK + number + space + sign
    }
    return minus + if (isSignFirst) sign + space + value else value + space + sign
  }

  private fun signOf(currency: String): String? {
    val data = CurrencyUtils.MAP[currency] ?: return null
    val newSign = NEW_SIGNS[currency]
    val ownSign = data.shortSymbol
    return when {
      newSign != null && drawsSign(newSign) -> newSign
      data.symbol != currency -> data.symbol
      ownSign in UNIQUE_SIGNS || isKnownInLanguage(currency, ownSign) -> ownSign
      else -> null
    }
  }

  private fun isKnownInLanguage(currency: String, sign: String): Boolean =
    // Most countries have English beside their own language
    language != "en" &&
      sign != US_DOLLAR_SIGN &&
      (isRtlLanguage || sign.none(::isRightToLeft)) &&
      currency in currenciesOf(language)
}

private val NEW_SIGNS = mapOf(
  "SAR" to "\u20C1",
  "MVR" to "\u20C2",
  "AED" to "\u20C3"
)
private val UNIQUE_SIGNS = setOf("৳", "₡", "₦", "₱", "₲", "₴", "₸", "₽")
private const val US_DOLLAR_SIGN = "$"
private const val MINUS = "\u2212"
private const val NBSP = "\u00A0"
private const val LEFT_TO_RIGHT_MARK = "\u200E"
private const val RIGHT_TO_LEFT_MARK = "\u200F"

private fun isRightToLeft(c: Char): Boolean = when (Character.getDirectionality(c)) {
  Character.DIRECTIONALITY_RIGHT_TO_LEFT, Character.DIRECTIONALITY_RIGHT_TO_LEFT_ARABIC -> true
  else -> false
}

fun currencyExp(currency: String): Int = CurrencyUtils.MAP[currency]?.exp ?: try {
  // The table has only currencies that Telegram takes payments in
  Currency.getInstance(currency).defaultFractionDigits
} catch (e: IllegalArgumentException) {
  CurrencyUtils.DEFAULT_CURRENCY.exp
}

private fun valueOf(
  data: CurrencyUtils.Currency,
  amount: Long,
  exp: Int,
  keepZeroFraction: Boolean
): String {
  val value = BigDecimal.valueOf(amount, exp).toPlainString()
  val integer = value.substringBefore('.')
    .reversed().chunked(3).joinToString(data.thousandSeparator).reversed()
  val fraction = value.substringAfter('.', "")
  val hasFraction = fraction.any { keepZeroFraction || it != '0' }
  return if (hasFraction) integer + data.decimalSeparator + fraction else integer
}

private val languageCurrencies = ConcurrentHashMap<String, Set<String>>()

private fun currenciesOf(language: String): Set<String> = languageCurrencies.getOrPut(language) {
  Locale.getAvailableLocales()
    .filter {
      it.language == language && it.country.length == 2
    }
    .mapNotNull(::currencyOf)
    .toSet()
}

private fun currencyOf(locale: Locale): String? = try {
  Currency.getInstance(locale)?.currencyCode
} catch (e: IllegalArgumentException) {
  null
}
