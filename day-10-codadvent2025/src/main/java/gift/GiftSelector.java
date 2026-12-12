package gift;

import java.util.List;

public class GiftSelector {
    private GiftSelector() {
    }

    private static boolean isChildOlder(Child child) {
        return child.age() >= 14;
    }

    public static String selectGiftFor(Child child) {
        if (isChildOlder(child)) {
            return giftForOlder(child);
        } else {
            return giftForUnder14(child);
        }
    }

    private static String giftForOlder(Child child) {
        if (child.kindness() <= 0.5) {
            return null;
        } else {
            return giftForUnder14(child);
        }
    }

    private static String giftForUnder14(Child child) {
        return switch(child.behavior()) {
            case NAUGHTY -> null;
            case NORMAL -> firstFeasibleGift(child.giftRequests().reversed());
            case NICE -> firstFeasibleGift(child.giftRequests());
        };
    }

    private static String firstFeasibleGift(List<GiftRequest> giftRequests) {
        return giftRequests.stream()
                .filter(GiftRequest::isFeasible)
                .map(GiftRequest::giftName)
                .findFirst()
                .orElse(null);
    }
}