package uk.co.sundroid.util.astro

import java.util.Calendar
import java.util.Calendar.*
import java.util.TimeZone
import java.util.TreeSet

import uk.co.sundroid.util.astro.YearData.EventType.*

object YearData {

    const val MIN_YEAR = 2000
    const val MAX_YEAR = 2099

    private const val GENERATED_START_YEAR = 2026
    private const val WIKI = "http://en.m.wikipedia.org/wiki/"

    fun getYearEvents(year: Int, timeZone: TimeZone): MutableSet<Event> {

        if (year in GENERATED_START_YEAR..MAX_YEAR) {
            return getGeneratedYearEvents(year, timeZone)
        }

        val eventsSet = TreeSet<Event>()

        eventsSet.apply {
            when (year) {
                2000 -> {
                    add(event(EARTH_PERIHELION, timeZone, JANUARY, 3, 2000, 5, 0, null, "${WIKI}Apsis#The_perihelion_and_aphelion_of_the_Earth"))
                    add(event(EARTH_APHELION, timeZone, JULY, 4, 2000, 0, 0, null, "${WIKI}Apsis#The_perihelion_and_aphelion_of_the_Earth"))
                    add(event(MARCH_EQUINOX, timeZone, MARCH, 20, 2000, 7, 35))
                    add(event(SEPTEMBER_EQUINOX, timeZone, SEPTEMBER, 22, 2000, 17, 28))
                    add(event(NORTHERN_SOLSTICE, timeZone, JUNE, 21, 2000, 1, 48))
                    add(event(SOUTHERN_SOLSTICE, timeZone, DECEMBER, 21, 2000, 13, 37))
                    add(event(TOTAL_LUNAR, timeZone, JANUARY, 21, 2000, 4, 45, null, "${WIKI}January_2000_lunar_eclipse"))
                    add(event(PARTIAL_SOLAR, timeZone, FEBRUARY, 5, 2000, 12, 50, "Magnitude: 0.579", "${WIKI}Solar_eclipse_of_February_5,_2000"))
                    add(event(PARTIAL_SOLAR, timeZone, JULY, 1, 2000, 19, 34, "Magnitude: 0.477", "${WIKI}Solar_eclipse_of_July_1,_2000"))
                    add(event(TOTAL_LUNAR, timeZone, JULY, 16, 2000, 13, 57, null, "${WIKI}July_2000_lunar_eclipse"))
                    add(event(PARTIAL_SOLAR, timeZone, JULY, 31, 2000, 2, 14, "Magnitude: 0.603", "${WIKI}Solar_eclipse_of_July_31,_2000"))
                    add(event(PARTIAL_SOLAR, timeZone, DECEMBER, 25, 2000, 17, 36, "Magnitude: 0.723", "${WIKI}Solar_eclipse_of_December_25,_2000"))
                }
                2001 -> {
                    add(event(EARTH_PERIHELION, timeZone, JANUARY, 4, 2001, 9, 0, null, "${WIKI}Apsis#The_perihelion_and_aphelion_of_the_Earth"))
                    add(event(EARTH_APHELION, timeZone, JULY, 4, 2001, 14, 0, null, "${WIKI}Apsis#The_perihelion_and_aphelion_of_the_Earth"))
                    add(event(MARCH_EQUINOX, timeZone, MARCH, 20, 2001, 13, 31))
                    add(event(SEPTEMBER_EQUINOX, timeZone, SEPTEMBER, 22, 2001, 23, 4))
                    add(event(NORTHERN_SOLSTICE, timeZone, JUNE, 21, 2001, 7, 38))
                    add(event(SOUTHERN_SOLSTICE, timeZone, DECEMBER, 21, 2001, 19, 21))
                    add(event(TOTAL_LUNAR, timeZone, JANUARY, 9, 2001, 20, 22, null, "${WIKI}January_2001_lunar_eclipse"))
                    add(event(TOTAL_SOLAR, timeZone, JUNE, 21, 2001, 12, 5, "Magnitude: 1.050", "${WIKI}Solar_eclipse_of_June_21,_2001"))
                    add(event(PARTIAL_LUNAR, timeZone, JULY, 5, 2001, 14, 56, null, "${WIKI}July_2001_lunar_eclipse"))
                    add(event(ANNULAR_SOLAR, timeZone, DECEMBER, 14, 2001, 20, 53, "Magnitude: 0.968", "${WIKI}Solar_eclipse_of_December_14,_2001"))
                    add(event(PENUMBRAL_LUNAR, timeZone, DECEMBER, 30, 2001, 10, 30, null, "${WIKI}December_2001_lunar_eclipse"))
                }
                2002 -> {
                    add(event(EARTH_PERIHELION, timeZone, JANUARY, 2, 2002, 14, 0, null, "${WIKI}Apsis#The_perihelion_and_aphelion_of_the_Earth"))
                    add(event(EARTH_APHELION, timeZone, JULY, 6, 2002, 4, 0, null, "${WIKI}Apsis#The_perihelion_and_aphelion_of_the_Earth"))
                    add(event(MARCH_EQUINOX, timeZone, MARCH, 20, 2002, 19, 16))
                    add(event(SEPTEMBER_EQUINOX, timeZone, SEPTEMBER, 23, 2002, 4, 55))
                    add(event(NORTHERN_SOLSTICE, timeZone, JUNE, 21, 2002, 13, 24))
                    add(event(SOUTHERN_SOLSTICE, timeZone, DECEMBER, 22, 2002, 1, 14))
                    add(event(PENUMBRAL_LUNAR, timeZone, MAY, 26, 2002, 12, 4, null, "${WIKI}May_2002_lunar_eclipse"))
                    add(event(ANNULAR_SOLAR, timeZone, JUNE, 10, 2002, 23, 45, "Magnitude: 0.996", "${WIKI}Solar_eclipse_of_June_10,_2002"))
                    add(event(PENUMBRAL_LUNAR, timeZone, JUNE, 24, 2002, 21, 28, null, "${WIKI}June_2002_lunar_eclipse"))
                    add(event(PENUMBRAL_LUNAR, timeZone, NOVEMBER, 20, 2002, 1, 48, null, "${WIKI}November_2002_lunar_eclipse"))
                    add(event(TOTAL_SOLAR, timeZone, DECEMBER, 4, 2002, 7, 32, "Magnitude: 1.024", "${WIKI}Solar_eclipse_of_December_4,_2002"))
                }
                2003 -> {
                    add(event(EARTH_PERIHELION, timeZone, JANUARY, 4, 2003, 5, 0, null, "${WIKI}Apsis#The_perihelion_and_aphelion_of_the_Earth"))
                    add(event(EARTH_APHELION, timeZone, JULY, 4, 2003, 6, 0, null, "${WIKI}Apsis#The_perihelion_and_aphelion_of_the_Earth"))
                    add(event(MARCH_EQUINOX, timeZone, MARCH, 21, 2003, 1, 0))
                    add(event(SEPTEMBER_EQUINOX, timeZone, SEPTEMBER, 23, 2003, 10, 47))
                    add(event(NORTHERN_SOLSTICE, timeZone, JUNE, 21, 2003, 19, 10))
                    add(event(SOUTHERN_SOLSTICE, timeZone, DECEMBER, 22, 2003, 7, 4))
                    add(event(TOTAL_LUNAR, timeZone, MAY, 16, 2003, 3, 41, null, "${WIKI}May_2003_lunar_eclipse"))
                    add(event(ANNULAR_SOLAR, timeZone, MAY, 31, 2003, 4, 9, "Magnitude: 0.938", "${WIKI}Solar_eclipse_of_May_31,_2003"))
                    add(event(TOTAL_LUNAR, timeZone, NOVEMBER, 9, 2003, 1, 20, null, "${WIKI}November_2003_lunar_eclipse"))
                    add(event(TOTAL_SOLAR, timeZone, NOVEMBER, 23, 2003, 22, 50, "Magnitude: 1.038", "${WIKI}Solar_eclipse_of_November_23,_2003"))
                }
                2004 -> {
                    add(event(EARTH_PERIHELION, timeZone, JANUARY, 4, 2004, 18, 0, null, "${WIKI}Apsis#The_perihelion_and_aphelion_of_the_Earth"))
                    add(event(EARTH_APHELION, timeZone, JULY, 5, 2004, 11, 0, null, "${WIKI}Apsis#The_perihelion_and_aphelion_of_the_Earth"))
                    add(event(MARCH_EQUINOX, timeZone, MARCH, 20, 2004, 6, 49))
                    add(event(SEPTEMBER_EQUINOX, timeZone, SEPTEMBER, 22, 2004, 16, 30))
                    add(event(NORTHERN_SOLSTICE, timeZone, JUNE, 21, 2004, 0, 57))
                    add(event(SOUTHERN_SOLSTICE, timeZone, DECEMBER, 21, 2004, 12, 42))
                    add(event(PARTIAL_SOLAR, timeZone, APRIL, 19, 2004, 13, 35, "Magnitude: 0.737", "${WIKI}Solar_eclipse_of_April_19,_2004"))
                    add(event(TOTAL_LUNAR, timeZone, MAY, 4, 2004, 20, 31, null, "${WIKI}May_2004_lunar_eclipse"))
                    add(event(PARTIAL_SOLAR, timeZone, OCTOBER, 14, 2004, 3, 0, "Magnitude: 0.928", "${WIKI}Solar_eclipse_of_October_14,_2004"))
                    add(event(TOTAL_LUNAR, timeZone, OCTOBER, 28, 2004, 3, 5, null, "${WIKI}October_2004_lunar_eclipse"))
                }
                2005 -> {
                    add(event(EARTH_PERIHELION, timeZone, JANUARY, 2, 2005, 1, 0, null, "${WIKI}Apsis#The_perihelion_and_aphelion_of_the_Earth"))
                    add(event(EARTH_APHELION, timeZone, JULY, 5, 2005, 5, 0, null, "${WIKI}Apsis#The_perihelion_and_aphelion_of_the_Earth"))
                    add(event(MARCH_EQUINOX, timeZone, MARCH, 20, 2005, 12, 33))
                    add(event(SEPTEMBER_EQUINOX, timeZone, SEPTEMBER, 22, 2005, 22, 23))
                    add(event(NORTHERN_SOLSTICE, timeZone, JUNE, 21, 2005, 6, 46))
                    add(event(SOUTHERN_SOLSTICE, timeZone, DECEMBER, 21, 2005, 18, 35))
                    add(event(HYBRID_SOLAR, timeZone, APRIL, 8, 2005, 20, 37, "Magnitude: 1.007", "${WIKI}Solar_eclipse_of_April_8,_2005"))
                    add(event(PENUMBRAL_LUNAR, timeZone, APRIL, 24, 2005, 9, 56, null, "${WIKI}April_2005_lunar_eclipse"))
                    add(event(ANNULAR_SOLAR, timeZone, OCTOBER, 3, 2005, 10, 33, "Magnitude: 0.958", "${WIKI}Solar_eclipse_of_October_3,_2005"))
                    add(event(PARTIAL_LUNAR, timeZone, OCTOBER, 17, 2005, 12, 4, null, "${WIKI}October_2005_lunar_eclipse"))
                }
                2006 -> {
                    add(event(EARTH_PERIHELION, timeZone, JANUARY, 4, 2006, 16, 0, null, "${WIKI}Apsis#The_perihelion_and_aphelion_of_the_Earth"))
                    add(event(EARTH_APHELION, timeZone, JULY, 3, 2006, 23, 0, null, "${WIKI}Apsis#The_perihelion_and_aphelion_of_the_Earth"))
                    add(event(MARCH_EQUINOX, timeZone, MARCH, 20, 2006, 18, 26))
                    add(event(SEPTEMBER_EQUINOX, timeZone, SEPTEMBER, 23, 2006, 4, 3))
                    add(event(NORTHERN_SOLSTICE, timeZone, JUNE, 21, 2006, 12, 26))
                    add(event(SOUTHERN_SOLSTICE, timeZone, DECEMBER, 22, 2006, 0, 22))
                    add(event(PENUMBRAL_LUNAR, timeZone, MARCH, 14, 2006, 23, 49, null, "${WIKI}March_2006_lunar_eclipse"))
                    add(event(TOTAL_SOLAR, timeZone, MARCH, 29, 2006, 10, 12, "Magnitude: 1.052", "${WIKI}Solar_eclipse_of_March_29,_2006"))
                    add(event(PARTIAL_LUNAR, timeZone, SEPTEMBER, 7, 2006, 18, 52, null, "${WIKI}September_2006_lunar_eclipse"))
                    add(event(ANNULAR_SOLAR, timeZone, SEPTEMBER, 22, 2006, 11, 41, "Magnitude: 0.935", "${WIKI}Solar_eclipse_of_September_22,_2006"))
                }
                2007 -> {
                    add(event(EARTH_PERIHELION, timeZone, JANUARY, 3, 2007, 20, 0, null, "${WIKI}Apsis#The_perihelion_and_aphelion_of_the_Earth"))
                    add(event(EARTH_APHELION, timeZone, JULY, 7, 2007, 0, 0, null, "${WIKI}Apsis#The_perihelion_and_aphelion_of_the_Earth"))
                    add(event(MARCH_EQUINOX, timeZone, MARCH, 21, 2007, 0, 7))
                    add(event(SEPTEMBER_EQUINOX, timeZone, SEPTEMBER, 23, 2007, 9, 51))
                    add(event(NORTHERN_SOLSTICE, timeZone, JUNE, 21, 2007, 18, 6))
                    add(event(SOUTHERN_SOLSTICE, timeZone, DECEMBER, 22, 2007, 6, 8))
                    add(event(TOTAL_LUNAR, timeZone, MARCH, 3, 2007, 23, 22, null, "${WIKI}March_2007_lunar_eclipse"))
                    add(event(PARTIAL_SOLAR, timeZone, MARCH, 19, 2007, 2, 33, "Magnitude: 0.876", "${WIKI}Solar_eclipse_of_March_19,_2007"))
                    add(event(TOTAL_LUNAR, timeZone, AUGUST, 28, 2007, 10, 38, null, "${WIKI}August_2007_lunar_eclipse"))
                    add(event(PARTIAL_SOLAR, timeZone, SEPTEMBER, 11, 2007, 12, 32, "Magnitude: 0.751", "${WIKI}Solar_eclipse_of_September_11,_2007"))
                }
                2008 -> {
                    add(event(EARTH_PERIHELION, timeZone, JANUARY, 3, 2008, 0, 0, null, "${WIKI}Apsis#The_perihelion_and_aphelion_of_the_Earth"))
                    add(event(EARTH_APHELION, timeZone, JULY, 4, 2008, 8, 0, null, "${WIKI}Apsis#The_perihelion_and_aphelion_of_the_Earth"))
                    add(event(MARCH_EQUINOX, timeZone, MARCH, 20, 2008, 5, 48))
                    add(event(SEPTEMBER_EQUINOX, timeZone, SEPTEMBER, 22, 2008, 15, 44))
                    add(event(NORTHERN_SOLSTICE, timeZone, JUNE, 20, 2008, 23, 59))
                    add(event(SOUTHERN_SOLSTICE, timeZone, DECEMBER, 21, 2008, 12, 4))
                    add(event(ANNULAR_SOLAR, timeZone, FEBRUARY, 7, 2008, 3, 56, "Magnitude: 0.965", "${WIKI}Solar_eclipse_of_February_7,_2008"))
                    add(event(TOTAL_LUNAR, timeZone, FEBRUARY, 21, 2008, 3, 27, null, "${WIKI}February_2008_lunar_eclipse"))
                    add(event(TOTAL_SOLAR, timeZone, AUGUST, 1, 2008, 10, 22, "Magnitude: 1.039", "${WIKI}Solar_eclipse_of_August_1,_2008"))
                    add(event(PARTIAL_LUNAR, timeZone, AUGUST, 16, 2008, 21, 11, null, "${WIKI}August_2008_lunar_eclipse"))
                }
                2009 -> {
                    add(event(EARTH_PERIHELION, timeZone, JANUARY, 4, 2009, 15, 0, null, "${WIKI}Apsis#The_perihelion_and_aphelion_of_the_Earth"))
                    add(event(EARTH_APHELION, timeZone, JULY, 4, 2009, 2, 0, null, "${WIKI}Apsis#The_perihelion_and_aphelion_of_the_Earth"))
                    add(event(MARCH_EQUINOX, timeZone, MARCH, 20, 2009, 11, 44))
                    add(event(SEPTEMBER_EQUINOX, timeZone, SEPTEMBER, 22, 2009, 21, 18))
                    add(event(NORTHERN_SOLSTICE, timeZone, JUNE, 21, 2009, 5, 45))
                    add(event(SOUTHERN_SOLSTICE, timeZone, DECEMBER, 21, 2009, 17, 47))
                    add(event(ANNULAR_SOLAR, timeZone, JANUARY, 26, 2009, 8, 0, "Magnitude: 0.928", "${WIKI}Solar_eclipse_of_January_26,_2009"))
                    add(event(PENUMBRAL_LUNAR, timeZone, FEBRUARY, 9, 2009, 14, 39, null, "${WIKI}February_2009_lunar_eclipse"))
                    add(event(PENUMBRAL_LUNAR, timeZone, JULY, 7, 2009, 9, 40, null, "${WIKI}July_2009_lunar_eclipse"))
                    add(event(TOTAL_SOLAR, timeZone, JULY, 22, 2009, 2, 36, "Magnitude: 1.080", "${WIKI}July_2009_lunar_eclipse"))
                    add(event(PENUMBRAL_LUNAR, timeZone, AUGUST, 6, 2009, 0, 40, null, "${WIKI}August_2009_lunar_eclipse"))
                    add(event(PARTIAL_LUNAR, timeZone, DECEMBER, 31, 2009, 19, 24, null, "${WIKI}December_2009_lunar_eclipse"))
                }
                2010 -> {
                    add(event(EARTH_PERIHELION, timeZone, JANUARY, 3, 2010, 0, 9, null, "${WIKI}Apsis#The_perihelion_and_aphelion_of_the_Earth"))
                    add(event(EARTH_APHELION, timeZone, JULY, 6, 2010, 11, 30, null, "${WIKI}Apsis#The_perihelion_and_aphelion_of_the_Earth"))
                    add(event(MARCH_EQUINOX, timeZone, MARCH, 20, 2010, 17, 32))
                    add(event(SEPTEMBER_EQUINOX, timeZone, SEPTEMBER, 23, 2010, 3, 9))
                    add(event(NORTHERN_SOLSTICE, timeZone, JUNE, 21, 2010, 11, 28))
                    add(event(SOUTHERN_SOLSTICE, timeZone, DECEMBER, 21, 2010, 23, 38))
                    add(event(ANNULAR_SOLAR, timeZone, JANUARY, 15, 2010, 7, 8, "Magnitude: 0.919", "${WIKI}Solar_eclipse_of_January_15,_2010"))
                    add(event(PARTIAL_LUNAR, timeZone, JUNE, 26, 2010, 11, 40, null, "${WIKI}June_2010_lunar_eclipse"))
                    add(event(TOTAL_SOLAR, timeZone, JULY, 11, 2010, 19, 35, "Magnitude: 1.058", "${WIKI}Solar_eclipse_of_July_11,_2010"))
                    add(event(TOTAL_LUNAR, timeZone, DECEMBER, 21, 2010, 8, 18, null, "${WIKI}December_2010_lunar_eclipse"))
                }
                2011 -> {
                    add(event(EARTH_PERIHELION, timeZone, JANUARY, 3, 2011, 18, 32, null, "${WIKI}Apsis#The_perihelion_and_aphelion_of_the_Earth"))
                    add(event(EARTH_APHELION, timeZone, JULY, 4, 2011, 14, 54, null, "${WIKI}Apsis#The_perihelion_and_aphelion_of_the_Earth"))
                    add(event(MARCH_EQUINOX, timeZone, MARCH, 20, 2011, 23, 21))
                    add(event(SEPTEMBER_EQUINOX, timeZone, SEPTEMBER, 23, 2011, 9, 4))
                    add(event(NORTHERN_SOLSTICE, timeZone, JUNE, 21, 2011, 17, 16))
                    add(event(SOUTHERN_SOLSTICE, timeZone, DECEMBER, 22, 2011, 5, 30))
                    add(event(PARTIAL_SOLAR, timeZone, JANUARY, 4, 2011, 8, 52, "Magnitude: 0.858", "${WIKI}Solar_eclipse_of_January_4,_2011"))
                    add(event(PARTIAL_SOLAR, timeZone, JUNE, 1, 2011, 21, 17, "Magnitude: 0.601", "${WIKI}Solar_eclipse_of_June_1,_2011"))
                    add(event(TOTAL_LUNAR, timeZone, JUNE, 15, 2011, 20, 14, null, "${WIKI}June_2011_lunar_eclipse"))
                    add(event(PARTIAL_SOLAR, timeZone, JULY, 1, 2011, 8, 39, "Magnitude: 0.097", "${WIKI}Solar_eclipse_of_July_1,_2011"))
                    add(event(PARTIAL_SOLAR, timeZone, NOVEMBER, 25, 2011, 6, 21, "Magnitude: 0.905", "${WIKI}Solar_eclipse_of_November_25,_2011"))
                    add(event(TOTAL_LUNAR, timeZone, DECEMBER, 10, 2011, 14, 33, null, "${WIKI}December_2011_lunar_eclipse"))
                }
                2012 -> {
                    add(event(EARTH_PERIHELION, timeZone, JANUARY, 5, 2012, 0, 32, null, "${WIKI}Apsis#The_perihelion_and_aphelion_of_the_Earth"))
                    add(event(EARTH_APHELION, timeZone, JULY, 5, 2012, 3, 32, null, "${WIKI}Apsis#The_perihelion_and_aphelion_of_the_Earth"))
                    add(event(MARCH_EQUINOX, timeZone, MARCH, 20, 2012, 5, 14))
                    add(event(SEPTEMBER_EQUINOX, timeZone, SEPTEMBER, 22, 2012, 14, 49))
                    add(event(NORTHERN_SOLSTICE, timeZone, JUNE, 20, 2012, 23, 9))
                    add(event(SOUTHERN_SOLSTICE, timeZone, DECEMBER, 21, 2012, 11, 11))
                    add(event(ANNULAR_SOLAR, timeZone, MAY, 20, 2012, 23, 54, "Magnitude: 0.944", "${WIKI}Solar_eclipse_of_May_20,_2012"))
                    add(event(TOTAL_SOLAR, timeZone, NOVEMBER, 13, 2012, 22, 13, "Magnitude: 1.050", "${WIKI}Solar_eclipse_of_November_13,_2012"))
                    add(event(PARTIAL_LUNAR, timeZone, JUNE, 4, 2012, 11, 4, null, "${WIKI}June_2012_lunar_eclipse"))
                    add(event(PENUMBRAL_LUNAR, timeZone, NOVEMBER, 28, 2012, 14, 34, null, "${WIKI}November_2012_lunar_eclipse"))
                }
                2013 -> {
                    add(event(EARTH_PERIHELION, timeZone, JANUARY, 2, 2013, 4, 38, null, "${WIKI}Apsis#The_perihelion_and_aphelion_of_the_Earth"))
                    add(event(EARTH_APHELION, timeZone, JULY, 5, 2013, 14, 44, null, "${WIKI}Apsis#The_perihelion_and_aphelion_of_the_Earth"))
                    add(event(MARCH_EQUINOX, timeZone, MARCH, 20, 2013, 11, 2))
                    add(event(SEPTEMBER_EQUINOX, timeZone, SEPTEMBER, 22, 2013, 20, 44))
                    add(event(NORTHERN_SOLSTICE, timeZone, JUNE, 21, 2013, 5, 4))
                    add(event(SOUTHERN_SOLSTICE, timeZone, DECEMBER, 21, 2013, 17, 11))
                    add(event(ANNULAR_SOLAR, timeZone, MAY, 10, 2013, 0, 26, "Magnitude: 0.954", "${WIKI}Solar_eclipse_of_May_10,_2013"))
                    add(event(HYBRID_SOLAR, timeZone, NOVEMBER, 3, 2013, 12, 48, "Magnitude: 1.016", "${WIKI}Solar_eclipse_of_November_3,_2013"))
                    add(event(PARTIAL_LUNAR, timeZone, APRIL, 25, 2013, 20, 9, null, "${WIKI}April_2013_lunar_eclipse"))
                    add(event(PENUMBRAL_LUNAR, timeZone, MAY, 25, 2013, 4, 11, null, "${WIKI}May_2013_lunar_eclipse"))
                    add(event(PENUMBRAL_LUNAR, timeZone, OCTOBER, 18, 2013, 23, 51, null, "${WIKI}October_2013_lunar_eclipse"))
                }
                2014 -> {
                    add(event(EARTH_PERIHELION, timeZone, JANUARY, 4, 2014, 11, 59, null, "${WIKI}Apsis#The_perihelion_and_aphelion_of_the_Earth"))
                    add(event(EARTH_APHELION, timeZone, JULY, 4, 2014, 0, 13, null, "${WIKI}Apsis#The_perihelion_and_aphelion_of_the_Earth"))
                    add(event(MARCH_EQUINOX, timeZone, MARCH, 20, 2014, 16, 57))
                    add(event(SEPTEMBER_EQUINOX, timeZone, SEPTEMBER, 23, 2014, 2, 29))
                    add(event(NORTHERN_SOLSTICE, timeZone, JUNE, 21, 2014, 10, 51))
                    add(event(SOUTHERN_SOLSTICE, timeZone, DECEMBER, 21, 2014, 23, 3))
                    add(event(ANNULAR_SOLAR, timeZone, APRIL, 29, 2014, 6, 5, "Magnitude: 0.987", "${WIKI}Solar_eclipse_of_April_29,_2014"))
                    add(event(PARTIAL_SOLAR, timeZone, OCTOBER, 23, 2014, 21, 46, "Magnitude: 0.811", "${WIKI}Solar_eclipse_of_October_23,_2014"))
                    add(event(TOTAL_LUNAR, timeZone, APRIL, 15, 2014, 7, 47, null, "${WIKI}April_2014_lunar_eclipse"))
                    add(event(TOTAL_LUNAR, timeZone, OCTOBER, 8, 2014, 10, 56, null, "${WIKI}October_2014_lunar_eclipse"))
                }
                2015 -> {
                    add(event(EARTH_PERIHELION, timeZone, JANUARY, 4, 2015, 6, 36, null, "${WIKI}Apsis#The_perihelion_and_aphelion_of_the_Earth"))
                    add(event(EARTH_APHELION, timeZone, JULY, 6, 2015, 19, 40, null, "${WIKI}Apsis#The_perihelion_and_aphelion_of_the_Earth"))
                    add(event(MARCH_EQUINOX, timeZone, MARCH, 20, 2015, 22, 45))
                    add(event(SEPTEMBER_EQUINOX, timeZone, SEPTEMBER, 23, 2015, 8, 21))
                    add(event(NORTHERN_SOLSTICE, timeZone, JUNE, 21, 2015, 16, 38))
                    add(event(SOUTHERN_SOLSTICE, timeZone, DECEMBER, 22, 2015, 4, 48))
                    add(event(TOTAL_SOLAR, timeZone, MARCH, 20, 2015, 9, 47, "Magnitude: 1.045", "${WIKI}Solar_eclipse_of_March_20,_2015"))
                    add(event(PARTIAL_SOLAR, timeZone, SEPTEMBER, 13, 2015, 6, 55, "Magnitude: 0.788", "${WIKI}Solar_eclipse_of_September_13,_2015"))
                    add(event(TOTAL_LUNAR, timeZone, APRIL, 4, 2015, 12, 1, null, "${WIKI}April_2015_lunar_eclipse"))
                    add(event(TOTAL_LUNAR, timeZone, SEPTEMBER, 28, 2015, 2, 48, null, "${WIKI}September_2015_lunar_eclipse"))
                }
                2016 -> {
                    add(event(EARTH_PERIHELION, timeZone, JANUARY, 2, 2016, 22, 49, null, "${WIKI}Apsis#The_perihelion_and_aphelion_of_the_Earth"))
                    add(event(EARTH_APHELION, timeZone, JULY, 4, 2016, 16, 24, null, "${WIKI}Apsis#The_perihelion_and_aphelion_of_the_Earth"))
                    add(event(MARCH_EQUINOX, timeZone, MARCH, 20, 2016, 4, 30))
                    add(event(SEPTEMBER_EQUINOX, timeZone, SEPTEMBER, 22, 2016, 14, 21))
                    add(event(NORTHERN_SOLSTICE, timeZone, JUNE, 20, 2016, 22, 34))
                    add(event(SOUTHERN_SOLSTICE, timeZone, DECEMBER, 21, 2016, 10, 44))
                    add(event(TOTAL_SOLAR, timeZone, MARCH, 9, 2016, 1, 58, "Magnitude: 1.045", "${WIKI}Solar_eclipse_of_March_9,_2016"))
                    add(event(ANNULAR_SOLAR, timeZone, SEPTEMBER, 1, 2016, 9, 8, "Magnitude: 0.974", "${WIKI}Solar_eclipse_of_September_1,_2016"))
                    add(event(PENUMBRAL_LUNAR, timeZone, MARCH, 23, 2016, 11, 48, null, "${WIKI}March_2016_lunar_eclipse"))
                    add(event(PENUMBRAL_LUNAR, timeZone, SEPTEMBER, 16, 2016, 18, 55, null, "${WIKI}September_2016_lunar_eclipse"))
                }
                2017 -> {
                    add(event(EARTH_PERIHELION, timeZone, JANUARY, 4, 2017, 14, 18, null, "${WIKI}Apsis#The_perihelion_and_aphelion_of_the_Earth"))
                    add(event(EARTH_APHELION, timeZone, JULY, 3, 2017, 20, 11, null, "${WIKI}Apsis#The_perihelion_and_aphelion_of_the_Earth"))
                    add(event(MARCH_EQUINOX, timeZone, MARCH, 20, 2017, 10, 28))
                    add(event(SEPTEMBER_EQUINOX, timeZone, SEPTEMBER, 22, 2017, 20, 2))
                    add(event(NORTHERN_SOLSTICE, timeZone, JUNE, 21, 2017, 4, 24))
                    add(event(SOUTHERN_SOLSTICE, timeZone, DECEMBER, 21, 2017, 16, 28))
                    add(event(ANNULAR_SOLAR, timeZone, FEBRUARY, 26, 2017, 14, 55, "Magnitude: 0.992", "${WIKI}Solar_eclipse_of_February_26,_2017"))
                    add(event(TOTAL_SOLAR, timeZone, AUGUST, 21, 2017, 18, 27, "Magnitude: 1.031", "${WIKI}Solar_eclipse_of_August_21,_2017"))
                    add(event(PENUMBRAL_LUNAR, timeZone, FEBRUARY, 11, 2017, 0, 45, null, "${WIKI}February_2017_lunar_eclipse"))
                    add(event(PARTIAL_LUNAR, timeZone, AUGUST, 7, 2017, 18, 22, null, "${WIKI}August_2017_lunar_eclipse"))
                }
                2018 -> {
                    add(event(EARTH_PERIHELION, timeZone, JANUARY, 3, 2018, 5, 35, null, "${WIKI}Apsis#The_perihelion_and_aphelion_of_the_Earth"))
                    add(event(EARTH_APHELION, timeZone, JULY, 6, 2018, 16, 47, null, "${WIKI}Apsis#The_perihelion_and_aphelion_of_the_Earth"))
                    add(event(MARCH_EQUINOX, timeZone, MARCH, 20, 2018, 16, 15))
                    add(event(SEPTEMBER_EQUINOX, timeZone, SEPTEMBER, 23, 2018, 1, 54))
                    add(event(NORTHERN_SOLSTICE, timeZone, JUNE, 21, 2018, 10, 7))
                    add(event(SOUTHERN_SOLSTICE, timeZone, DECEMBER, 21, 2018, 22, 23))
                    add(event(PARTIAL_SOLAR, timeZone, FEBRUARY, 15, 2018, 20, 53, "Magnitude: 0.599", "${WIKI}Solar_eclipse_of_February_15,_2018"))
                    add(event(PARTIAL_SOLAR, timeZone, JULY, 13, 2018, 3, 2, "Magnitude: 0.336", "${WIKI}Solar_eclipse_of_July_13,_2018"))
                    add(event(PARTIAL_SOLAR, timeZone, AUGUST, 11, 2018, 9, 47, "Magnitude: 0.737", "${WIKI}Solar_eclipse_of_August_11,_2018"))
                    add(event(TOTAL_LUNAR, timeZone, JANUARY, 31, 2018, 13, 31, null, "${WIKI}January_2018_lunar_eclipse"))
                    add(event(TOTAL_LUNAR, timeZone, JULY, 27, 2018, 20, 23, null, "${WIKI}July_2018_lunar_eclipse"))
                }
                2019 -> {
                    add(event(EARTH_PERIHELION, timeZone, JANUARY, 3, 2019, 5, 20, null, "${WIKI}Apsis#The_perihelion_and_aphelion_of_the_Earth"))
                    add(event(EARTH_APHELION, timeZone, JULY, 4, 2019, 22, 11, null, "${WIKI}Apsis#The_perihelion_and_aphelion_of_the_Earth"))
                    add(event(MARCH_EQUINOX, timeZone, MARCH, 20, 2019, 21, 58))
                    add(event(SEPTEMBER_EQUINOX, timeZone, SEPTEMBER, 23, 2019, 7, 50))
                    add(event(NORTHERN_SOLSTICE, timeZone, JUNE, 21, 2019, 15, 54))
                    add(event(SOUTHERN_SOLSTICE, timeZone, DECEMBER, 22, 2019, 4, 19))
                    add(event(PARTIAL_SOLAR, timeZone, JANUARY, 6, 2019, 1, 43, "Magnitude: 0.715", "${WIKI}Solar_eclipse_of_January_6,_2019"))
                    add(event(TOTAL_SOLAR, timeZone, JULY, 2, 2019, 19, 24, "Magnitude: 1.046", "${WIKI}Solar_eclipse_of_July_2,_2019"))
                    add(event(ANNULAR_SOLAR, timeZone, DECEMBER, 26, 2019, 5, 19, "Magnitude: 0.970", "${WIKI}Solar_eclipse_of_December_26,_2019"))
                    add(event(TOTAL_LUNAR, timeZone, JANUARY, 21, 2019, 5, 13, null, "${WIKI}January_2019_lunar_eclipse"))
                    add(event(PARTIAL_LUNAR, timeZone, JULY, 16, 2019, 21, 32, null, "${WIKI}July_2019_lunar_eclipse"))
                }
                2020 -> {
                    add(event(EARTH_PERIHELION, timeZone, JANUARY, 5, 2020, 7, 48, null, "${WIKI}Apsis#The_perihelion_and_aphelion_of_the_Earth"))
                    add(event(EARTH_APHELION, timeZone, JULY, 4, 2020, 11, 35, null, "${WIKI}Apsis#The_perihelion_and_aphelion_of_the_Earth"))
                    add(event(MARCH_EQUINOX, timeZone, MARCH, 20, 2020, 3, 50))
                    add(event(SEPTEMBER_EQUINOX, timeZone, SEPTEMBER, 22, 2020, 13, 31))
                    add(event(NORTHERN_SOLSTICE, timeZone, JUNE, 20, 2020, 21, 44))
                    add(event(SOUTHERN_SOLSTICE, timeZone, DECEMBER, 21, 2020, 10, 2))
                    add(event(ANNULAR_SOLAR, timeZone, JUNE, 21, 2020, 6, 41, "Magnitude: 0.994", "${WIKI}Solar_eclipse_of_June_21,_2020"))
                    add(event(TOTAL_SOLAR, timeZone, DECEMBER, 14, 2020, 16, 15, "Magnitude: 1.025", "${WIKI}Solar_eclipse_of_December_14,_2020"))
                    add(event(PENUMBRAL_LUNAR, timeZone, JANUARY, 10, 2020, 19, 11, null, "${WIKI}January_2020_lunar_eclipse"))
                    add(event(PENUMBRAL_LUNAR, timeZone, JUNE, 5, 2020, 19, 26, null, "${WIKI}June_2020_lunar_eclipse"))
                    add(event(PENUMBRAL_LUNAR, timeZone, JULY, 5, 2020, 4, 31, null, "${WIKI}July_2020_lunar_eclipse"))
                    add(event(PENUMBRAL_LUNAR, timeZone, NOVEMBER, 30, 2020, 9, 44, null, "${WIKI}November_2020_lunar_eclipse"))
                }
                2021 -> {
                    add(event(EARTH_PERIHELION, timeZone, JANUARY, 2, 2021, 13, 51, null, "${WIKI}Apsis#The_perihelion_and_aphelion_of_the_Earth"))
                    add(event(EARTH_APHELION, timeZone, JULY, 5, 2021, 22, 27, null, "${WIKI}Apsis#The_perihelion_and_aphelion_of_the_Earth"))
                    add(event(MARCH_EQUINOX, timeZone, MARCH, 20, 2021, 9, 37))
                    add(event(NORTHERN_SOLSTICE, timeZone, JUNE, 21, 2021, 3, 32))
                    add(event(SEPTEMBER_EQUINOX, timeZone, SEPTEMBER, 22, 2021, 19, 21))
                    add(event(SOUTHERN_SOLSTICE, timeZone, DECEMBER, 21, 2021, 15, 59))
                    add(event(ANNULAR_SOLAR, timeZone, JUNE, 10, 2021, 10, 43, "Magnitude: 0.9435", "${WIKI}Solar_eclipse_of_June_10,_2021"))
                    add(event(TOTAL_SOLAR, timeZone, DECEMBER, 4, 2021, 7, 35, "Magnitude: 1.0367", "${WIKI}Solar_eclipse_of_December_4,_2021"))
                    add(event(TOTAL_LUNAR, timeZone, MAY, 26, 2021, 11, 19, null, "${WIKI}May_2021_lunar_eclipse"))
                    add(event(PARTIAL_LUNAR, timeZone, NOVEMBER, 19, 2021, 9, 3, null, "${WIKI}November_2021_lunar_eclipse"))
                }
                2022 -> {
                    add(event(EARTH_PERIHELION, timeZone, JANUARY, 4, 2022, 6, 55, null, "${WIKI}Apsis#The_perihelion_and_aphelion_of_the_Earth"))
                    add(event(EARTH_APHELION, timeZone, JULY, 4, 2022, 7, 11, null, "${WIKI}Apsis#The_perihelion_and_aphelion_of_the_Earth"))
                    add(event(MARCH_EQUINOX, timeZone, MARCH, 20, 2022, 15, 33))
                    add(event(NORTHERN_SOLSTICE, timeZone, JUNE, 21, 2022, 9, 14))
                    add(event(SEPTEMBER_EQUINOX, timeZone, SEPTEMBER, 23, 2022, 1, 4))
                    add(event(SOUTHERN_SOLSTICE, timeZone, DECEMBER, 21, 2022, 21, 48))
                    add(event(PARTIAL_SOLAR, timeZone, APRIL, 30, 2022, 20, 43, "Magnitude: 0.6396", "${WIKI}Solar_eclipse_of_April_30,_2022"))
                    add(event(PARTIAL_SOLAR, timeZone, OCTOBER, 25, 2022, 11, 1, "Magnitude: 0.8623", "${WIKI}Solar_eclipse_of_October_25,_2022"))
                    add(event(TOTAL_LUNAR, timeZone, MAY, 16, 2022, 4, 11, null, "${WIKI}May_2022_lunar_eclipse"))
                    add(event(TOTAL_LUNAR, timeZone, NOVEMBER, 8, 2022, 10, 59, null, "${WIKI}November_2022_lunar_eclipse"))
                }
                2023 -> {
                    add(event(EARTH_PERIHELION, timeZone, JANUARY, 4, 2023, 16, 17, null, "${WIKI}Apsis#The_perihelion_and_aphelion_of_the_Earth"))
                    add(event(EARTH_APHELION, timeZone, JULY, 6, 2023, 20, 7, null, "${WIKI}Apsis#The_perihelion_and_aphelion_of_the_Earth"))
                    add(event(MARCH_EQUINOX, timeZone, MARCH, 20, 2023, 21, 24))
                    add(event(NORTHERN_SOLSTICE, timeZone, JUNE, 21, 2023, 14, 58))
                    add(event(SEPTEMBER_EQUINOX, timeZone, SEPTEMBER, 23, 2023, 6, 50))
                    add(event(SOUTHERN_SOLSTICE, timeZone, DECEMBER, 22, 2023, 3, 27))
                    add(event(TOTAL_SOLAR, timeZone, APRIL, 20, 2023, 4, 18, "Magnitude: 1.0132", "${WIKI}Solar_eclipse_of_April_20,_2023"))
                    add(event(ANNULAR_SOLAR, timeZone, OCTOBER, 14, 2023, 18, 1, "Magnitude: 0.952", "${WIKI}Solar_eclipse_of_October_14,_2023"))
                    add(event(PENUMBRAL_LUNAR, timeZone, MAY, 5, 2023, 17, 23, null, "${WIKI}May_2023_lunar_eclipse"))
                    add(event(PARTIAL_LUNAR, timeZone, OCTOBER, 28, 2023, 20, 14, null, "${WIKI}October_2023_lunar_eclipse"))
                }
                2024 -> {
                    add(event(EARTH_PERIHELION, timeZone, JANUARY, 3, 2024, 0, 39, null, "${WIKI}Apsis#The_perihelion_and_aphelion_of_the_Earth"))
                    add(event(EARTH_APHELION, timeZone, JULY, 5, 2024, 5, 6, null, "${WIKI}Apsis#The_perihelion_and_aphelion_of_the_Earth"))
                    add(event(MARCH_EQUINOX, timeZone, MARCH, 20, 2024, 3, 7))
                    add(event(NORTHERN_SOLSTICE, timeZone, JUNE, 20, 2024, 20, 51))
                    add(event(SEPTEMBER_EQUINOX, timeZone, SEPTEMBER, 22, 2024, 12, 44))
                    add(event(SOUTHERN_SOLSTICE, timeZone, DECEMBER, 21, 2024, 9, 20))
                    add(event(TOTAL_SOLAR, timeZone, APRIL, 8, 2024, 18, 18, "Magnitude: 1.0566", "${WIKI}Solar_eclipse_of_April_8,_2024"))
                    add(event(ANNULAR_SOLAR, timeZone, OCTOBER, 2, 2024, 18, 46, "Magnitude: 0.9326", "${WIKI}Solar_eclipse_of_October_2,_2024"))

                    add(event(PENUMBRAL_LUNAR, timeZone, MARCH, 25, 2024, 7, 13, null, "${WIKI}March_2024_lunar_eclipse"))
                    add(event(PARTIAL_LUNAR, timeZone, SEPTEMBER, 18, 2024, 2, 44, null, "${WIKI}September_2024_lunar_eclipse"))

                }
                2025 -> {
                    add(event(EARTH_PERIHELION, timeZone, JANUARY, 4, 2025, 13, 28, null, "${WIKI}Apsis#The_perihelion_and_aphelion_of_the_Earth"))
                    add(event(EARTH_APHELION, timeZone, JULY, 3, 2025, 19, 55, null, "${WIKI}Apsis#The_perihelion_and_aphelion_of_the_Earth"))
                    add(event(MARCH_EQUINOX, timeZone, MARCH, 20, 2025, 9, 2))
                    add(event(NORTHERN_SOLSTICE, timeZone, JUNE, 21, 2025, 2, 42))
                    add(event(SEPTEMBER_EQUINOX, timeZone, SEPTEMBER, 22, 2025, 18, 20))
                    add(event(SOUTHERN_SOLSTICE, timeZone, DECEMBER, 21, 2025, 15, 3))
                    add(event(PARTIAL_SOLAR, timeZone, MARCH, 29, 2025, 10, 49, "Magnitude: 0.9376", "${WIKI}Solar_eclipse_of_March_29,_2025"))
                    add(event(ANNULAR_SOLAR, timeZone, SEPTEMBER, 21, 2025, 19, 43, "Magnitude: 0.855", "${WIKI}Solar_eclipse_of_September_21,_2025"))
                    add(event(TOTAL_LUNAR, timeZone, MARCH, 14, 2025, 6, 59, null, "${WIKI}March_2025_lunar_eclipse"))
                    add(event(TOTAL_LUNAR, timeZone, SEPTEMBER, 7, 2025, 18, 12, null, "${WIKI}September_2025_lunar_eclipse"))
                }
            }
        }
        return eventsSet
    }

    private fun event(eventType: EventType, timeZone: TimeZone, month: Int, day: Int, year: Int, hour: Int, minute: Int, extra: String? = null, link: String? = null): Event {
        val time = getInstance(TimeZone.getTimeZone("UTC"))
        time.set(year, month, day, hour, minute, 0)
        val localTime = getInstance(timeZone)
        localTime.timeInMillis = time.timeInMillis
        return Event(eventType, extra, localTime, link)
    }

    private fun getGeneratedYearEvents(year: Int, timeZone: TimeZone): MutableSet<Event> {
        val eventsSet = TreeSet<Event>()
        generatedEventsByYear[year]?.forEach {
            eventsSet.add(event(it.type, timeZone, it.month, it.day, year, it.hour, it.minute, it.extra, it.link))
        }
        return eventsSet
    }

    private val generatedEventsByYear: Map<Int, List<EventSpec>> by lazy {
        GENERATED_EVENTS_DATA.trimIndent()
                .lineSequence()
                .filter { it.isNotBlank() }
                .map { line ->
                    val parts = line.split('|')
                    val timeParts = parts[4].split(':')
                    val linkSlug = parts.getOrNull(6)?.takeIf { it.isNotEmpty() }
                    val link = when (linkSlug) {
                        null -> null
                        "APSIS" -> "${WIKI}Apsis#The_perihelion_and_aphelion_of_the_Earth"
                        else -> "$WIKI$linkSlug"
                    }
                    parts[0].toInt() to EventSpec(
                            type = EventType.valueOf(parts[1]),
                            month = parseMonth(parts[2]),
                            day = parts[3].toInt(),
                            hour = timeParts[0].toInt(),
                            minute = timeParts[1].toInt(),
                            extra = parts.getOrNull(5)?.takeIf { it.isNotEmpty() },
                            link = link
                    )
                }
                .groupBy({ it.first }, { it.second })
    }

    private fun parseMonth(month: String): Int {
        return when (month) {
            "Jan" -> JANUARY
            "Feb" -> FEBRUARY
            "Mar" -> MARCH
            "Apr" -> APRIL
            "May" -> MAY
            "Jun" -> JUNE
            "Jul" -> JULY
            "Aug" -> AUGUST
            "Sep" -> SEPTEMBER
            "Oct" -> OCTOBER
            "Nov" -> NOVEMBER
            "Dec" -> DECEMBER
            else -> throw IllegalArgumentException("Unknown month: $month")
        }
    }

    private data class EventSpec(
            val type: EventType,
            val month: Int,
            val day: Int,
            val hour: Int,
            val minute: Int,
            val extra: String?,
            val link: String?
    )

    // 2026-2099 data generated from:
    // https://eclipse.gsfc.nasa.gov/SEcat5/SE2001-2100.html
    // https://eclipse.gsfc.nasa.gov/LEcat5/LE2001-2100.html
    // https://astropixels.com/ephemeris/soleq2001.html
    // https://astropixels.com/ephemeris/perap2001.html
    // Eclipse rows are rounded to the nearest minute to match the existing Event model.
    private const val GENERATED_EVENTS_DATA = """
2026|EARTH_PERIHELION|Jan|3|17:16||APSIS
2026|ANNULAR_SOLAR|Feb|17|12:13|Magnitude: 0.9630|Solar_eclipse_of_February_17,_2026
2026|TOTAL_LUNAR|Mar|3|11:35||March_2026_lunar_eclipse
2026|MARCH_EQUINOX|Mar|20|14:46
2026|NORTHERN_SOLSTICE|Jun|21|08:25
2026|EARTH_APHELION|Jul|6|17:31||APSIS
2026|TOTAL_SOLAR|Aug|12|17:47|Magnitude: 1.0386|Solar_eclipse_of_August_12,_2026
2026|PARTIAL_LUNAR|Aug|28|04:14||August_2026_lunar_eclipse
2026|SEPTEMBER_EQUINOX|Sep|23|00:06
2026|SOUTHERN_SOLSTICE|Dec|21|20:50
2027|EARTH_PERIHELION|Jan|3|02:33||APSIS
2027|ANNULAR_SOLAR|Feb|6|16:01|Magnitude: 0.9281|Solar_eclipse_of_February_6,_2027
2027|PENUMBRAL_LUNAR|Feb|20|23:14||February_2027_lunar_eclipse
2027|MARCH_EQUINOX|Mar|20|20:25
2027|NORTHERN_SOLSTICE|Jun|21|14:11
2027|EARTH_APHELION|Jul|5|05:06||APSIS
2027|TOTAL_SOLAR|Aug|2|10:08|Magnitude: 1.0790|Solar_eclipse_of_August_2,_2027
2027|PENUMBRAL_LUNAR|Aug|17|07:15||August_2027_lunar_eclipse
2027|SEPTEMBER_EQUINOX|Sep|23|06:02
2027|SOUTHERN_SOLSTICE|Dec|22|02:43
2028|EARTH_PERIHELION|Jan|5|12:28||APSIS
2028|PARTIAL_LUNAR|Jan|12|04:14||January_2028_lunar_eclipse
2028|ANNULAR_SOLAR|Jan|26|15:09|Magnitude: 0.9208|Solar_eclipse_of_January_26,_2028
2028|MARCH_EQUINOX|Mar|20|02:17
2028|NORTHERN_SOLSTICE|Jun|20|20:02
2028|EARTH_APHELION|Jul|3|22:18||APSIS
2028|PARTIAL_LUNAR|Jul|6|18:21||July_2028_lunar_eclipse
2028|TOTAL_SOLAR|Jul|22|02:57|Magnitude: 1.0560|Solar_eclipse_of_July_22,_2028
2028|SEPTEMBER_EQUINOX|Sep|22|11:45
2028|SOUTHERN_SOLSTICE|Dec|21|08:20
2028|TOTAL_LUNAR|Dec|31|16:53||December_2028_lunar_eclipse
2029|EARTH_PERIHELION|Jan|2|18:13||APSIS
2029|PARTIAL_SOLAR|Jan|14|17:14|Magnitude: 0.8714|Solar_eclipse_of_January_14,_2029
2029|MARCH_EQUINOX|Mar|20|08:01
2029|PARTIAL_SOLAR|Jun|12|04:06|Magnitude: 0.4576|Solar_eclipse_of_June_12,_2029
2029|NORTHERN_SOLSTICE|Jun|21|01:48
2029|TOTAL_LUNAR|Jun|26|03:23||June_2029_lunar_eclipse
2029|EARTH_APHELION|Jul|6|05:12||APSIS
2029|PARTIAL_SOLAR|Jul|11|15:37|Magnitude: 0.2303|Solar_eclipse_of_July_11,_2029
2029|SEPTEMBER_EQUINOX|Sep|22|17:37
2029|PARTIAL_SOLAR|Dec|5|15:04|Magnitude: 0.8911|Solar_eclipse_of_December_5,_2029
2029|TOTAL_LUNAR|Dec|20|22:43||December_2029_lunar_eclipse
2029|SOUTHERN_SOLSTICE|Dec|21|14:14
2030|EARTH_PERIHELION|Jan|3|10:12||APSIS
2030|MARCH_EQUINOX|Mar|20|13:51
2030|ANNULAR_SOLAR|Jun|1|06:29|Magnitude: 0.9443|Solar_eclipse_of_June_1,_2030
2030|PARTIAL_LUNAR|Jun|15|18:35||June_2030_lunar_eclipse
2030|NORTHERN_SOLSTICE|Jun|21|07:31
2030|EARTH_APHELION|Jul|4|12:58||APSIS
2030|SEPTEMBER_EQUINOX|Sep|22|23:27
2030|TOTAL_SOLAR|Nov|25|06:52|Magnitude: 1.0468|Solar_eclipse_of_November_25,_2030
2030|PENUMBRAL_LUNAR|Dec|9|22:29||December_2030_lunar_eclipse
2030|SOUTHERN_SOLSTICE|Dec|21|20:09
2031|EARTH_PERIHELION|Jan|4|20:48||APSIS
2031|MARCH_EQUINOX|Mar|20|19:41
2031|PENUMBRAL_LUNAR|May|7|03:52||May_2031_lunar_eclipse
2031|ANNULAR_SOLAR|May|21|07:16|Magnitude: 0.9589|Solar_eclipse_of_May_21,_2031
2031|PENUMBRAL_LUNAR|Jun|5|11:45||June_2031_lunar_eclipse
2031|NORTHERN_SOLSTICE|Jun|21|13:17
2031|EARTH_APHELION|Jul|6|07:10||APSIS
2031|SEPTEMBER_EQUINOX|Sep|23|05:15
2031|PENUMBRAL_LUNAR|Oct|30|07:47||October_2031_lunar_eclipse
2031|HYBRID_SOLAR|Nov|14|21:08|Magnitude: 1.0106|Solar_eclipse_of_November_14,_2031
2031|SOUTHERN_SOLSTICE|Dec|22|01:56
2032|EARTH_PERIHELION|Jan|3|05:11||APSIS
2032|MARCH_EQUINOX|Mar|20|01:23
2032|TOTAL_LUNAR|Apr|25|15:15||April_2032_lunar_eclipse
2032|ANNULAR_SOLAR|May|9|13:27|Magnitude: 0.9957|Solar_eclipse_of_May_9,_2032
2032|NORTHERN_SOLSTICE|Jun|20|19:09
2032|EARTH_APHELION|Jul|5|11:54||APSIS
2032|SEPTEMBER_EQUINOX|Sep|22|11:11
2032|TOTAL_LUNAR|Oct|18|19:04||October_2032_lunar_eclipse
2032|PARTIAL_SOLAR|Nov|3|05:34|Magnitude: 0.8554|Solar_eclipse_of_November_3,_2032
2032|SOUTHERN_SOLSTICE|Dec|21|07:57
2033|EARTH_PERIHELION|Jan|4|11:51||APSIS
2033|MARCH_EQUINOX|Mar|20|07:23
2033|TOTAL_SOLAR|Mar|30|18:03|Magnitude: 1.0462|Solar_eclipse_of_March_30,_2033
2033|TOTAL_LUNAR|Apr|14|19:14||April_2033_lunar_eclipse
2033|NORTHERN_SOLSTICE|Jun|21|01:01
2033|EARTH_APHELION|Jul|3|20:52||APSIS
2033|SEPTEMBER_EQUINOX|Sep|22|16:52
2033|PARTIAL_SOLAR|Sep|23|13:55|Magnitude: 0.6890|Solar_eclipse_of_September_23,_2033
2033|TOTAL_LUNAR|Oct|8|10:56||October_2033_lunar_eclipse
2033|SOUTHERN_SOLSTICE|Dec|21|13:45
2034|EARTH_PERIHELION|Jan|4|04:47||APSIS
2034|TOTAL_SOLAR|Mar|20|10:19|Magnitude: 1.0458|Solar_eclipse_of_March_20,_2034
2034|MARCH_EQUINOX|Mar|20|13:18
2034|PENUMBRAL_LUNAR|Apr|3|19:07||April_2034_lunar_eclipse
2034|NORTHERN_SOLSTICE|Jun|21|06:45
2034|EARTH_APHELION|Jul|6|18:49||APSIS
2034|ANNULAR_SOLAR|Sep|12|16:19|Magnitude: 0.9736|Solar_eclipse_of_September_12,_2034
2034|SEPTEMBER_EQUINOX|Sep|22|22:41
2034|PARTIAL_LUNAR|Sep|28|02:48||September_2034_lunar_eclipse
2034|SOUTHERN_SOLSTICE|Dec|21|19:35
2035|EARTH_PERIHELION|Jan|3|00:54||APSIS
2035|PENUMBRAL_LUNAR|Feb|22|09:06||February_2035_lunar_eclipse
2035|ANNULAR_SOLAR|Mar|9|23:06|Magnitude: 0.9919|Solar_eclipse_of_March_9,_2035
2035|MARCH_EQUINOX|Mar|20|19:03
2035|NORTHERN_SOLSTICE|Jun|21|12:33
2035|EARTH_APHELION|Jul|5|18:22||APSIS
2035|PARTIAL_LUNAR|Aug|19|01:12||August_2035_lunar_eclipse
2035|TOTAL_SOLAR|Sep|2|01:57|Magnitude: 1.0320|Solar_eclipse_of_September_2,_2035
2035|SEPTEMBER_EQUINOX|Sep|23|04:39
2035|SOUTHERN_SOLSTICE|Dec|22|01:31
2036|EARTH_PERIHELION|Jan|5|14:17||APSIS
2036|TOTAL_LUNAR|Feb|11|22:13||February_2036_lunar_eclipse
2036|PARTIAL_SOLAR|Feb|27|04:47|Magnitude: 0.6286|Solar_eclipse_of_February_27,_2036
2036|MARCH_EQUINOX|Mar|20|01:02
2036|NORTHERN_SOLSTICE|Jun|20|18:31
2036|EARTH_APHELION|Jul|3|21:17||APSIS
2036|PARTIAL_SOLAR|Jul|23|10:32|Magnitude: 0.1991|Solar_eclipse_of_July_23,_2036
2036|TOTAL_LUNAR|Aug|7|02:53||August_2036_lunar_eclipse
2036|PARTIAL_SOLAR|Aug|21|17:26|Magnitude: 0.8622|Solar_eclipse_of_August_21,_2036
2036|SEPTEMBER_EQUINOX|Sep|22|10:23
2036|SOUTHERN_SOLSTICE|Dec|21|07:12
2037|EARTH_PERIHELION|Jan|3|04:00||APSIS
2037|PARTIAL_SOLAR|Jan|16|09:49|Magnitude: 0.7049|Solar_eclipse_of_January_16,_2037
2037|TOTAL_LUNAR|Jan|31|14:02||January_2037_lunar_eclipse
2037|MARCH_EQUINOX|Mar|20|06:50
2037|NORTHERN_SOLSTICE|Jun|21|00:22
2037|EARTH_APHELION|Jul|6|12:05||APSIS
2037|TOTAL_SOLAR|Jul|13|02:41|Magnitude: 1.0413|Solar_eclipse_of_July_13,_2037
2037|PARTIAL_LUNAR|Jul|27|04:10||July_2037_lunar_eclipse
2037|SEPTEMBER_EQUINOX|Sep|22|16:13
2037|SOUTHERN_SOLSTICE|Dec|21|13:08
2038|EARTH_PERIHELION|Jan|3|05:01||APSIS
2038|ANNULAR_SOLAR|Jan|5|13:47|Magnitude: 0.9728|Solar_eclipse_of_January_5,_2038
2038|PENUMBRAL_LUNAR|Jan|21|03:50||January_2038_lunar_eclipse
2038|MARCH_EQUINOX|Mar|20|12:40
2038|PENUMBRAL_LUNAR|Jun|17|02:45||June_2038_lunar_eclipse
2038|NORTHERN_SOLSTICE|Jun|21|06:09
2038|ANNULAR_SOLAR|Jul|2|13:33|Magnitude: 0.9911|Solar_eclipse_of_July_2,_2038
2038|EARTH_APHELION|Jul|4|19:46||APSIS
2038|PENUMBRAL_LUNAR|Jul|16|11:36||July_2038_lunar_eclipse
2038|SEPTEMBER_EQUINOX|Sep|22|22:02
2038|PENUMBRAL_LUNAR|Dec|11|17:45||December_2038_lunar_eclipse
2038|SOUTHERN_SOLSTICE|Dec|21|19:01
2038|TOTAL_SOLAR|Dec|26|01:00|Magnitude: 1.0268|Solar_eclipse_of_December_26,_2038
2039|EARTH_PERIHELION|Jan|5|06:41||APSIS
2039|MARCH_EQUINOX|Mar|20|18:32
2039|PARTIAL_LUNAR|Jun|6|18:54||June_2039_lunar_eclipse
2039|NORTHERN_SOLSTICE|Jun|21|11:58
2039|ANNULAR_SOLAR|Jun|21|17:13|Magnitude: 0.9454|Solar_eclipse_of_June_21,_2039
2039|EARTH_APHELION|Jul|5|13:25||APSIS
2039|SEPTEMBER_EQUINOX|Sep|23|03:50
2039|PARTIAL_LUNAR|Nov|30|16:56||November_2039_lunar_eclipse
2039|TOTAL_SOLAR|Dec|15|16:24|Magnitude: 1.0356|Solar_eclipse_of_December_15,_2039
2039|SOUTHERN_SOLSTICE|Dec|22|00:41
2040|EARTH_PERIHELION|Jan|3|11:33||APSIS
2040|MARCH_EQUINOX|Mar|20|00:11
2040|PARTIAL_SOLAR|May|11|03:43|Magnitude: 0.5306|Solar_eclipse_of_May_11,_2040
2040|TOTAL_LUNAR|May|26|11:46||May_2040_lunar_eclipse
2040|NORTHERN_SOLSTICE|Jun|20|17:46
2040|EARTH_APHELION|Jul|5|19:02||APSIS
2040|SEPTEMBER_EQUINOX|Sep|22|09:44
2040|PARTIAL_SOLAR|Nov|4|19:09|Magnitude: 0.8074|Solar_eclipse_of_November_4,_2040
2040|TOTAL_LUNAR|Nov|18|19:05||November_2040_lunar_eclipse
2040|SOUTHERN_SOLSTICE|Dec|21|06:33
2041|EARTH_PERIHELION|Jan|3|21:52||APSIS
2041|MARCH_EQUINOX|Mar|20|06:07
2041|TOTAL_SOLAR|Apr|30|11:52|Magnitude: 1.0189|Solar_eclipse_of_April_30,_2041
2041|PARTIAL_LUNAR|May|16|00:43||May_2041_lunar_eclipse
2041|NORTHERN_SOLSTICE|Jun|20|23:37
2041|EARTH_APHELION|Jul|4|01:38||APSIS
2041|SEPTEMBER_EQUINOX|Sep|22|15:27
2041|ANNULAR_SOLAR|Oct|25|01:36|Magnitude: 0.9467|Solar_eclipse_of_October_25,_2041
2041|PARTIAL_LUNAR|Nov|8|04:35||November_2041_lunar_eclipse
2041|SOUTHERN_SOLSTICE|Dec|21|12:19
2042|EARTH_PERIHELION|Jan|4|09:07||APSIS
2042|MARCH_EQUINOX|Mar|20|11:53
2042|PENUMBRAL_LUNAR|Apr|5|14:30||April_2042_lunar_eclipse
2042|TOTAL_SOLAR|Apr|20|02:18|Magnitude: 1.0614|Solar_eclipse_of_April_20,_2042
2042|NORTHERN_SOLSTICE|Jun|21|05:16
2042|EARTH_APHELION|Jul|6|13:10||APSIS
2042|SEPTEMBER_EQUINOX|Sep|22|21:11
2042|PENUMBRAL_LUNAR|Sep|29|10:46||September_2042_lunar_eclipse
2042|ANNULAR_SOLAR|Oct|14|02:01|Magnitude: 0.9300|Solar_eclipse_of_October_14,_2042
2042|SOUTHERN_SOLSTICE|Dec|21|18:04
2043|EARTH_PERIHELION|Jan|2|22:15||APSIS
2043|MARCH_EQUINOX|Mar|20|17:29
2043|TOTAL_LUNAR|Mar|25|14:32||March_2043_lunar_eclipse
2043|NORTHERN_SOLSTICE|Jun|21|10:59
2043|EARTH_APHELION|Jul|6|02:25||APSIS
2043|TOTAL_LUNAR|Sep|19|01:52||September_2043_lunar_eclipse
2043|SEPTEMBER_EQUINOX|Sep|23|03:07
2043|SOUTHERN_SOLSTICE|Dec|22|00:02
2044|EARTH_PERIHELION|Jan|5|12:52||APSIS
2044|ANNULAR_SOLAR|Feb|28|20:25|Magnitude: 0.9600|Solar_eclipse_of_February_28,_2044
2044|TOTAL_LUNAR|Mar|13|19:39||March_2044_lunar_eclipse
2044|MARCH_EQUINOX|Mar|19|23:20
2044|NORTHERN_SOLSTICE|Jun|20|16:50
2044|EARTH_APHELION|Jul|3|15:24||APSIS
2044|TOTAL_SOLAR|Aug|23|01:17|Magnitude: 1.0364|Solar_eclipse_of_August_23,_2044
2044|TOTAL_LUNAR|Sep|7|11:21||September_2044_lunar_eclipse
2044|SEPTEMBER_EQUINOX|Sep|22|08:47
2044|SOUTHERN_SOLSTICE|Dec|21|05:43
2045|EARTH_PERIHELION|Jan|3|14:56||APSIS
2045|ANNULAR_SOLAR|Feb|16|23:56|Magnitude: 0.9285|Solar_eclipse_of_February_16,_2045
2045|PENUMBRAL_LUNAR|Mar|3|07:43||March_2045_lunar_eclipse
2045|MARCH_EQUINOX|Mar|20|05:08
2045|NORTHERN_SOLSTICE|Jun|20|22:34
2045|EARTH_APHELION|Jul|6|12:51||APSIS
2045|TOTAL_SOLAR|Aug|12|17:43|Magnitude: 1.0774|Solar_eclipse_of_August_12,_2045
2045|PENUMBRAL_LUNAR|Aug|27|13:55||August_2045_lunar_eclipse
2045|SEPTEMBER_EQUINOX|Sep|22|14:33
2045|SOUTHERN_SOLSTICE|Dec|21|11:36
2046|EARTH_PERIHELION|Jan|3|00:58||APSIS
2046|PARTIAL_LUNAR|Jan|22|13:03||January_2046_lunar_eclipse
2046|ANNULAR_SOLAR|Feb|5|23:06|Magnitude: 0.9232|Solar_eclipse_of_February_5,_2046
2046|MARCH_EQUINOX|Mar|20|10:58
2046|NORTHERN_SOLSTICE|Jun|21|04:15
2046|EARTH_APHELION|Jul|5|06:06||APSIS
2046|PARTIAL_LUNAR|Jul|18|01:06||July_2046_lunar_eclipse
2046|TOTAL_SOLAR|Aug|2|10:21|Magnitude: 1.0531|Solar_eclipse_of_August_2,_2046
2046|SEPTEMBER_EQUINOX|Sep|22|20:22
2046|SOUTHERN_SOLSTICE|Dec|21|17:28
2047|EARTH_PERIHELION|Jan|5|11:44||APSIS
2047|TOTAL_LUNAR|Jan|12|01:26||January_2047_lunar_eclipse
2047|PARTIAL_SOLAR|Jan|26|01:33|Magnitude: 0.8907|Solar_eclipse_of_January_26,_2047
2047|MARCH_EQUINOX|Mar|20|16:52
2047|NORTHERN_SOLSTICE|Jun|21|10:02
2047|PARTIAL_SOLAR|Jun|23|10:53|Magnitude: 0.3129|Solar_eclipse_of_June_23,_2047
2047|EARTH_APHELION|Jul|5|06:32||APSIS
2047|TOTAL_LUNAR|Jul|7|10:36||July_2047_lunar_eclipse
2047|PARTIAL_SOLAR|Jul|22|22:36|Magnitude: 0.3604|Solar_eclipse_of_July_22,_2047
2047|SEPTEMBER_EQUINOX|Sep|23|02:07
2047|PARTIAL_SOLAR|Dec|16|23:50|Magnitude: 0.8816|Solar_eclipse_of_December_16,_2047
2047|SOUTHERN_SOLSTICE|Dec|21|23:07
2048|TOTAL_LUNAR|Jan|1|06:54||January_2048_lunar_eclipse
2048|EARTH_PERIHELION|Jan|3|18:05||APSIS
2048|MARCH_EQUINOX|Mar|19|22:34
2048|ANNULAR_SOLAR|Jun|11|12:59|Magnitude: 0.9441|Solar_eclipse_of_June_11,_2048
2048|NORTHERN_SOLSTICE|Jun|20|15:54
2048|PARTIAL_LUNAR|Jun|26|02:02||June_2048_lunar_eclipse
2048|EARTH_APHELION|Jul|6|05:08||APSIS
2048|SEPTEMBER_EQUINOX|Sep|22|08:01
2048|TOTAL_SOLAR|Dec|5|15:35|Magnitude: 1.0440|Solar_eclipse_of_December_5,_2048
2048|PENUMBRAL_LUNAR|Dec|20|06:28||December_2048_lunar_eclipse
2048|SOUTHERN_SOLSTICE|Dec|21|05:02
2049|EARTH_PERIHELION|Jan|3|10:27||APSIS
2049|MARCH_EQUINOX|Mar|20|04:28
2049|PENUMBRAL_LUNAR|May|17|11:27||May_2049_lunar_eclipse
2049|ANNULAR_SOLAR|May|31|14:00|Magnitude: 0.9631|Solar_eclipse_of_May_31,_2049
2049|PENUMBRAL_LUNAR|Jun|15|19:14||June_2049_lunar_eclipse
2049|NORTHERN_SOLSTICE|Jun|20|21:47
2049|EARTH_APHELION|Jul|4|09:06||APSIS
2049|SEPTEMBER_EQUINOX|Sep|22|13:42
2049|PENUMBRAL_LUNAR|Nov|9|15:52||November_2049_lunar_eclipse
2049|HYBRID_SOLAR|Nov|25|05:34|Magnitude: 1.0057|Solar_eclipse_of_November_25,_2049
2049|SOUTHERN_SOLSTICE|Dec|21|10:51
2050|EARTH_PERIHELION|Jan|4|19:35||APSIS
2050|MARCH_EQUINOX|Mar|20|10:20
2050|TOTAL_LUNAR|May|6|22:32||May_2050_lunar_eclipse
2050|HYBRID_SOLAR|May|20|20:43|Magnitude: 1.0038|Solar_eclipse_of_May_20,_2050
2050|NORTHERN_SOLSTICE|Jun|21|03:33
2050|EARTH_APHELION|Jul|6|01:57||APSIS
2050|SEPTEMBER_EQUINOX|Sep|22|19:29
2050|TOTAL_LUNAR|Oct|30|03:22||October_2050_lunar_eclipse
2050|PARTIAL_SOLAR|Nov|14|13:31|Magnitude: 0.8874|Solar_eclipse_of_November_14,_2050
2050|SOUTHERN_SOLSTICE|Dec|21|16:39
2051|EARTH_PERIHELION|Jan|3|05:32||APSIS
2051|MARCH_EQUINOX|Mar|20|15:58
2051|PARTIAL_SOLAR|Apr|11|02:11|Magnitude: 0.9849|Solar_eclipse_of_April_11,_2051
2051|TOTAL_LUNAR|Apr|26|02:16||April_2051_lunar_eclipse
2051|NORTHERN_SOLSTICE|Jun|21|09:17
2051|EARTH_APHELION|Jul|6|10:24||APSIS
2051|SEPTEMBER_EQUINOX|Sep|23|01:26
2051|PARTIAL_SOLAR|Oct|4|21:02|Magnitude: 0.6024|Solar_eclipse_of_October_4,_2051
2051|TOTAL_LUNAR|Oct|19|19:12||October_2051_lunar_eclipse
2051|SOUTHERN_SOLSTICE|Dec|21|22:33
2052|EARTH_PERIHELION|Jan|5|09:18||APSIS
2052|MARCH_EQUINOX|Mar|19|21:56
2052|TOTAL_SOLAR|Mar|30|18:32|Magnitude: 1.0466|Solar_eclipse_of_March_30,_2052
2052|PENUMBRAL_LUNAR|Apr|14|02:18||April_2052_lunar_eclipse
2052|NORTHERN_SOLSTICE|Jun|20|15:16
2052|EARTH_APHELION|Jul|3|16:38||APSIS
2052|SEPTEMBER_EQUINOX|Sep|22|07:16
2052|ANNULAR_SOLAR|Sep|22|23:39|Magnitude: 0.9734|Solar_eclipse_of_September_22,_2052
2052|PARTIAL_LUNAR|Oct|8|10:46||October_2052_lunar_eclipse
2052|SOUTHERN_SOLSTICE|Dec|21|04:18
2053|EARTH_PERIHELION|Jan|3|22:18||APSIS
2053|PENUMBRAL_LUNAR|Mar|4|17:22||March_2053_lunar_eclipse
2053|MARCH_EQUINOX|Mar|20|03:46
2053|ANNULAR_SOLAR|Mar|20|07:08|Magnitude: 0.9919|Solar_eclipse_of_March_20,_2053
2053|NORTHERN_SOLSTICE|Jun|20|21:03
2053|EARTH_APHELION|Jul|6|12:30||APSIS
2053|TOTAL_SOLAR|Sep|12|09:34|Magnitude: 1.0328|Solar_eclipse_of_September_12,_2053
2053|SEPTEMBER_EQUINOX|Sep|22|13:05
2053|SOUTHERN_SOLSTICE|Dec|21|10:09
2054|EARTH_PERIHELION|Jan|2|17:59||APSIS
2054|TOTAL_LUNAR|Feb|22|06:51||February_2054_lunar_eclipse
2054|PARTIAL_SOLAR|Mar|9|12:34|Magnitude: 0.6678|Solar_eclipse_of_March_9,_2054
2054|MARCH_EQUINOX|Mar|20|09:35
2054|NORTHERN_SOLSTICE|Jun|21|02:47
2054|EARTH_APHELION|Jul|5|15:41||APSIS
2054|PARTIAL_SOLAR|Aug|3|18:04|Magnitude: 0.0655|Solar_eclipse_of_August_3,_2054
2054|TOTAL_LUNAR|Aug|18|09:27||August_2054_lunar_eclipse
2054|PARTIAL_SOLAR|Sep|2|01:10|Magnitude: 0.9793|Solar_eclipse_of_September_2,_2054
2054|SEPTEMBER_EQUINOX|Sep|22|19:00
2054|SOUTHERN_SOLSTICE|Dec|21|16:10
2055|EARTH_PERIHELION|Jan|5|12:24||APSIS
2055|PARTIAL_SOLAR|Jan|27|17:54|Magnitude: 0.6932|Solar_eclipse_of_January_27,_2055
2055|TOTAL_LUNAR|Feb|11|22:46||February_2055_lunar_eclipse
2055|MARCH_EQUINOX|Mar|20|15:28
2055|NORTHERN_SOLSTICE|Jun|21|08:39
2055|EARTH_APHELION|Jul|4|20:52||APSIS
2055|TOTAL_SOLAR|Jul|24|09:58|Magnitude: 1.0359|Solar_eclipse_of_July_24,_2055
2055|PARTIAL_LUNAR|Aug|7|10:53||August_2055_lunar_eclipse
2055|SEPTEMBER_EQUINOX|Sep|23|00:48
2055|SOUTHERN_SOLSTICE|Dec|21|21:56
2056|EARTH_PERIHELION|Jan|4|03:44||APSIS
2056|ANNULAR_SOLAR|Jan|16|22:17|Magnitude: 0.9759|Solar_eclipse_of_January_16,_2056
2056|PENUMBRAL_LUNAR|Feb|1|12:26||February_2056_lunar_eclipse
2056|MARCH_EQUINOX|Mar|19|21:11
2056|NORTHERN_SOLSTICE|Jun|20|14:29
2056|PENUMBRAL_LUNAR|Jun|27|10:03||June_2056_lunar_eclipse
2056|EARTH_APHELION|Jul|6|08:54||APSIS
2056|ANNULAR_SOLAR|Jul|12|20:22|Magnitude: 0.9878|Solar_eclipse_of_July_12,_2056
2056|PENUMBRAL_LUNAR|Jul|26|18:43||July_2056_lunar_eclipse
2056|SEPTEMBER_EQUINOX|Sep|22|06:40
2056|SOUTHERN_SOLSTICE|Dec|21|03:52
2056|PENUMBRAL_LUNAR|Dec|22|01:49||December_2056_lunar_eclipse
2057|EARTH_PERIHELION|Jan|3|03:11||APSIS
2057|TOTAL_SOLAR|Jan|5|09:48|Magnitude: 1.0287|Solar_eclipse_of_January_5,_2057
2057|MARCH_EQUINOX|Mar|20|03:08
2057|PARTIAL_LUNAR|Jun|17|02:26||June_2057_lunar_eclipse
2057|NORTHERN_SOLSTICE|Jun|20|20:19
2057|ANNULAR_SOLAR|Jul|1|23:40|Magnitude: 0.9464|Solar_eclipse_of_July_1,_2057
2057|EARTH_APHELION|Jul|4|16:41||APSIS
2057|SEPTEMBER_EQUINOX|Sep|22|12:23
2057|PARTIAL_LUNAR|Dec|11|00:54||December_2057_lunar_eclipse
2057|SOUTHERN_SOLSTICE|Dec|21|09:42
2057|TOTAL_SOLAR|Dec|26|01:15|Magnitude: 1.0348|Solar_eclipse_of_December_26,_2057
2058|EARTH_PERIHELION|Jan|5|04:00||APSIS
2058|MARCH_EQUINOX|Mar|20|09:04
2058|PARTIAL_SOLAR|May|22|10:39|Magnitude: 0.4141|Solar_eclipse_of_May_22,_2058
2058|TOTAL_LUNAR|Jun|6|19:16||June_2058_lunar_eclipse
2058|PARTIAL_SOLAR|Jun|21|00:20|Magnitude: 0.1260|Solar_eclipse_of_June_21,_2058
2058|NORTHERN_SOLSTICE|Jun|21|02:03
2058|EARTH_APHELION|Jul|5|15:42||APSIS
2058|SEPTEMBER_EQUINOX|Sep|22|18:07
2058|PARTIAL_SOLAR|Nov|16|03:23|Magnitude: 0.7644|Solar_eclipse_of_November_16,_2058
2058|TOTAL_LUNAR|Nov|30|03:16||November_2058_lunar_eclipse
2058|SOUTHERN_SOLSTICE|Dec|21|15:24
2059|EARTH_PERIHELION|Jan|3|10:44||APSIS
2059|MARCH_EQUINOX|Mar|20|14:44
2059|TOTAL_SOLAR|May|11|19:22|Magnitude: 1.0242|Solar_eclipse_of_May_11,_2059
2059|PARTIAL_LUNAR|May|27|07:56||May_2059_lunar_eclipse
2059|NORTHERN_SOLSTICE|Jun|21|07:47
2059|EARTH_APHELION|Jul|6|21:25||APSIS
2059|SEPTEMBER_EQUINOX|Sep|23|00:03
2059|ANNULAR_SOLAR|Nov|5|09:18|Magnitude: 0.9417|Solar_eclipse_of_November_5,_2059
2059|PARTIAL_LUNAR|Nov|19|13:02||November_2059_lunar_eclipse
2059|SOUTHERN_SOLSTICE|Dec|21|21:18
2060|EARTH_PERIHELION|Jan|4|22:56||APSIS
2060|MARCH_EQUINOX|Mar|19|20:37
2060|PENUMBRAL_LUNAR|Apr|15|21:37||April_2060_lunar_eclipse
2060|TOTAL_SOLAR|Apr|30|10:10|Magnitude: 1.0660|Solar_eclipse_of_April_30,_2060
2060|NORTHERN_SOLSTICE|Jun|20|13:44
2060|EARTH_APHELION|Jul|3|22:59||APSIS
2060|SEPTEMBER_EQUINOX|Sep|22|05:47
2060|PENUMBRAL_LUNAR|Oct|9|18:54||October_2060_lunar_eclipse
2060|ANNULAR_SOLAR|Oct|24|09:24|Magnitude: 0.9277|Solar_eclipse_of_October_24,_2060
2060|PENUMBRAL_LUNAR|Nov|8|04:04||November_2060_lunar_eclipse
2060|SOUTHERN_SOLSTICE|Dec|21|03:00
2061|EARTH_PERIHELION|Jan|4|07:33||APSIS
2061|MARCH_EQUINOX|Mar|20|02:26
2061|TOTAL_LUNAR|Apr|4|21:54||April_2061_lunar_eclipse
2061|TOTAL_SOLAR|Apr|20|02:57|Magnitude: 1.0475|Solar_eclipse_of_April_20,_2061
2061|NORTHERN_SOLSTICE|Jun|20|19:33
2061|EARTH_APHELION|Jul|6|07:20||APSIS
2061|SEPTEMBER_EQUINOX|Sep|22|11:31
2061|TOTAL_LUNAR|Sep|29|09:38||September_2061_lunar_eclipse
2061|ANNULAR_SOLAR|Oct|13|10:32|Magnitude: 0.9469|Solar_eclipse_of_October_13,_2061
2061|SOUTHERN_SOLSTICE|Dec|21|08:49
2062|EARTH_PERIHELION|Jan|2|21:16||APSIS
2062|PARTIAL_SOLAR|Mar|11|04:26|Magnitude: 0.9331|Solar_eclipse_of_March_11,_2062
2062|MARCH_EQUINOX|Mar|20|08:07
2062|TOTAL_LUNAR|Mar|25|03:34||March_2062_lunar_eclipse
2062|NORTHERN_SOLSTICE|Jun|21|01:10
2062|EARTH_APHELION|Jul|5|23:47||APSIS
2062|PARTIAL_SOLAR|Sep|3|08:54|Magnitude: 0.9749|Solar_eclipse_of_September_3,_2062
2062|TOTAL_LUNAR|Sep|18|18:34||September_2062_lunar_eclipse
2062|SEPTEMBER_EQUINOX|Sep|22|17:19
2062|SOUTHERN_SOLSTICE|Dec|21|14:42
2063|EARTH_PERIHELION|Jan|5|13:41||APSIS
2063|ANNULAR_SOLAR|Feb|28|07:44|Magnitude: 0.9293|Solar_eclipse_of_February_28,_2063
2063|PARTIAL_LUNAR|Mar|14|16:06||March_2063_lunar_eclipse
2063|MARCH_EQUINOX|Mar|20|13:59
2063|NORTHERN_SOLSTICE|Jun|21|07:02
2063|EARTH_APHELION|Jul|4|15:21||APSIS
2063|TOTAL_SOLAR|Aug|24|01:22|Magnitude: 1.0750|Solar_eclipse_of_August_24,_2063
2063|PENUMBRAL_LUNAR|Sep|7|20:41||September_2063_lunar_eclipse
2063|SEPTEMBER_EQUINOX|Sep|22|23:08
2063|SOUTHERN_SOLSTICE|Dec|21|20:22
2064|EARTH_PERIHELION|Jan|4|11:54||APSIS
2064|PARTIAL_LUNAR|Feb|2|21:49||February_2064_lunar_eclipse
2064|ANNULAR_SOLAR|Feb|17|07:00|Magnitude: 0.9262|Solar_eclipse_of_February_17,_2064
2064|MARCH_EQUINOX|Mar|19|19:40
2064|NORTHERN_SOLSTICE|Jun|20|12:47
2064|EARTH_APHELION|Jul|6|10:56||APSIS
2064|PARTIAL_LUNAR|Jul|28|07:53||July_2064_lunar_eclipse
2064|TOTAL_SOLAR|Aug|12|17:46|Magnitude: 1.0495|Solar_eclipse_of_August_12,_2064
2064|SEPTEMBER_EQUINOX|Sep|22|04:58
2064|SOUTHERN_SOLSTICE|Dec|21|02:10
2065|EARTH_PERIHELION|Jan|2|15:10||APSIS
2065|TOTAL_LUNAR|Jan|22|09:59||January_2065_lunar_eclipse
2065|PARTIAL_SOLAR|Feb|5|09:52|Magnitude: 0.9123|Solar_eclipse_of_February_5,_2065
2065|MARCH_EQUINOX|Mar|20|01:27
2065|NORTHERN_SOLSTICE|Jun|20|18:31
2065|PARTIAL_SOLAR|Jul|3|17:34|Magnitude: 0.1638|Solar_eclipse_of_July_3,_2065
2065|EARTH_APHELION|Jul|5|01:37||APSIS
2065|TOTAL_LUNAR|Jul|17|17:49||July_2065_lunar_eclipse
2065|PARTIAL_SOLAR|Aug|2|05:34|Magnitude: 0.4903|Solar_eclipse_of_August_2,_2065
2065|SEPTEMBER_EQUINOX|Sep|22|10:41
2065|SOUTHERN_SOLSTICE|Dec|21|07:59
2065|PARTIAL_SOLAR|Dec|27|08:40|Magnitude: 0.8769|Solar_eclipse_of_December_27,_2065
2066|EARTH_PERIHELION|Jan|5|05:45||APSIS
2066|TOTAL_LUNAR|Jan|11|15:05||January_2066_lunar_eclipse
2066|MARCH_EQUINOX|Mar|20|07:19
2066|NORTHERN_SOLSTICE|Jun|21|00:16
2066|ANNULAR_SOLAR|Jun|22|19:26|Magnitude: 0.9435|Solar_eclipse_of_June_22,_2066
2066|EARTH_APHELION|Jul|5|01:43||APSIS
2066|PARTIAL_LUNAR|Jul|7|09:30||July_2066_lunar_eclipse
2066|SEPTEMBER_EQUINOX|Sep|22|16:27
2066|TOTAL_SOLAR|Dec|17|00:24|Magnitude: 1.0416|Solar_eclipse_of_December_17,_2066
2066|SOUTHERN_SOLSTICE|Dec|21|13:45
2066|PENUMBRAL_LUNAR|Dec|31|14:30||December_2066_lunar_eclipse
2067|EARTH_PERIHELION|Jan|3|17:05||APSIS
2067|MARCH_EQUINOX|Mar|20|12:55
2067|PENUMBRAL_LUNAR|May|28|18:56||May_2067_lunar_eclipse
2067|ANNULAR_SOLAR|Jun|11|20:42|Magnitude: 0.9670|Solar_eclipse_of_June_11,_2067
2067|NORTHERN_SOLSTICE|Jun|21|05:56
2067|PENUMBRAL_LUNAR|Jun|27|02:41||June_2067_lunar_eclipse
2067|EARTH_APHELION|Jul|7|03:13||APSIS
2067|SEPTEMBER_EQUINOX|Sep|22|22:20
2067|PENUMBRAL_LUNAR|Nov|21|00:05||November_2067_lunar_eclipse
2067|HYBRID_SOLAR|Dec|6|14:04|Magnitude: 1.0011|Solar_eclipse_of_December_6,_2067
2067|SOUTHERN_SOLSTICE|Dec|21|19:44
2068|EARTH_PERIHELION|Jan|4|14:29||APSIS
2068|MARCH_EQUINOX|Mar|19|18:51
2068|PARTIAL_LUNAR|May|17|05:42||May_2068_lunar_eclipse
2068|TOTAL_SOLAR|May|31|03:57|Magnitude: 1.0110|Solar_eclipse_of_May_31,_2068
2068|NORTHERN_SOLSTICE|Jun|20|11:55
2068|EARTH_APHELION|Jul|4|04:07||APSIS
2068|SEPTEMBER_EQUINOX|Sep|22|04:09
2068|TOTAL_LUNAR|Nov|9|11:47||November_2068_lunar_eclipse
2068|PARTIAL_SOLAR|Nov|24|21:33|Magnitude: 0.9109|Solar_eclipse_of_November_24,_2068
2068|SOUTHERN_SOLSTICE|Dec|21|01:34
2069|EARTH_PERIHELION|Jan|4|18:25||APSIS
2069|MARCH_EQUINOX|Mar|20|00:44
2069|PARTIAL_SOLAR|Apr|21|10:11|Magnitude: 0.8992|Solar_eclipse_of_April_21,_2069
2069|TOTAL_LUNAR|May|6|09:10||May_2069_lunar_eclipse
2069|PARTIAL_SOLAR|May|20|17:53|Magnitude: 0.0879|Solar_eclipse_of_May_20,_2069
2069|NORTHERN_SOLSTICE|Jun|20|17:40
2069|EARTH_APHELION|Jul|5|23:15||APSIS
2069|SEPTEMBER_EQUINOX|Sep|22|09:51
2069|PARTIAL_SOLAR|Oct|15|04:20|Magnitude: 0.5298|Solar_eclipse_of_October_15,_2069
2069|TOTAL_LUNAR|Oct|30|03:35||October_2069_lunar_eclipse
2069|SOUTHERN_SOLSTICE|Dec|21|07:21
2070|EARTH_PERIHELION|Jan|3|02:51||APSIS
2070|MARCH_EQUINOX|Mar|20|06:35
2070|TOTAL_SOLAR|Apr|11|02:36|Magnitude: 1.0472|Solar_eclipse_of_April_11,_2070
2070|NORTHERN_SOLSTICE|Jun|20|23:22
2070|EARTH_APHELION|Jul|6|12:01||APSIS
2070|SEPTEMBER_EQUINOX|Sep|22|15:45
2070|ANNULAR_SOLAR|Oct|4|07:09|Magnitude: 0.9731|Solar_eclipse_of_October_4,_2070
2070|PARTIAL_LUNAR|Oct|19|18:51||October_2070_lunar_eclipse
2070|SOUTHERN_SOLSTICE|Dec|21|13:19
2071|EARTH_PERIHELION|Jan|5|09:44||APSIS
2071|PENUMBRAL_LUNAR|Mar|16|01:31||March_2071_lunar_eclipse
2071|MARCH_EQUINOX|Mar|20|12:36
2071|ANNULAR_SOLAR|Mar|31|15:01|Magnitude: 0.9919|Solar_eclipse_of_March_31,_2071
2071|NORTHERN_SOLSTICE|Jun|21|05:21
2071|EARTH_APHELION|Jul|4|20:40||APSIS
2071|PENUMBRAL_LUNAR|Sep|9|15:06||September_2071_lunar_eclipse
2071|SEPTEMBER_EQUINOX|Sep|22|21:39
2071|TOTAL_SOLAR|Sep|23|17:20|Magnitude: 1.0333|Solar_eclipse_of_September_23,_2071
2071|SOUTHERN_SOLSTICE|Dec|21|19:05
2072|EARTH_PERIHELION|Jan|4|21:02||APSIS
2072|TOTAL_LUNAR|Mar|4|15:23||March_2072_lunar_eclipse
2072|MARCH_EQUINOX|Mar|19|18:19
2072|PARTIAL_SOLAR|Mar|19|20:11|Magnitude: 0.7199|Solar_eclipse_of_March_19,_2072
2072|NORTHERN_SOLSTICE|Jun|20|11:12
2072|EARTH_APHELION|Jul|6|13:26||APSIS
2072|TOTAL_LUNAR|Aug|28|16:06||August_2072_lunar_eclipse
2072|TOTAL_SOLAR|Sep|12|08:59|Magnitude: 1.0558|Solar_eclipse_of_September_12,_2072
2072|SEPTEMBER_EQUINOX|Sep|22|03:26
2072|SOUTHERN_SOLSTICE|Dec|21|00:54
2073|EARTH_PERIHELION|Jan|2|14:41||APSIS
2073|PARTIAL_SOLAR|Feb|7|01:56|Magnitude: 0.6768|Solar_eclipse_of_February_7,_2073
2073|TOTAL_LUNAR|Feb|22|07:25||February_2073_lunar_eclipse
2073|MARCH_EQUINOX|Mar|20|00:12
2073|NORTHERN_SOLSTICE|Jun|20|17:06
2073|EARTH_APHELION|Jul|5|10:53||APSIS
2073|TOTAL_SOLAR|Aug|3|17:15|Magnitude: 1.0294|Solar_eclipse_of_August_3,_2073
2073|TOTAL_LUNAR|Aug|17|17:43||August_2073_lunar_eclipse
2073|SEPTEMBER_EQUINOX|Sep|22|09:14
2073|SOUTHERN_SOLSTICE|Dec|21|06:50
2074|EARTH_PERIHELION|Jan|5|11:25||APSIS
2074|ANNULAR_SOLAR|Jan|27|06:44|Magnitude: 0.9798|Solar_eclipse_of_January_27,_2074
2074|PENUMBRAL_LUNAR|Feb|11|20:56||February_2074_lunar_eclipse
2074|MARCH_EQUINOX|Mar|20|06:09
2074|NORTHERN_SOLSTICE|Jun|20|22:59
2074|EARTH_APHELION|Jul|4|14:25||APSIS
2074|PENUMBRAL_LUNAR|Jul|8|17:22||July_2074_lunar_eclipse
2074|ANNULAR_SOLAR|Jul|24|03:11|Magnitude: 0.9838|Solar_eclipse_of_July_24,_2074
2074|PENUMBRAL_LUNAR|Aug|7|01:56||August_2074_lunar_eclipse
2074|SEPTEMBER_EQUINOX|Sep|22|15:04
2074|SOUTHERN_SOLSTICE|Dec|21|12:36
2075|PENUMBRAL_LUNAR|Jan|2|09:55||January_2075_lunar_eclipse
2075|EARTH_PERIHELION|Jan|4|02:14||APSIS
2075|TOTAL_SOLAR|Jan|16|18:36|Magnitude: 1.0311|Solar_eclipse_of_January_16,_2075
2075|MARCH_EQUINOX|Mar|20|11:48
2075|NORTHERN_SOLSTICE|Jun|21|04:41
2075|PARTIAL_LUNAR|Jun|28|09:56||June_2075_lunar_eclipse
2075|EARTH_APHELION|Jul|7|06:43||APSIS
2075|ANNULAR_SOLAR|Jul|13|06:06|Magnitude: 0.9467|Solar_eclipse_of_July_13,_2075
2075|SEPTEMBER_EQUINOX|Sep|22|21:00
2075|SOUTHERN_SOLSTICE|Dec|21|18:28
2075|PARTIAL_LUNAR|Dec|22|08:56||December_2075_lunar_eclipse
2076|EARTH_PERIHELION|Jan|3|23:33||APSIS
2076|TOTAL_SOLAR|Jan|6|10:07|Magnitude: 1.0342|Solar_eclipse_of_January_6,_2076
2076|MARCH_EQUINOX|Mar|19|17:37
2076|PARTIAL_SOLAR|Jun|1|17:31|Magnitude: 0.2897|Solar_eclipse_of_June_1,_2076
2076|TOTAL_LUNAR|Jun|17|02:40||June_2076_lunar_eclipse
2076|NORTHERN_SOLSTICE|Jun|20|10:35
2076|PARTIAL_SOLAR|Jul|1|06:51|Magnitude: 0.2746|Solar_eclipse_of_July_1,_2076
2076|EARTH_APHELION|Jul|4|11:19||APSIS
2076|SEPTEMBER_EQUINOX|Sep|22|02:48
2076|PARTIAL_SOLAR|Nov|26|11:43|Magnitude: 0.7315|Solar_eclipse_of_November_26,_2076
2076|TOTAL_LUNAR|Dec|10|11:35||December_2076_lunar_eclipse
2076|SOUTHERN_SOLSTICE|Dec|21|00:12
2077|EARTH_PERIHELION|Jan|4|20:53||APSIS
2077|MARCH_EQUINOX|Mar|19|23:30
2077|TOTAL_SOLAR|May|22|02:46|Magnitude: 1.0290|Solar_eclipse_of_May_22,_2077
2077|PARTIAL_LUNAR|Jun|6|15:00||June_2077_lunar_eclipse
2077|NORTHERN_SOLSTICE|Jun|20|16:23
2077|EARTH_APHELION|Jul|5|10:10||APSIS
2077|SEPTEMBER_EQUINOX|Sep|22|08:35
2077|ANNULAR_SOLAR|Nov|15|17:08|Magnitude: 0.9371|Solar_eclipse_of_November_15,_2077
2077|PARTIAL_LUNAR|Nov|29|21:36||November_2077_lunar_eclipse
2077|SOUTHERN_SOLSTICE|Dec|21|06:00
2078|EARTH_PERIHELION|Jan|3|04:23||APSIS
2078|MARCH_EQUINOX|Mar|20|05:11
2078|PENUMBRAL_LUNAR|Apr|27|04:36||April_2078_lunar_eclipse
2078|TOTAL_SOLAR|May|11|17:57|Magnitude: 1.0701|Solar_eclipse_of_May_11,_2078
2078|NORTHERN_SOLSTICE|Jun|20|21:58
2078|EARTH_APHELION|Jul|6|19:39||APSIS
2078|SEPTEMBER_EQUINOX|Sep|22|14:25
2078|PENUMBRAL_LUNAR|Oct|21|03:08||October_2078_lunar_eclipse
2078|ANNULAR_SOLAR|Nov|4|16:56|Magnitude: 0.9255|Solar_eclipse_of_November_4,_2078
2078|PENUMBRAL_LUNAR|Nov|19|12:40||November_2078_lunar_eclipse
2078|SOUTHERN_SOLSTICE|Dec|21|11:59
2079|EARTH_PERIHELION|Jan|5|00:15||APSIS
2079|MARCH_EQUINOX|Mar|20|11:03
2079|PARTIAL_LUNAR|Apr|16|05:11||April_2079_lunar_eclipse
2079|TOTAL_SOLAR|May|1|10:50|Magnitude: 1.0512|Solar_eclipse_of_May_1,_2079
2079|NORTHERN_SOLSTICE|Jun|21|03:51
2079|EARTH_APHELION|Jul|4|21:26||APSIS
2079|SEPTEMBER_EQUINOX|Sep|22|20:15
2079|TOTAL_LUNAR|Oct|10|17:31||October_2079_lunar_eclipse
2079|ANNULAR_SOLAR|Oct|24|18:11|Magnitude: 0.9484|Solar_eclipse_of_October_24,_2079
2079|SOUTHERN_SOLSTICE|Dec|21|17:46
2080|EARTH_PERIHELION|Jan|5|07:55||APSIS
2080|MARCH_EQUINOX|Mar|19|16:43
2080|PARTIAL_SOLAR|Mar|21|12:20|Magnitude: 0.8734|Solar_eclipse_of_March_21,_2080
2080|TOTAL_LUNAR|Apr|4|11:24||April_2080_lunar_eclipse
2080|NORTHERN_SOLSTICE|Jun|20|09:33
2080|EARTH_APHELION|Jul|6|06:41||APSIS
2080|PARTIAL_SOLAR|Sep|13|16:38|Magnitude: 0.8743|Solar_eclipse_of_September_13,_2080
2080|SEPTEMBER_EQUINOX|Sep|22|01:55
2080|TOTAL_LUNAR|Sep|29|01:53||September_2080_lunar_eclipse
2080|SOUTHERN_SOLSTICE|Dec|20|23:31
2081|EARTH_PERIHELION|Jan|2|18:56||APSIS
2081|ANNULAR_SOLAR|Mar|10|15:24|Magnitude: 0.9304|Solar_eclipse_of_March_10,_2081
2081|MARCH_EQUINOX|Mar|19|22:34
2081|PARTIAL_LUNAR|Mar|25|00:22||March_2081_lunar_eclipse
2081|NORTHERN_SOLSTICE|Jun|20|15:16
2081|EARTH_APHELION|Jul|5|21:26||APSIS
2081|TOTAL_SOLAR|Sep|3|09:08|Magnitude: 1.0720|Solar_eclipse_of_September_3,_2081
2081|PENUMBRAL_LUNAR|Sep|18|03:35||September_2081_lunar_eclipse
2081|SEPTEMBER_EQUINOX|Sep|22|07:38
2081|SOUTHERN_SOLSTICE|Dec|21|05:22
2082|EARTH_PERIHELION|Jan|5|13:51||APSIS
2082|PARTIAL_LUNAR|Feb|13|06:29||February_2082_lunar_eclipse
2082|ANNULAR_SOLAR|Feb|27|14:47|Magnitude: 0.9298|Solar_eclipse_of_February_27,_2082
2082|MARCH_EQUINOX|Mar|20|04:32
2082|NORTHERN_SOLSTICE|Jun|20|21:04
2082|EARTH_APHELION|Jul|4|16:22||APSIS
2082|TOTAL_SOLAR|Aug|24|01:16|Magnitude: 1.0452|Solar_eclipse_of_August_24,_2082
2082|SEPTEMBER_EQUINOX|Sep|22|13:24
2082|SOUTHERN_SOLSTICE|Dec|21|11:06
2083|EARTH_PERIHELION|Jan|4|11:28||APSIS
2083|TOTAL_LUNAR|Feb|2|18:27||February_2083_lunar_eclipse
2083|PARTIAL_SOLAR|Feb|16|18:07|Magnitude: 0.9433|Solar_eclipse_of_February_16,_2083
2083|MARCH_EQUINOX|Mar|20|10:08
2083|NORTHERN_SOLSTICE|Jun|21|02:41
2083|EARTH_APHELION|Jul|7|15:14||APSIS
2083|PARTIAL_SOLAR|Jul|15|00:14|Magnitude: 0.0168|Solar_eclipse_of_July_15,_2083
2083|TOTAL_LUNAR|Jul|29|01:06||July_2083_lunar_eclipse
2083|PARTIAL_SOLAR|Aug|13|12:35|Magnitude: 0.6146|Solar_eclipse_of_August_13,_2083
2083|SEPTEMBER_EQUINOX|Sep|22|19:10
2083|SOUTHERN_SOLSTICE|Dec|21|16:51
2084|EARTH_PERIHELION|Jan|3|16:49||APSIS
2084|PARTIAL_SOLAR|Jan|7|17:30|Magnitude: 0.8723|Solar_eclipse_of_January_7,_2084
2084|TOTAL_LUNAR|Jan|22|23:13||January_2084_lunar_eclipse
2084|MARCH_EQUINOX|Mar|19|15:58
2084|NORTHERN_SOLSTICE|Jun|20|08:39
2084|ANNULAR_SOLAR|Jul|3|01:50|Magnitude: 0.9421|Solar_eclipse_of_July_3,_2084
2084|EARTH_APHELION|Jul|4|22:43||APSIS
2084|PARTIAL_LUNAR|Jul|17|16:59||July_2084_lunar_eclipse
2084|SEPTEMBER_EQUINOX|Sep|22|00:58
2084|SOUTHERN_SOLSTICE|Dec|20|22:40
2084|TOTAL_SOLAR|Dec|27|09:14|Magnitude: 1.0396|Solar_eclipse_of_December_27,_2084
2085|EARTH_PERIHELION|Jan|5|04:33||APSIS
2085|PENUMBRAL_LUNAR|Jan|10|22:32||January_2085_lunar_eclipse
2085|MARCH_EQUINOX|Mar|19|21:53
2085|PENUMBRAL_LUNAR|Jun|8|02:18||June_2085_lunar_eclipse
2085|NORTHERN_SOLSTICE|Jun|20|14:33
2085|ANNULAR_SOLAR|Jun|22|03:21|Magnitude: 0.9704|Solar_eclipse_of_June_22,_2085
2085|EARTH_APHELION|Jul|4|21:34||APSIS
2085|PENUMBRAL_LUNAR|Jul|7|10:05||July_2085_lunar_eclipse
2085|SEPTEMBER_EQUINOX|Sep|22|06:43
2085|PENUMBRAL_LUNAR|Dec|1|08:26||December_2085_lunar_eclipse
2085|ANNULAR_SOLAR|Dec|16|22:38|Magnitude: 0.9971|Solar_eclipse_of_December_16,_2085
2085|SOUTHERN_SOLSTICE|Dec|21|04:29
2086|EARTH_PERIHELION|Jan|3|15:22||APSIS
2086|MARCH_EQUINOX|Mar|20|03:36
2086|PARTIAL_LUNAR|May|28|12:44||May_2086_lunar_eclipse
2086|TOTAL_SOLAR|Jun|11|11:07|Magnitude: 1.0174|Solar_eclipse_of_June_11,_2086
2086|NORTHERN_SOLSTICE|Jun|20|20:11
2086|EARTH_APHELION|Jul|7|01:39||APSIS
2086|SEPTEMBER_EQUINOX|Sep|22|12:33
2086|PARTIAL_LUNAR|Nov|20|20:20||November_2086_lunar_eclipse
2086|PARTIAL_SOLAR|Dec|6|05:39|Magnitude: 0.9271|Solar_eclipse_of_December_6,_2086
2086|SOUTHERN_SOLSTICE|Dec|21|10:24
2087|EARTH_PERIHELION|Jan|4|16:38||APSIS
2087|MARCH_EQUINOX|Mar|20|09:27
2087|PARTIAL_SOLAR|May|2|18:05|Magnitude: 0.8011|Solar_eclipse_of_May_2,_2087
2087|TOTAL_LUNAR|May|17|15:55||May_2087_lunar_eclipse
2087|PARTIAL_SOLAR|Jun|1|01:27|Magnitude: 0.2146|Solar_eclipse_of_June_1,_2087
2087|NORTHERN_SOLSTICE|Jun|21|02:05
2087|EARTH_APHELION|Jul|5|02:06||APSIS
2087|SEPTEMBER_EQUINOX|Sep|22|18:27
2087|PARTIAL_SOLAR|Oct|26|11:47|Magnitude: 0.4696|Solar_eclipse_of_October_26,_2087
2087|TOTAL_LUNAR|Nov|10|12:06||November_2087_lunar_eclipse
2087|SOUTHERN_SOLSTICE|Dec|21|16:07
2088|EARTH_PERIHELION|Jan|5|14:59||APSIS
2088|MARCH_EQUINOX|Mar|19|15:16
2088|TOTAL_SOLAR|Apr|21|10:32|Magnitude: 1.0474|Solar_eclipse_of_April_21,_2088
2088|PARTIAL_LUNAR|May|5|16:17||May_2088_lunar_eclipse
2088|NORTHERN_SOLSTICE|Jun|20|07:57
2088|EARTH_APHELION|Jul|5|22:11||APSIS
2088|SEPTEMBER_EQUINOX|Sep|22|00:18
2088|ANNULAR_SOLAR|Oct|14|14:48|Magnitude: 0.9727|Solar_eclipse_of_October_14,_2088
2088|PARTIAL_LUNAR|Oct|30|03:03||October_2088_lunar_eclipse
2088|SOUTHERN_SOLSTICE|Dec|20|21:56
2089|EARTH_PERIHELION|Jan|2|17:01||APSIS
2089|MARCH_EQUINOX|Mar|19|21:07
2089|PENUMBRAL_LUNAR|Mar|26|09:34||March_2089_lunar_eclipse
2089|ANNULAR_SOLAR|Apr|10|22:45|Magnitude: 0.9919|Solar_eclipse_of_April_10,_2089
2089|NORTHERN_SOLSTICE|Jun|20|13:43
2089|EARTH_APHELION|Jul|6|07:15||APSIS
2089|PENUMBRAL_LUNAR|Sep|19|22:11||September_2089_lunar_eclipse
2089|SEPTEMBER_EQUINOX|Sep|22|06:07
2089|TOTAL_SOLAR|Oct|4|01:15|Magnitude: 1.0333|Solar_eclipse_of_October_4,_2089
2089|SOUTHERN_SOLSTICE|Dec|21|03:53
2090|EARTH_PERIHELION|Jan|5|04:45||APSIS
2090|TOTAL_LUNAR|Mar|15|23:49||March_2090_lunar_eclipse
2090|MARCH_EQUINOX|Mar|20|03:03
2090|PARTIAL_SOLAR|Mar|31|03:38|Magnitude: 0.7843|Solar_eclipse_of_March_31,_2090
2090|NORTHERN_SOLSTICE|Jun|20|19:37
2090|EARTH_APHELION|Jul|4|15:09||APSIS
2090|TOTAL_LUNAR|Sep|8|22:52||September_2090_lunar_eclipse
2090|SEPTEMBER_EQUINOX|Sep|22|12:01
2090|TOTAL_SOLAR|Sep|23|16:57|Magnitude: 1.0562|Solar_eclipse_of_September_23,_2090
2090|SOUTHERN_SOLSTICE|Dec|21|09:45
2091|EARTH_PERIHELION|Jan|4|19:22||APSIS
2091|PARTIAL_SOLAR|Feb|18|09:55|Magnitude: 0.6558|Solar_eclipse_of_February_18,_2091
2091|TOTAL_LUNAR|Mar|5|15:58||March_2091_lunar_eclipse
2091|MARCH_EQUINOX|Mar|20|08:40
2091|NORTHERN_SOLSTICE|Jun|21|01:17
2091|EARTH_APHELION|Jul|7|12:55||APSIS
2091|TOTAL_SOLAR|Aug|15|00:35|Magnitude: 1.0216|Solar_eclipse_of_August_15,_2091
2091|TOTAL_LUNAR|Aug|29|00:38||August_2091_lunar_eclipse
2091|SEPTEMBER_EQUINOX|Sep|22|17:49
2091|SOUTHERN_SOLSTICE|Dec|21|15:37
2092|EARTH_PERIHELION|Jan|3|15:29||APSIS
2092|ANNULAR_SOLAR|Feb|7|15:10|Magnitude: 0.9840|Solar_eclipse_of_February_7,_2092
2092|PENUMBRAL_LUNAR|Feb|23|05:21||February_2092_lunar_eclipse
2092|MARCH_EQUINOX|Mar|19|14:33
2092|NORTHERN_SOLSTICE|Jun|20|07:14
2092|EARTH_APHELION|Jul|5|05:57||APSIS
2092|ANNULAR_SOLAR|Aug|3|10:00|Magnitude: 0.9794|Solar_eclipse_of_August_3,_2092
2092|PENUMBRAL_LUNAR|Aug|17|09:14||August_2092_lunar_eclipse
2092|SEPTEMBER_EQUINOX|Sep|21|23:41
2092|SOUTHERN_SOLSTICE|Dec|20|21:31
2093|EARTH_PERIHELION|Jan|5|10:16||APSIS
2093|PENUMBRAL_LUNAR|Jan|12|18:00||January_2093_lunar_eclipse
2093|TOTAL_SOLAR|Jan|27|03:22|Magnitude: 1.0340|Solar_eclipse_of_January_27,_2093
2093|MARCH_EQUINOX|Mar|19|20:35
2093|NORTHERN_SOLSTICE|Jun|20|13:08
2093|EARTH_APHELION|Jul|4|13:21||APSIS
2093|PARTIAL_LUNAR|Jul|8|17:24||July_2093_lunar_eclipse
2093|ANNULAR_SOLAR|Jul|23|12:32|Magnitude: 0.9463|Solar_eclipse_of_July_23,_2093
2093|SEPTEMBER_EQUINOX|Sep|22|05:30
2093|SOUTHERN_SOLSTICE|Dec|21|03:21
2094|PARTIAL_LUNAR|Jan|1|17:00||January_2094_lunar_eclipse
2094|EARTH_PERIHELION|Jan|4|00:17||APSIS
2094|TOTAL_SOLAR|Jan|16|18:59|Magnitude: 1.0342|Solar_eclipse_of_January_16,_2094
2094|MARCH_EQUINOX|Mar|20|02:20
2094|PARTIAL_SOLAR|Jun|13|00:22|Magnitude: 0.1618|Solar_eclipse_of_June_13,_2094
2094|NORTHERN_SOLSTICE|Jun|20|18:40
2094|TOTAL_LUNAR|Jun|28|10:02||June_2094_lunar_eclipse
2094|EARTH_APHELION|Jul|7|10:07||APSIS
2094|PARTIAL_SOLAR|Jul|12|13:25|Magnitude: 0.4224|Solar_eclipse_of_July_12,_2094
2094|SEPTEMBER_EQUINOX|Sep|22|11:15
2094|PARTIAL_SOLAR|Dec|7|20:06|Magnitude: 0.7046|Solar_eclipse_of_December_7,_2094
2094|SOUTHERN_SOLSTICE|Dec|21|09:11
2094|TOTAL_LUNAR|Dec|21|19:57||December_2094_lunar_eclipse
2095|EARTH_PERIHELION|Jan|4|03:56||APSIS
2095|MARCH_EQUINOX|Mar|20|08:14
2095|TOTAL_SOLAR|Jun|2|10:08|Magnitude: 1.0332|Solar_eclipse_of_June_2,_2095
2095|PARTIAL_LUNAR|Jun|17|22:00||June_2095_lunar_eclipse
2095|NORTHERN_SOLSTICE|Jun|21|00:38
2095|EARTH_APHELION|Jul|5|13:09||APSIS
2095|SEPTEMBER_EQUINOX|Sep|22|17:10
2095|ANNULAR_SOLAR|Nov|27|01:03|Magnitude: 0.9330|Solar_eclipse_of_November_27,_2095
2095|PARTIAL_LUNAR|Dec|11|06:15||December_2095_lunar_eclipse
2095|SOUTHERN_SOLSTICE|Dec|21|15:00
2096|EARTH_PERIHELION|Jan|5|21:56||APSIS
2096|MARCH_EQUINOX|Mar|19|14:03
2096|PENUMBRAL_LUNAR|May|7|11:25||May_2096_lunar_eclipse
2096|TOTAL_SOLAR|May|22|01:37|Magnitude: 1.0737|Solar_eclipse_of_May_22,_2096
2096|NORTHERN_SOLSTICE|Jun|20|06:31
2096|EARTH_APHELION|Jul|5|13:39||APSIS
2096|SEPTEMBER_EQUINOX|Sep|21|22:55
2096|PENUMBRAL_LUNAR|Oct|31|11:30||October_2096_lunar_eclipse
2096|ANNULAR_SOLAR|Nov|15|00:36|Magnitude: 0.9237|Solar_eclipse_of_November_15,_2096
2096|PENUMBRAL_LUNAR|Nov|29|21:22||November_2096_lunar_eclipse
2096|SOUTHERN_SOLSTICE|Dec|20|20:46
2097|EARTH_PERIHELION|Jan|3|00:52||APSIS
2097|MARCH_EQUINOX|Mar|19|19:49
2097|PARTIAL_LUNAR|Apr|26|12:18||April_2097_lunar_eclipse
2097|TOTAL_SOLAR|May|11|18:35|Magnitude: 1.0538|Solar_eclipse_of_May_11,_2097
2097|NORTHERN_SOLSTICE|Jun|20|12:14
2097|EARTH_APHELION|Jul|6|16:04||APSIS
2097|SEPTEMBER_EQUINOX|Sep|22|04:37
2097|TOTAL_LUNAR|Oct|21|01:31||October_2097_lunar_eclipse
2097|ANNULAR_SOLAR|Nov|4|02:01|Magnitude: 0.9494|Solar_eclipse_of_November_4,_2097
2097|SOUTHERN_SOLSTICE|Dec|21|02:38
2098|EARTH_PERIHELION|Jan|5|02:34||APSIS
2098|MARCH_EQUINOX|Mar|20|01:38
2098|PARTIAL_SOLAR|Apr|1|20:03|Magnitude: 0.7984|Solar_eclipse_of_April_1,_2098
2098|TOTAL_LUNAR|Apr|15|19:05||April_2098_lunar_eclipse
2098|NORTHERN_SOLSTICE|Jun|20|18:01
2098|EARTH_APHELION|Jul|4|16:43||APSIS
2098|SEPTEMBER_EQUINOX|Sep|22|10:22
2098|PARTIAL_SOLAR|Sep|25|00:31|Magnitude: 0.7871|Solar_eclipse_of_September_25,_2098
2098|TOTAL_LUNAR|Oct|10|09:20||October_2098_lunar_eclipse
2098|PARTIAL_SOLAR|Oct|24|10:36|Magnitude: 0.0056|Solar_eclipse_of_October_24,_2098
2098|SOUTHERN_SOLSTICE|Dec|21|08:19
2099|EARTH_PERIHELION|Jan|5|06:18||APSIS
2099|MARCH_EQUINOX|Mar|20|07:17
2099|ANNULAR_SOLAR|Mar|21|22:55|Magnitude: 0.9318|Solar_eclipse_of_March_21,_2099
2099|PARTIAL_LUNAR|Apr|5|08:31||April_2099_lunar_eclipse
2099|NORTHERN_SOLSTICE|Jun|20|23:41
2099|EARTH_APHELION|Jul|7|08:08||APSIS
2099|TOTAL_SOLAR|Sep|14|16:58|Magnitude: 1.0684|Solar_eclipse_of_September_14,_2099
2099|SEPTEMBER_EQUINOX|Sep|22|16:10
2099|SOUTHERN_SOLSTICE|Dec|21|14:04
    """

    class Event(var type: EventType, var extra: Any?, var time: Calendar, var link: String?) : Comparable<Event> {

        override fun compareTo(other: Event): Int {
            val result = time.compareTo(other.time)
            return if (result == 0) {
                1
            } else result
        }

    }

    enum class EventType constructor(val displayName: String, val body: Body) {

        MARCH_EQUINOX("March Equinox", Body.SUN),
        SEPTEMBER_EQUINOX("September Equinox", Body.SUN),
        NORTHERN_SOLSTICE("Northern Solstice", Body.SUN),
        SOUTHERN_SOLSTICE("Southern Solstice", Body.SUN),
        PHASE("Moon Phase", Body.MOON),
        PARTIAL_SOLAR("Partial Solar Eclipse", Body.SUN),
        TOTAL_SOLAR("Total Solar Eclipse", Body.SUN),
        ANNULAR_SOLAR("Annular Solar Eclipse", Body.SUN),
        HYBRID_SOLAR("Hybrid Solar Eclipse", Body.SUN),
        PARTIAL_LUNAR("Partial Lunar Eclipse", Body.MOON),
        TOTAL_LUNAR("Total Lunar Eclipse", Body.MOON),
        PENUMBRAL_LUNAR("Penumbral Lunar Eclipse", Body.MOON),
        EARTH_APHELION("Earth Aphelion", Body.SUN),
        EARTH_PERIHELION("Earth Perihelion", Body.SUN)

    }

}
