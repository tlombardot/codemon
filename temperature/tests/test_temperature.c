#include <assert.h>
#include <stdio.h>

#include "temperature.h"

static void test_empty(void) {
    assert(closest_to_zero(NULL, 0) == 0);
}

static void test_single_positive(void) {
    int temps[] = {5};
    assert(closest_to_zero(temps, 1) == 5);
}

static void test_simple_list(void) {
    int temps[] = {1, -2, -8, 4, 5};
    assert(closest_to_zero(temps, 5) == 1);
}

static void test_only_negatives(void) {
    int temps[] = {-12, -5, -137};
    assert(closest_to_zero(temps, 3) == -5);
}

static void test_tie_prefers_positive(void) {
    int temps[] = {-5, 5};
    assert(closest_to_zero(temps, 2) == 5);
}

int main(void) {
    test_empty();
    test_single_positive();
    test_simple_list();
    test_only_negatives();
    test_tie_prefers_positive();

    printf("Tous les tests sont passés !\n");
    return 0;
}
