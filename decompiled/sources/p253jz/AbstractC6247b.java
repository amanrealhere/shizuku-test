package p253jz;

import kotlin.jvm.internal.AbstractC6405j;
import p227iz.C5921v;

/* JADX INFO: renamed from: jz.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6247b {

    /* JADX INFO: renamed from: a */
    public static final char[] f27689a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: renamed from: a */
    public static final int m14076a(char c11) {
        if ('0' <= c11 && c11 < ':') {
            return c11 - '0';
        }
        if ('a' <= c11 && c11 < 'g') {
            return c11 - 'W';
        }
        if ('A' <= c11 && c11 < 'G') {
            return c11 - '7';
        }
        throw new IllegalArgumentException("Unexpected hex digit: " + c11);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0026 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:12:0x0027  */
    /* JADX INFO: renamed from: b */
    public static final int m14077b(C5921v c5921v, int i11) {
        int i12;
        int[] iArr = c5921v.f26554f;
        int i13 = i11 + 1;
        int length = c5921v.f26553e.length;
        AbstractC6405j.m14278f(iArr, "<this>");
        int i14 = length - 1;
        int i15 = 0;
        while (i15 <= i14) {
            i12 = (i15 + i14) >>> 1;
            int i16 = iArr[i12];
            if (i16 < i13) {
                i15 = i12 + 1;
            } else {
                if (i16 <= i13) {
                    if (i12 >= 0) {
                        return i12;
                    }
                    return ~i12;
                }
                i14 = i12 - 1;
            }
        }
        i12 = (-i15) - 1;
        if (i12 >= 0) {
            return i12;
        }
        return ~i12;
    }
}
