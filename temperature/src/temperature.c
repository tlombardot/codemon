#include "temperature.h"
#include <stdlib.h>

int closest_to_zero(const int *temperatures, size_t count) {
    int closest = 0;
    for (size_t i = 0; i < count; i++)
    {
        if (temperatures[i] == 0)
            return 0;
        if (closest == 0 || abs(temperatures[i]) < abs(closest) || (abs(temperatures[i]) == abs(closest) && temperatures[i] > closest))
            closest = temperatures[i];
    }
    
    return closest;
}
