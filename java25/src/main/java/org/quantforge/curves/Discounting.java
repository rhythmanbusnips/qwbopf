// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
package org.quantforge.curves;

import java.time.LocalDate;

/** Anything that gives a discount factor for a date: a pillar curve or a step curve. */
public interface Discounting {
    double discount(LocalDate d);
}
