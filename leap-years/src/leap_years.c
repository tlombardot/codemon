#include "leap_years.h"

bool is_leap_year(int year) {
    if(year < 1600 || year > 4000){
        return false;
    }

    if ((year%4) == 0){
        if ((year%100) != 0){
            return true;
        }else{
            if ((year%400) == 0){
                return true;
            }else{
                return false;
            }
        }
    }else{
        return false;
    }
}
