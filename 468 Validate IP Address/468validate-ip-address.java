class Solution {
    public String validIPAddress(String queryIP) {
        if (queryIP == null || queryIP.isEmpty()) {
            return "Neither";
        }
        if (queryIP.indexOf('.') >= 0 && queryIP.indexOf(':') < 0) {
            return isValidIPv4(queryIP) ? "IPv4" : "Neither";
        }
        if (queryIP.indexOf(':') >= 0 && queryIP.indexOf('.') < 0) {
            return isValidIPv6(queryIP) ? "IPv6" : "Neither";
        }
        return "Neither";
    }

    private boolean isValidIPv4(String ip) {
        // Limit = -1 preserves trailing empty strings like "1.1.1.1."
        String[] parts = ip.split("\\.", -1);
        if (parts.length != 4) {
            return false;
        }
        for (String part : parts) {
            if (part.isEmpty() || part.length() > 3) {
                return false;
            }
            if (part.length() > 1 && part.charAt(0) == '0') {
                return false;
            }
            int num = 0;
            for (int i = 0; i < part.length(); i++) {
                char c = part.charAt(i);
                if (c < '0' || c > '9') {
                    return false;
                }
                num = num * 10 + (c - '0');
            }
            if (num < 0 || num > 255) {
                return false;
            }
        }
        return true;
    }

    private boolean isValidIPv6(String ip) {
        // Limit = -1 preserves trailing colons like "...7334:"
        String[] parts = ip.split(":", -1);
        if (parts.length != 8) {
            return false;
        }
        for (String part : parts) {
            if (part.isEmpty() || part.length() > 4) {
                return false;
            }
            for (int i = 0; i < part.length(); i++) {
                char c = part.charAt(i);
                boolean isDigit = c >= '0' && c <= '9';
                boolean isLowerHex = c >= 'a' && c <= 'f';
                boolean isUpperHex = c >= 'A' && c <= 'F';
                if (!isDigit && !isLowerHex && !isUpperHex) {
                    return false;
                }
            }
        }
        return true;
    }
}