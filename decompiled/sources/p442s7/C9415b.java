package p442s7;

import java.io.IOException;
import java.io.PushbackReader;
import java.io.Reader;

/* JADX INFO: renamed from: s7.b */
/* JADX INFO: loaded from: classes.dex */
public final class C9415b extends PushbackReader {

    /* JADX INFO: renamed from: a */
    public int f38778a;

    /* JADX INFO: renamed from: b */
    public int f38779b;

    /* JADX INFO: renamed from: c */
    public int f38780c;

    public C9415b(Reader reader) {
        super(reader, 8);
        this.f38778a = 0;
        this.f38779b = 0;
        this.f38780c = 0;
    }

    @Override // java.io.PushbackReader, java.io.FilterReader, java.io.Reader
    public final int read(char[] cArr, int i11, int i12) throws IOException {
        int i13;
        int i14;
        char[] cArr2 = new char[8];
        int i15 = 1;
        int i16 = i11;
        int i17 = 0;
        int i18 = 0;
        loop0: while (true) {
            i13 = i15;
            while (true) {
                if (i13 == 0 || i17 >= i12) {
                    break loop0;
                }
                i13 = super.read(cArr2, i18, i15) == i15 ? i15 : 0;
                if (i13 != 0) {
                    char c11 = cArr2[i18];
                    int i19 = this.f38778a;
                    if (i19 != 0) {
                        if (i19 != i15) {
                            int i21 = i15;
                            if (i19 != 2) {
                                if (i19 != 3) {
                                    if (i19 != 4) {
                                        if (i19 == 5) {
                                            this.f38778a = 0;
                                        }
                                    } else if ('0' <= c11 && c11 <= '9') {
                                        this.f38779b = Character.digit(c11, 10) + (this.f38779b * 10);
                                        int i22 = this.f38780c + 1;
                                        this.f38780c = i22;
                                        if (i22 <= 5) {
                                            this.f38778a = 4;
                                        } else {
                                            this.f38778a = 5;
                                        }
                                    } else if (c11 == ';' && AbstractC9417d.m18534a((char) this.f38779b)) {
                                        this.f38778a = 0;
                                        i14 = this.f38779b;
                                        c11 = (char) i14;
                                    } else {
                                        this.f38778a = 5;
                                    }
                                } else if (('0' <= c11 && c11 <= '9') || (('a' <= c11 && c11 <= 'f') || ('A' <= c11 && c11 <= 'F'))) {
                                    this.f38779b = Character.digit(c11, 16) + (this.f38779b * 16);
                                    int i23 = this.f38780c + 1;
                                    this.f38780c = i23;
                                    if (i23 <= 4) {
                                        this.f38778a = 3;
                                    } else {
                                        this.f38778a = 5;
                                    }
                                } else if (c11 == ';' && AbstractC9417d.m18534a((char) this.f38779b)) {
                                    this.f38778a = 0;
                                    i14 = this.f38779b;
                                    c11 = (char) i14;
                                } else {
                                    this.f38778a = 5;
                                }
                            } else if (c11 == 'x') {
                                this.f38779b = 0;
                                this.f38780c = 0;
                                this.f38778a = 3;
                            } else if ('0' > c11 || c11 > '9') {
                                this.f38778a = 5;
                            } else {
                                this.f38779b = Character.digit(c11, 10);
                                this.f38780c = i21;
                                this.f38778a = 4;
                            }
                            i15 = i21;
                        } else if (c11 == '#') {
                            this.f38778a = 2;
                        } else {
                            this.f38778a = 5;
                        }
                        i15 = 1;
                    } else if (c11 == '&') {
                        i15 = 1;
                        this.f38778a = 1;
                    } else {
                        i15 = 1;
                    }
                    int i24 = this.f38778a;
                    if (i24 == 0) {
                        if (AbstractC9417d.m18534a(c11)) {
                            c11 = ' ';
                        }
                        cArr[i16] = c11;
                        i17++;
                        i16++;
                    } else if (i24 == 5) {
                        unread(cArr2, 0, i18 + 1);
                    } else {
                        i18++;
                    }
                    i18 = 0;
                } else if (i18 > 0) {
                    break;
                }
            }
            unread(cArr2, 0, i18);
            this.f38778a = 5;
            i18 = 0;
        }
        if (i17 > 0 || i13 != 0) {
            return i17;
        }
        return -1;
    }
}
