package p545x9;

import com.samsung.android.lib.episode.EternalContract;
import java.util.SimpleTimeZone;
import mc.C7244a;
import p417r7.C8914b;
import p442s7.C9418e;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: x9.c8 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11686c8 {
    /* JADX WARN: Code duplicated, block: B:151:0x0285  */
    /* JADX INFO: renamed from: a */
    public static C9418e m20966a(String str) {
        int i11;
        int i12;
        int i13;
        if (str == null || str.length() == 0) {
            throw new C8914b("Empty convert-string", 5);
        }
        C9418e c9418e = new C9418e();
        int iM15581c = 0;
        c9418e.f38787a = 0;
        c9418e.f38788b = 0;
        c9418e.f38789c = 0;
        c9418e.f38790d = 0;
        c9418e.f38791e = 0;
        c9418e.f38792f = 0;
        c9418e.f38793s = null;
        c9418e.f38784L = false;
        c9418e.f38785M = false;
        c9418e.f38786Q = false;
        if (str.length() != 0) {
            C7244a c7244a = new C7244a();
            c7244a.f30705b = 0;
            c7244a.f30704a = str;
            if (c7244a.m15580b(0) == '-') {
                c7244a.m15583e();
            }
            int iM15581c2 = c7244a.m15581c(9999, "Invalid year in date string");
            if (c7244a.m15582d() && c7244a.m15579a() != '-') {
                throw new C8914b("Invalid date string, after year", 5);
            }
            if (c7244a.m15580b(0) == '-') {
                iM15581c2 = -iM15581c2;
            }
            c9418e.f38787a = Math.min(Math.abs(iM15581c2), 9999);
            c9418e.f38784L = true;
            if (c7244a.m15582d()) {
                c7244a.m15583e();
                int iM15581c3 = c7244a.m15581c(12, "Invalid month in date string");
                if (c7244a.m15582d() && c7244a.m15579a() != '-') {
                    throw new C8914b("Invalid date string, after month", 5);
                }
                if (iM15581c3 < 1) {
                    c9418e.f38788b = 1;
                } else if (iM15581c3 > 12) {
                    c9418e.f38788b = 12;
                } else {
                    c9418e.f38788b = iM15581c3;
                }
                c9418e.f38784L = true;
                if (c7244a.m15582d()) {
                    c7244a.m15583e();
                    int iM15581c4 = c7244a.m15581c(31, "Invalid day in date string");
                    if (c7244a.m15582d() && c7244a.m15579a() != 'T') {
                        throw new C8914b("Invalid date string, after day", 5);
                    }
                    if (iM15581c4 < 1) {
                        c9418e.f38789c = 1;
                    } else if (iM15581c4 > 31) {
                        c9418e.f38789c = 31;
                    } else {
                        c9418e.f38789c = iM15581c4;
                    }
                    c9418e.f38784L = true;
                    if (c7244a.m15582d()) {
                        c7244a.m15583e();
                        c9418e.f38790d = Math.min(Math.abs(c7244a.m15581c(23, "Invalid hour in date string")), 23);
                        c9418e.f38785M = true;
                        if (c7244a.m15582d()) {
                            if (c7244a.m15579a() == ':') {
                                c7244a.m15583e();
                                int iM15581c5 = c7244a.m15581c(59, "Invalid minute in date string");
                                if (c7244a.m15582d() && c7244a.m15579a() != ':' && c7244a.m15579a() != 'Z' && c7244a.m15579a() != '+' && c7244a.m15579a() != '-') {
                                    throw new C8914b("Invalid date string, after minute", 5);
                                }
                                c9418e.f38791e = Math.min(Math.abs(iM15581c5), 59);
                                c9418e.f38785M = true;
                            }
                            if (c7244a.m15582d()) {
                                if (c7244a.m15582d() && c7244a.m15579a() == ':') {
                                    c7244a.m15583e();
                                    int iM15581c6 = c7244a.m15581c(59, "Invalid whole seconds in date string");
                                    if (c7244a.m15582d() && c7244a.m15579a() != '.' && c7244a.m15579a() != 'Z' && c7244a.m15579a() != '+' && c7244a.m15579a() != '-') {
                                        throw new C8914b("Invalid date string, after whole seconds", 5);
                                    }
                                    c9418e.f38792f = Math.min(Math.abs(iM15581c6), 59);
                                    c9418e.f38785M = true;
                                    if (c7244a.m15579a() == '.') {
                                        c7244a.m15583e();
                                        int i14 = c7244a.f30705b;
                                        int iM15581c7 = c7244a.m15581c(999999999, "Invalid fractional seconds in date string");
                                        if (c7244a.m15582d() && c7244a.m15579a() != 'Z' && c7244a.m15579a() != '+' && c7244a.m15579a() != '-') {
                                            throw new C8914b("Invalid date string, after fractional second", 5);
                                        }
                                        int i15 = c7244a.f30705b - i14;
                                        while (i15 > 9) {
                                            iM15581c7 /= 10;
                                            i15--;
                                        }
                                        while (i15 < 9) {
                                            iM15581c7 *= 10;
                                            i15++;
                                        }
                                        c9418e.f38783H = iM15581c7;
                                        c9418e.f38785M = true;
                                    }
                                } else if (c7244a.m15579a() != 'Z' && c7244a.m15579a() != '+' && c7244a.m15579a() != '-') {
                                    throw new C8914b("Invalid date string, after time", 5);
                                }
                                if (c7244a.m15582d()) {
                                    if (c7244a.m15579a() == 'Z') {
                                        c7244a.m15583e();
                                    } else {
                                        if (c7244a.m15582d()) {
                                            if (c7244a.m15579a() == '+') {
                                                i11 = 1;
                                            } else {
                                                if (c7244a.m15579a() != '-') {
                                                    throw new C8914b("Time zone must begin with 'Z', '+', or '-'", 5);
                                                }
                                                i11 = -1;
                                            }
                                            c7244a.m15583e();
                                            int iM15581c8 = c7244a.m15581c(23, "Invalid time zone hour in date string");
                                            if (c7244a.m15582d()) {
                                                if (c7244a.m15579a() != ':') {
                                                    throw new C8914b("Invalid date string, after time zone hour", 5);
                                                }
                                                c7244a.m15583e();
                                                iM15581c = c7244a.m15581c(59, "Invalid time zone minute in date string");
                                            }
                                            int i16 = i11;
                                            i12 = iM15581c;
                                            iM15581c = iM15581c8;
                                            i13 = i16;
                                        }
                                        c9418e.f38793s = new SimpleTimeZone(AbstractC8471a.m17540a(i12, EternalContract.ONEUI_6_0_0, iM15581c * 3600000, i13), "");
                                        c9418e.f38785M = true;
                                        c9418e.f38786Q = true;
                                        if (c7244a.m15582d()) {
                                            throw new C8914b("Invalid date string, extra chars at end", 5);
                                        }
                                    }
                                    i12 = 0;
                                    i13 = 0;
                                    c9418e.f38793s = new SimpleTimeZone(AbstractC8471a.m17540a(i12, EternalContract.ONEUI_6_0_0, iM15581c * 3600000, i13), "");
                                    c9418e.f38785M = true;
                                    c9418e.f38786Q = true;
                                    if (c7244a.m15582d()) {
                                        throw new C8914b("Invalid date string, extra chars at end", 5);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return c9418e;
    }
}
