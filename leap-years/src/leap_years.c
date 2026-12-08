#include "leap_years.h"

bool is_leap_year(int year) {
    if(year < 1600 || year > 4000){
        return false;
    }

    return (year % 4 == 0 && (year % 100 != 0 || year % 400 == 0));
}
