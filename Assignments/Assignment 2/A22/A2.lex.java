import java.io.*;


class A2 {
	private final int YY_BUFFER_SIZE = 512;
	private final int YY_F = -1;
	private final int YY_NO_STATE = -1;
	private final int YY_NOT_ACCEPT = 0;
	private final int YY_START = 1;
	private final int YY_END = 2;
	private final int YY_NO_ANCHOR = 4;
	private final int YY_BOL = 128;
	private final int YY_EOF = 129;
	public final int YYEOF = -1;

	static int $0 = 0, $1 = 0, $2 = 0, $3 = 0, $4 = 0;
	public static void main(String $5[]) throws IOException {
		A2 $6 = new A2(new FileInputStream("A2.input"));
		while ($6.yylex() >= 0);
		FileWriter $7 = new FileWriter("A2.output");
		$7.write("\156\165\155\142\145\162\163\072\040" + $3 + "\012" + "\143\157\155\155\145\156\164\163\072\040" + $1 + "\012" + "\154\151\156\145\163\072\040" + $4 + "\012" + "\161\165\157\164\145\144\123\164\162\151\156\147\072\040" + $0 + "\012" + "\151\144\145\156\164\151\146\151\145\162\163\072\040" + $2 + "\012");
		$7.close();
	}
	private java.io.BufferedReader yy_reader;
	private int yy_buffer_index;
	private int yy_buffer_read;
	private int yy_buffer_start;
	private int yy_buffer_end;
	private char yy_buffer[];
	private boolean yy_at_bol;
	private int yy_lexical_state;

	A2 (java.io.Reader reader) {
		this ();
		if (null == reader) {
			throw (new Error("Error: Bad input stream initializer."));
		}
		yy_reader = new java.io.BufferedReader(reader);
	}

	A2 (java.io.InputStream instream) {
		this ();
		if (null == instream) {
			throw (new Error("Error: Bad input stream initializer."));
		}
		yy_reader = new java.io.BufferedReader(new java.io.InputStreamReader(instream));
	}

	private A2 () {
		yy_buffer = new char[YY_BUFFER_SIZE];
		yy_buffer_read = 0;
		yy_buffer_index = 0;
		yy_buffer_start = 0;
		yy_buffer_end = 0;
		yy_at_bol = true;
		yy_lexical_state = YYINITIAL;

	yybegin(_5);
	}

	private boolean yy_eof_done = false;
	private final int _5 = 2;
	private final int YYINITIAL = 0;
	private final int _0 = 1;
	private final int yy_state_dtrans[] = {
		0,
		51,
		46
	};
	private void yybegin (int state) {
		yy_lexical_state = state;
	}
	private int yy_advance ()
		throws java.io.IOException {
		int next_read;
		int i;
		int j;

		if (yy_buffer_index < yy_buffer_read) {
			return yy_buffer[yy_buffer_index++];
		}

		if (0 != yy_buffer_start) {
			i = yy_buffer_start;
			j = 0;
			while (i < yy_buffer_read) {
				yy_buffer[j] = yy_buffer[i];
				++i;
				++j;
			}
			yy_buffer_end = yy_buffer_end - yy_buffer_start;
			yy_buffer_start = 0;
			yy_buffer_read = j;
			yy_buffer_index = j;
			next_read = yy_reader.read(yy_buffer,
					yy_buffer_read,
					yy_buffer.length - yy_buffer_read);
			if (-1 == next_read) {
				return YY_EOF;
			}
			yy_buffer_read = yy_buffer_read + next_read;
		}

		while (yy_buffer_index >= yy_buffer_read) {
			if (yy_buffer_index >= yy_buffer.length) {
				yy_buffer = yy_double(yy_buffer);
			}
			next_read = yy_reader.read(yy_buffer,
					yy_buffer_read,
					yy_buffer.length - yy_buffer_read);
			if (-1 == next_read) {
				return YY_EOF;
			}
			yy_buffer_read = yy_buffer_read + next_read;
		}
		return yy_buffer[yy_buffer_index++];
	}
	private void yy_move_end () {
		if (yy_buffer_end > yy_buffer_start &&
		    '\n' == yy_buffer[yy_buffer_end-1])
			yy_buffer_end--;
		if (yy_buffer_end > yy_buffer_start &&
		    '\r' == yy_buffer[yy_buffer_end-1])
			yy_buffer_end--;
	}
	private boolean yy_last_was_cr=false;
	private void yy_mark_start () {
		yy_buffer_start = yy_buffer_index;
	}
	private void yy_mark_end () {
		yy_buffer_end = yy_buffer_index;
	}
	private void yy_to_mark () {
		yy_buffer_index = yy_buffer_end;
		yy_at_bol = (yy_buffer_end > yy_buffer_start) &&
		            ('\r' == yy_buffer[yy_buffer_end-1] ||
		             '\n' == yy_buffer[yy_buffer_end-1] ||
		             2028/*LS*/ == yy_buffer[yy_buffer_end-1] ||
		             2029/*PS*/ == yy_buffer[yy_buffer_end-1]);
	}
	private java.lang.String yytext () {
		return (new java.lang.String(yy_buffer,
			yy_buffer_start,
			yy_buffer_end - yy_buffer_start));
	}
	private int yylength () {
		return yy_buffer_end - yy_buffer_start;
	}
	private char[] yy_double (char buf[]) {
		int i;
		char newbuf[];
		newbuf = new char[2*buf.length];
		for (i = 0; i < buf.length; ++i) {
			newbuf[i] = buf[i];
		}
		return newbuf;
	}
	private final int YY_E_INTERNAL = 0;
	private final int YY_E_MATCH = 1;
	private java.lang.String yy_error_string[] = {
		"Error: Internal error.\n",
		"Error: Unmatched input.\n"
	};
	private void yy_error (int code,boolean fatal) {
		java.lang.System.out.print(yy_error_string[code]);
		java.lang.System.out.flush();
		if (fatal) {
			throw new Error("Fatal Error.\n");
		}
	}
	private int[][] unpackFromString(int size1, int size2, String st) {
		int colonIndex = -1;
		String lengthString;
		int sequenceLength = 0;
		int sequenceInteger = 0;

		int commaIndex;
		String workString;

		int res[][] = new int[size1][size2];
		for (int i= 0; i < size1; i++) {
			for (int j= 0; j < size2; j++) {
				if (sequenceLength != 0) {
					res[i][j] = sequenceInteger;
					sequenceLength--;
					continue;
				}
				commaIndex = st.indexOf(',');
				workString = (commaIndex==-1) ? st :
					st.substring(0, commaIndex);
				st = st.substring(commaIndex+1);
				colonIndex = workString.indexOf(':');
				if (colonIndex == -1) {
					res[i][j]=Integer.parseInt(workString);
					continue;
				}
				lengthString =
					workString.substring(colonIndex+1);
				sequenceLength=Integer.parseInt(lengthString);
				workString=workString.substring(0,colonIndex);
				sequenceInteger=Integer.parseInt(workString);
				res[i][j] = sequenceInteger;
				sequenceLength--;
			}
		}
		return res;
	}
	private int yy_acpt[] = {
		/* 0 */ YY_NOT_ACCEPT,
		/* 1 */ YY_NO_ANCHOR,
		/* 2 */ YY_NO_ANCHOR,
		/* 3 */ YY_NO_ANCHOR,
		/* 4 */ YY_NO_ANCHOR,
		/* 5 */ YY_NO_ANCHOR,
		/* 6 */ YY_NO_ANCHOR,
		/* 7 */ YY_NO_ANCHOR,
		/* 8 */ YY_NO_ANCHOR,
		/* 9 */ YY_NO_ANCHOR,
		/* 10 */ YY_NOT_ACCEPT,
		/* 11 */ YY_NO_ANCHOR,
		/* 12 */ YY_NO_ANCHOR,
		/* 13 */ YY_NO_ANCHOR,
		/* 14 */ YY_NO_ANCHOR,
		/* 15 */ YY_NOT_ACCEPT,
		/* 16 */ YY_NO_ANCHOR,
		/* 17 */ YY_NO_ANCHOR,
		/* 18 */ YY_NOT_ACCEPT,
		/* 19 */ YY_NO_ANCHOR,
		/* 20 */ YY_NO_ANCHOR,
		/* 21 */ YY_NOT_ACCEPT,
		/* 22 */ YY_NO_ANCHOR,
		/* 23 */ YY_NO_ANCHOR,
		/* 24 */ YY_NOT_ACCEPT,
		/* 25 */ YY_NO_ANCHOR,
		/* 26 */ YY_NO_ANCHOR,
		/* 27 */ YY_NOT_ACCEPT,
		/* 28 */ YY_NO_ANCHOR,
		/* 29 */ YY_NO_ANCHOR,
		/* 30 */ YY_NOT_ACCEPT,
		/* 31 */ YY_NO_ANCHOR,
		/* 32 */ YY_NO_ANCHOR,
		/* 33 */ YY_NOT_ACCEPT,
		/* 34 */ YY_NO_ANCHOR,
		/* 35 */ YY_NOT_ACCEPT,
		/* 36 */ YY_NO_ANCHOR,
		/* 37 */ YY_NOT_ACCEPT,
		/* 38 */ YY_NOT_ACCEPT,
		/* 39 */ YY_NOT_ACCEPT,
		/* 40 */ YY_NOT_ACCEPT,
		/* 41 */ YY_NOT_ACCEPT,
		/* 42 */ YY_NOT_ACCEPT,
		/* 43 */ YY_NOT_ACCEPT,
		/* 44 */ YY_NOT_ACCEPT,
		/* 45 */ YY_NOT_ACCEPT,
		/* 46 */ YY_NOT_ACCEPT,
		/* 47 */ YY_NOT_ACCEPT,
		/* 48 */ YY_NOT_ACCEPT,
		/* 49 */ YY_NOT_ACCEPT,
		/* 50 */ YY_NOT_ACCEPT,
		/* 51 */ YY_NOT_ACCEPT,
		/* 52 */ YY_NO_ANCHOR,
		/* 53 */ YY_NOT_ACCEPT,
		/* 54 */ YY_NO_ANCHOR,
		/* 55 */ YY_NO_ANCHOR,
		/* 56 */ YY_NOT_ACCEPT,
		/* 57 */ YY_NO_ANCHOR,
		/* 58 */ YY_NO_ANCHOR,
		/* 59 */ YY_NO_ANCHOR,
		/* 60 */ YY_NO_ANCHOR,
		/* 61 */ YY_NO_ANCHOR,
		/* 62 */ YY_NO_ANCHOR,
		/* 63 */ YY_NO_ANCHOR,
		/* 64 */ YY_NO_ANCHOR,
		/* 65 */ YY_NO_ANCHOR,
		/* 66 */ YY_NO_ANCHOR,
		/* 67 */ YY_NO_ANCHOR,
		/* 68 */ YY_NO_ANCHOR,
		/* 69 */ YY_NO_ANCHOR,
		/* 70 */ YY_NO_ANCHOR,
		/* 71 */ YY_NO_ANCHOR,
		/* 72 */ YY_NO_ANCHOR
	};
	private int yy_cmap[] = unpackFromString(1,130,
"2:10,24,2:2,25,2:20,1,2:4,3,2:2,5,2:3,23,4,22:10,2:7,11,18,21,12,10,13,19,2" +
"1,8,21:2,14,20,17,21:3,7,15,9,16,21,6,21:3,2:6,21:26,2:5,0:2")[0];

	private int yy_rmap[] = unpackFromString(1,73,
"0,1:5,2,3,1:2,4,5,6,7,8,9,10,11,12,13,14,15,16,17,18,19,20,21,22,23,24,25,2" +
"6,27,28,29,30,31,32,33,34,35,36,37,38,39,40,28,30,41,8,42,43,44,45,46,44,47" +
",48,49,50,51,52,53,54,55,56,57,58,59,6,60,61")[0];

	private int yy_nxt[][] = unpackFromString(62,26,
"1,2:5,11,16,19,2,22,2:4,25,2:2,54,2,28,2:3,3,10,-1:32,70,65,70:15,-1:25,7,5" +
"0,-1:26,3,-1:8,15,-1:24,70:17,-1:9,70:7,12,70:3,17,70:5,-1:25,14,-1:11,35,-" +
"1:27,18,-1:21,70:3,12,70:13,-1:12,37,-1,38,-1:27,4,-1:3,21,-1:14,70:6,12,70" +
":10,-1:12,4,-1:30,24,-1:2,27,-1:14,70:6,12,70,12,70:8,-1:18,39,-1:19,30,-1:" +
"22,70:4,12,70:12,-1:15,4,-1:24,53,-1:20,70:11,12,70:5,-1:10,40,-1:23,45,-1:" +
"26,70:13,12,70:3,-1:22,56,-1:7,8,47:24,-1:9,39,-1:17,48:2,8,48:22,-1:16,42," +
"-1:21,4,-1,4,-1:21,4,-1:23,43,-1:34,4,-1:15,41,-1:35,44,-1:27,4,-1:10,5,-1:" +
"21,1,34,2,36,55,2,6,63,13,70,52,70:4,71,70:2,72,70,64,70,7,2,3,10,-1:5,9,-1" +
":20,1,2:4,31,11,16,19,2,22,2:4,25,2:2,54,2,28,2:3,3,10,-1:6,70:8,58,70:2,20" +
",70:5,-1:11,41,-1:27,33,-1:20,49,-1:26,70:3,68,70,23,70:11,-1:9,70:9,26,70:" +
"7,-1:9,70:2,29,70:14,-1:9,70:3,26,70:13,-1:9,70,29,70:15,-1:9,70:11,32,70:5" +
",-1:9,70:4,57,70:12,-1:9,70:5,59,70:11,-1:9,70:2,60,70:14,-1:9,70,69,70:15," +
"-1:9,70:13,59,70:3,-1:9,70:10,61,70:6,-1:9,70:2,62,70:14,-1:9,70:3,66,70:13" +
",-1:9,70:4,67,70:12,-1:3");

	public int yylex ()
		throws java.io.IOException {
		int yy_lookahead;
		int yy_anchor = YY_NO_ANCHOR;
		int yy_state = yy_state_dtrans[yy_lexical_state];
		int yy_next_state = YY_NO_STATE;
		int yy_last_accept_state = YY_NO_STATE;
		boolean yy_initial = true;
		int yy_this_accept;

		yy_mark_start();
		yy_this_accept = yy_acpt[yy_state];
		if (YY_NOT_ACCEPT != yy_this_accept) {
			yy_last_accept_state = yy_state;
			yy_mark_end();
		}
		while (true) {
			if (yy_initial && yy_at_bol) yy_lookahead = YY_BOL;
			else yy_lookahead = yy_advance();
			yy_next_state = YY_F;
			yy_next_state = yy_nxt[yy_rmap[yy_state]][yy_cmap[yy_lookahead]];
			if (YY_EOF == yy_lookahead && true == yy_initial) {
				return YYEOF;
			}
			if (YY_F != yy_next_state) {
				yy_state = yy_next_state;
				yy_initial = false;
				yy_this_accept = yy_acpt[yy_state];
				if (YY_NOT_ACCEPT != yy_this_accept) {
					yy_last_accept_state = yy_state;
					yy_mark_end();
				}
			}
			else {
				if (YY_NO_STATE == yy_last_accept_state) {
					throw (new Error("Lexical Error: Unmatched Input."));
				}
				else {
					yy_anchor = yy_acpt[yy_last_accept_state];
					if (0 != (YY_END & yy_anchor)) {
						yy_move_end();
					}
					yy_to_mark();
					switch (yy_last_accept_state) {
					case 1:
						
					case -2:
						break;
					case 2:
						{}
					case -3:
						break;
					case 3:
						{$4++;}
					case -4:
						break;
					case 4:
						{}
					case -5:
						break;
					case 5:
						{yybegin(_5); $1++;}
					case -6:
						break;
					case 6:
						{$2++;}
					case -7:
						break;
					case 7:
						{$3++;}
					case -8:
						break;
					case 8:
						{$0++;}
					case -9:
						break;
					case 9:
						{yybegin(_0);}
					case -10:
						break;
					case 11:
						{}
					case -11:
						break;
					case 12:
						{}
					case -12:
						break;
					case 13:
						{$2++;}
					case -13:
						break;
					case 14:
						{$3++;}
					case -14:
						break;
					case 16:
						{}
					case -15:
						break;
					case 17:
						{$2++;}
					case -16:
						break;
					case 19:
						{}
					case -17:
						break;
					case 20:
						{$2++;}
					case -18:
						break;
					case 22:
						{}
					case -19:
						break;
					case 23:
						{$2++;}
					case -20:
						break;
					case 25:
						{}
					case -21:
						break;
					case 26:
						{$2++;}
					case -22:
						break;
					case 28:
						{}
					case -23:
						break;
					case 29:
						{$2++;}
					case -24:
						break;
					case 31:
						{}
					case -25:
						break;
					case 32:
						{$2++;}
					case -26:
						break;
					case 34:
						{}
					case -27:
						break;
					case 36:
						{}
					case -28:
						break;
					case 52:
						{$2++;}
					case -29:
						break;
					case 54:
						{}
					case -30:
						break;
					case 55:
						{}
					case -31:
						break;
					case 57:
						{$2++;}
					case -32:
						break;
					case 58:
						{$2++;}
					case -33:
						break;
					case 59:
						{$2++;}
					case -34:
						break;
					case 60:
						{$2++;}
					case -35:
						break;
					case 61:
						{$2++;}
					case -36:
						break;
					case 62:
						{$2++;}
					case -37:
						break;
					case 63:
						{$2++;}
					case -38:
						break;
					case 64:
						{$2++;}
					case -39:
						break;
					case 65:
						{$2++;}
					case -40:
						break;
					case 66:
						{$2++;}
					case -41:
						break;
					case 67:
						{$2++;}
					case -42:
						break;
					case 68:
						{$2++;}
					case -43:
						break;
					case 69:
						{$2++;}
					case -44:
						break;
					case 70:
						{$2++;}
					case -45:
						break;
					case 71:
						{$2++;}
					case -46:
						break;
					case 72:
						{$2++;}
					case -47:
						break;
					default:
						yy_error(YY_E_INTERNAL,false);
					case -1:
					}
					yy_initial = true;
					yy_state = yy_state_dtrans[yy_lexical_state];
					yy_next_state = YY_NO_STATE;
					yy_last_accept_state = YY_NO_STATE;
					yy_mark_start();
					yy_this_accept = yy_acpt[yy_state];
					if (YY_NOT_ACCEPT != yy_this_accept) {
						yy_last_accept_state = yy_state;
						yy_mark_end();
					}
				}
			}
		}
	}
}
