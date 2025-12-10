package kjm.bootProject2.Mapleproject.util;

import org.springframework.stereotype.Component;

@Component("numfmt")
public class KoreanNumberFormatter {

    // 어떤 타입이 와도 처리 (String, Long, Integer 등)
    public String eokMan(Object value) {
        if (value == null) return "0";

        long v;
        if (value instanceof Number n) {
            v = n.longValue();
        } else {
            String s = value.toString();
            if (s.isBlank()) return "0";
            // 쉼표/공백/한글단위 등 비숫자 제거
            s = s.replaceAll("[^0-9-]", "");
            v = s.isEmpty() ? 0L : Long.parseLong(s);
        } 
        return formatEokMan(v);
    }

    private String formatEokMan(long v) {
        boolean negative = v < 0;
        if (negative) v = -v; 

        long eok = v / 100_000_000L; // 억
        v %= 100_000_000L;
        long man = v / 10_000L;      // 만
        long rest = v % 10_000L;     // 나머지

        StringBuilder sb = new StringBuilder();
        if (negative) sb.append("-");

        if (eok > 0) sb.append(eok).append("억 ");
        if (man > 0) sb.append(man).append("만 ");
        if (rest > 0 || (eok == 0 && man == 0)) sb.append(rest);

        return sb.toString().trim();
    }
}
