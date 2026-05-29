import java.awt.Color;
import java.awt.Graphics2D;

/**
 * Bitmap-style ASCII font renderer.
 */
public final class Font {
    private Font() {
    }

    /**
     * Draws text.
     *
     * @param g graphics
     * @param text text
     * @param x x
     * @param y y
     * @param scale pixel scale
     * @param color color
     */
    public static void draw(Graphics2D g, String text, int x, int y, int scale, Color color) {
        g.setColor(color);
        int px = x;
        for (int i = 0; i < text.length(); i++) {
            char c = Character.toUpperCase(text.charAt(i));
            if (c == ' ') {
                px += 4 * scale;
            } else {
                glyph(g, c, px, y, scale);
                px += 6 * scale;
            }
        }
    }

    private static void glyph(Graphics2D g, char c, int x, int y, int s) {
        int bits = pattern(c);
        for (int row = 0; row < 7; row++) {
            for (int col = 0; col < 5; col++) {
                if (((bits >> (row * 5 + col)) & 1) != 0) {
                    g.fillRect(x + col * s, y + row * s, s, s);
                }
            }
        }
    }

    private static int pattern(char c) {
        String[] rows;
        if (c >= '0' && c <= '9') {
            rows = new String[][]{
                {"11111","10001","10011","10101","11001","10001","11111"},
                {"00100","01100","00100","00100","00100","00100","01110"},
                {"11110","00001","00001","11110","10000","10000","11111"},
                {"11110","00001","00001","01110","00001","00001","11110"},
                {"10010","10010","10010","11111","00010","00010","00010"},
                {"11111","10000","10000","11110","00001","00001","11110"},
                {"01111","10000","10000","11110","10001","10001","01110"},
                {"11111","00001","00010","00100","01000","01000","01000"},
                {"01110","10001","10001","01110","10001","10001","01110"},
                {"01110","10001","10001","01111","00001","00001","11110"}
            }[c - '0'];
        } else {
            rows = letter(c);
        }
        int bits = 0;
        for (int r = 0; r < rows.length; r++) for (int col = 0; col < 5; col++) if (rows[r].charAt(col) == '1') bits |= 1 << (r * 5 + col);
        return bits;
    }

    private static String[] letter(char c) {
        switch (c) {
            case 'A': return new String[]{"01110","10001","10001","11111","10001","10001","10001"};
            case 'B': return new String[]{"11110","10001","10001","11110","10001","10001","11110"};
            case 'C': return new String[]{"01111","10000","10000","10000","10000","10000","01111"};
            case 'D': return new String[]{"11110","10001","10001","10001","10001","10001","11110"};
            case 'E': return new String[]{"11111","10000","10000","11110","10000","10000","11111"};
            case 'F': return new String[]{"11111","10000","10000","11110","10000","10000","10000"};
            case 'G': return new String[]{"01111","10000","10000","10011","10001","10001","01111"};
            case 'H': return new String[]{"10001","10001","10001","11111","10001","10001","10001"};
            case 'I': return new String[]{"11111","00100","00100","00100","00100","00100","11111"};
            case 'J': return new String[]{"00111","00010","00010","00010","10010","10010","01100"};
            case 'K': return new String[]{"10001","10010","10100","11000","10100","10010","10001"};
            case 'L': return new String[]{"10000","10000","10000","10000","10000","10000","11111"};
            case 'M': return new String[]{"10001","11011","10101","10101","10001","10001","10001"};
            case 'N': return new String[]{"10001","11001","10101","10011","10001","10001","10001"};
            case 'O': return new String[]{"01110","10001","10001","10001","10001","10001","01110"};
            case 'P': return new String[]{"11110","10001","10001","11110","10000","10000","10000"};
            case 'Q': return new String[]{"01110","10001","10001","10001","10101","10010","01101"};
            case 'R': return new String[]{"11110","10001","10001","11110","10100","10010","10001"};
            case 'S': return new String[]{"01111","10000","10000","01110","00001","00001","11110"};
            case 'T': return new String[]{"11111","00100","00100","00100","00100","00100","00100"};
            case 'U': return new String[]{"10001","10001","10001","10001","10001","10001","01110"};
            case 'V': return new String[]{"10001","10001","10001","10001","10001","01010","00100"};
            case 'W': return new String[]{"10001","10001","10001","10101","10101","10101","01010"};
            case 'X': return new String[]{"10001","10001","01010","00100","01010","10001","10001"};
            case 'Y': return new String[]{"10001","10001","01010","00100","00100","00100","00100"};
            case 'Z': return new String[]{"11111","00001","00010","00100","01000","10000","11111"};
            case ':': return new String[]{"00000","00100","00100","00000","00100","00100","00000"};
            case '.': return new String[]{"00000","00000","00000","00000","00000","01100","01100"};
            case '-': return new String[]{"00000","00000","00000","11111","00000","00000","00000"};
            case '/': return new String[]{"00001","00010","00100","00100","01000","10000","10000"};
            default: return new String[]{"11111","10001","00110","00100","00110","10001","11111"};
        }
    }
}
