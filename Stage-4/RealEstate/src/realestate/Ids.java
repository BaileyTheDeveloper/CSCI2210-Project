package realestate;

/**
 * Helpers for the numbered IDs (such as PROP3 or INSP12) that the managers generate.
 */
final class Ids {
    private Ids() {
    }

    /**
     * Returns the number at the end of an ID, or 0 if the ID does not end in a number.
     */
    static int numericSuffix(String id) {
        if (id == null) {
            return 0;
        }
        int start = id.length();
        while (start > 0 && Character.isDigit(id.charAt(start - 1))) {
            start--;
        }
        if (start == id.length() || id.length() - start > 9) {
            return 0;
        }
        return Integer.parseInt(id.substring(start));
    }
}
