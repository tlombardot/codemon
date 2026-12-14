package nicestring;

import java.util.Arrays;
import java.util.regex.Pattern;
import java.util.stream.IntStream;

public class NiceCheckString {

    public static final Pattern FORBIDDEN_STRINGS = Pattern.compile("^(?!.*(?:ab|cd|pq|xy)).*$");
    public static final Pattern DOUBLE_LETTER = Pattern.compile("^(?=.*([a-z])\\1).*$");
    public static final Pattern THREE_VOWELS = Pattern.compile("^(?=(?:[^aeiou]*[aeiou]){3}).*$");

    public int countNiceStrings(String[] strings) {
        return (int) Arrays.stream(strings)
                .filter(this::isNice)
                .count();
    }

    public int countNiceStringsPartTwo(String[] strings) {
        return (int) Arrays.stream(strings)
                .filter(this::isNicePartTwo)
                .count();
    }

    public boolean isNice(String characters) {
        return hasThreeVowels(characters) && hasDoubleLetter(characters)
                && hasNoForbiddenStrings(characters);
    }

    public boolean isNicePartTwo(String characters) {
        return hasNonOverlappingPair(characters) && hasRepeatingLetterWithOneBetween(characters);
    }

    private boolean hasThreeVowels(String characters) {
        return THREE_VOWELS.matcher(characters).matches();
    }

    private boolean hasDoubleLetter(String characters) {
        return DOUBLE_LETTER.matcher(characters).matches();
    }

    private boolean hasNoForbiddenStrings(String characters) {
        return FORBIDDEN_STRINGS.matcher(characters).matches();
    }

    private boolean hasNonOverlappingPair(String characters) {
        return IntStream.range(0, characters.length() - 1)
                .anyMatch(i -> characters.indexOf(characters.substring(i, i + 2), i + 2) != -1);
    }

    private boolean hasRepeatingLetterWithOneBetween(String characters) {
        return IntStream.range(0, characters.length() - 2)
                .anyMatch(i -> characters.charAt(i) == characters.charAt(i + 2));
    }

}