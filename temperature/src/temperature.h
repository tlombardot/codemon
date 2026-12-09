#ifndef TEMPERATURE_H
#define TEMPERATURE_H

#include <stddef.h>

/**
 * Retourne la température la plus proche de zéro parmi le tableau donné.
 * Retourne 0 si aucune température n'est fournie (count == 0).
 */
int closest_to_zero(const int *temperatures, size_t count);

#endif
