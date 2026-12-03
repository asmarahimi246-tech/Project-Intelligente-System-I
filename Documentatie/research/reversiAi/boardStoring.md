its best to store the board as a bitboard with 64 bit because it is faster than an object  
this is very difficult and might take some time

example in java:

```javascript
/**
 * Bitboard
 */
public class ReversiBitboard {
    // standard starting position
    long black = 0x0000000810000000L;
    long white = 0x0000001008000000L;

    // edge masks to prevent wrapping between H-file and A-file
    // used for diagonal checks
    static final long NOT_A_FILE = 0xFEFEFEFEFEFEFEFEL;
    static final long NOT_H_FILE = 0x7F7F7F7F7F7F7F7FL;
}
```