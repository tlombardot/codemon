#include <assert.h>
#include <stdio.h>

#include "leap_years.h"

static void test_non_leap_year(void) {
    assert(is_leap_year(2001) == false);
}

static void test_divisible_by_4(void) {
    assert(is_leap_year(1996) == true);
}

static void test_divisible_by_100_not_400(void) {
    assert(is_leap_year(1900) == false);
}

static void test_divisible_by_400(void) {
    assert(is_leap_year(2000) == true);
}
static void test_out_of_range(void) {
    assert(is_leap_year(1500) == false);
    assert(is_leap_year(4500) == false);
} 

int main(void) {
    test_non_leap_year();
    test_divisible_by_4();
    test_divisible_by_100_not_400();
    test_divisible_by_400();
    test_out_of_range();

    printf("Tout les tests sont passées !\n");
    return 0;
}
