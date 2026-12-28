package o00;

import b50.AbstractC1064d;
import c10.C1388t0;
import com.samsung.android.sdk.cover.ScoverState;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import h00.AbstractC5254o;
import h00.C5231c0;
import h00.C5248l;
import h00.C5258q;
import h00.EnumC5244j;
import h00.InterfaceC5232d;
import h00.InterfaceC5238g;
import java.util.Arrays;

/* JADX INFO: renamed from: o00.n */
/* JADX INFO: loaded from: classes2.dex */
public final class C7742n implements InterfaceC5232d {

    /* JADX INFO: renamed from: a */
    public long[] f32401a;

    /* JADX INFO: renamed from: b */
    public long[] f32402b;

    /* JADX INFO: renamed from: c */
    public long[][] f32403c;

    /* JADX INFO: renamed from: d */
    public final int f32404d;

    /* JADX INFO: renamed from: e */
    public int f32405e;

    /* JADX INFO: renamed from: f */
    public int f32406f;

    /* JADX INFO: renamed from: s */
    public boolean f32407s;

    /* JADX INFO: renamed from: H */
    public static final byte[] f32393H = {-88, 67, 95, 6, 107, 117, 108, 89, 113, -33, -121, -107, 23, -16, -40, 9, 109, -13, 29, -53, -55, 77, 44, -81, 121, -32, -105, -3, 111, 75, 69, 57, 62, -35, -93, 79, -76, -74, -102, 14, 31, -65, 21, -31, 73, -46, -109, -58, -110, 114, -98, 97, -47, 99, -6, -18, -12, 25, -43, -83, 88, -92, -69, -95, -36, -14, -125, 55, 66, -28, 122, 50, -100, -52, -85, 74, -113, 110, 4, 39, 46, -25, -30, 90, -106, 22, 35, 43, -62, 101, 102, 15, -68, -87, 71, 65, 52, 72, -4, -73, 106, -120, -91, 83, -122, -7, 91, -37, 56, 123, -61, 30, 34, 51, 36, 40, 54, -57, -78, 59, -114, 119, -70, -11, 20, -97, 8, 85, -101, 76, -2, 96, 92, -38, 24, 70, -51, 125, 33, -80, 63, 27, -119, -1, -21, -124, 105, 58, -99, -41, -45, 112, 103, 64, -75, -34, 93, 48, -111, -79, 120, 17, 1, -27, 0, 104, -104, -96, -59, 2, -90, 116, 45, 11, -94, 118, -77, -66, -50, -67, -82, -23, -118, 49, 28, -20, -15, -103, -108, -86, -10, 38, 47, -17, -24, -116, 53, 3, -44, 127, -5, 5, -63, 94, -112, 32, 61, -126, -9, -22, 10, 13, 126, -8, 80, 26, -60, 7, 87, -72, 60, 98, -29, -56, -84, 82, 100, 16, -48, -39, 19, 12, 18, 41, 81, -71, -49, -42, 115, -115, -127, 84, -64, -19, 78, 68, -89, 42, -123, 37, -26, -54, 124, -117, 86, -128};

    /* JADX INFO: renamed from: L */
    public static final byte[] f32394L = {-50, -69, -21, -110, -22, -53, 19, -63, -23, 58, -42, -78, -46, -112, 23, -8, 66, 21, 86, -76, 101, 28, -120, 67, -59, 92, 54, -70, -11, 87, 103, -115, 49, -10, 100, 88, -98, -12, 34, -86, 117, 15, 2, -79, -33, 109, 115, 77, 124, 38, 46, -9, 8, 93, 68, 62, -97, 20, -56, -82, 84, 16, -40, -68, 26, 107, 105, -13, -67, 51, -85, -6, -47, -101, 104, 78, 22, -107, -111, -18, 76, 99, -114, 91, -52, 60, 25, -95, -127, 73, 123, -39, 111, 55, 96, -54, -25, 43, 72, -3, -106, 69, -4, 65, 18, 13, 121, -27, -119, -116, -29, 32, 48, -36, -73, 108, 74, -75, 63, -105, -44, 98, 45, 6, -92, -91, -125, 95, 42, -38, -55, 0, 126, -94, 85, -65, 17, -43, -100, -49, 14, 10, 61, 81, 125, -109, 27, -2, -60, 71, 9, -122, 11, -113, -99, 106, 7, -71, -80, -104, 24, 50, 113, 75, -17, 59, 112, -96, -28, 64, -1, -61, -87, -26, 120, -7, -117, 70, -128, 30, 56, -31, -72, -88, -32, 12, 35, 118, 29, 37, 36, 5, -15, 110, -108, 40, -102, -124, -24, -93, 79, 119, -45, -123, -30, 82, -14, -126, 80, 122, 47, 116, 83, -77, 97, -81, 57, 53, -34, -51, 31, -103, -84, -83, 114, 44, -35, -48, -121, -66, 94, -90, -20, 4, -58, 3, 52, -5, -37, 89, -74, -62, 1, -16, 90, -19, -89, 102, 33, 127, -118, 39, -57, -64, 41, -41};

    /* JADX INFO: renamed from: M */
    public static final byte[] f32395M = {-109, -39, -102, -75, -104, 34, 69, -4, -70, 106, -33, 2, -97, -36, 81, 89, 74, 23, 43, -62, -108, -12, -69, -93, 98, -28, 113, -44, -51, 112, 22, -31, 73, 60, -64, -40, 92, -101, -83, -123, 83, -95, 122, -56, 45, -32, -47, 114, -90, 44, -60, -29, 118, 120, -73, -76, 9, 59, 14, 65, 76, -34, -78, -112, 37, -91, -41, 3, 17, 0, -61, 46, -110, -17, 78, 18, -99, 125, -53, 53, 16, -43, 79, -98, 77, -87, 85, -58, -48, 123, 24, -105, -45, 54, -26, 72, 86, -127, -113, 119, -52, -100, -71, -30, -84, -72, 47, 21, -92, 124, -38, 56, 30, 11, 5, -42, 20, 110, 108, 126, 102, -3, -79, -27, 96, -81, 94, 51, -121, -55, -16, 93, 109, 63, -120, -115, -57, -9, 29, -23, -20, -19, -128, 41, 39, -49, -103, -88, 80, 15, 55, 36, 40, 48, -107, -46, 62, 91, 64, -125, -77, 105, 87, 31, 7, 28, -118, -68, 32, -21, -50, -114, -85, -18, 49, -94, 115, -7, -54, 58, 26, -5, 13, -63, -2, -6, -14, 111, -67, -106, -35, 67, 82, -74, 8, -13, -82, -66, 25, -119, 50, 38, -80, -22, 75, 100, -124, -126, 107, -11, 121, -65, 1, 95, 117, 99, 27, 35, 61, 104, 42, 101, -24, -111, -10, -1, 19, 88, -15, 71, 10, 127, -59, -89, -25, 97, 90, 6, 70, 68, 66, 4, -96, -37, 57, -122, 84, -86, -116, 52, 33, -117, -8, 12, 116, 103};

    /* JADX INFO: renamed from: Q */
    public static final byte[] f32396Q = {104, -115, -54, 77, 115, 75, 78, 42, -44, 82, 38, -77, 84, 30, 25, 31, 34, 3, 70, 61, 45, 74, 83, -125, 19, -118, -73, -43, 37, 121, -11, -67, 88, 47, 13, 2, -19, 81, -98, 17, -14, 62, 85, 94, -47, 22, 60, 102, 112, 93, -13, 69, 64, -52, -24, -108, 86, 8, -50, 26, 58, -46, -31, -33, -75, 56, 110, 14, -27, -12, -7, -122, -23, 79, -42, -123, 35, -49, 50, -103, 49, 20, -82, -18, -56, 72, -45, 48, -95, -110, 65, -79, 24, -60, 44, 113, 114, 68, 21, -3, 55, -66, 95, -86, -101, -120, -40, -85, -119, -100, -6, 96, -22, -68, 98, 12, 36, -90, -88, -20, 103, 32, -37, 124, 40, -35, -84, 91, 52, 126, 16, -15, 123, -113, 99, -96, 5, -102, 67, 119, 33, -65, 39, 9, -61, -97, -74, -41, 41, -62, -21, -64, -92, -117, -116, 29, -5, -1, -63, -78, -105, 46, -8, 101, -10, 117, 7, 4, 73, 51, -28, -39, -71, -48, 66, -57, 108, -112, 0, -114, 111, 80, 1, -59, -38, 71, 63, -51, 105, -94, -30, 122, -89, -58, -109, 15, 10, 6, -26, 43, -106, -93, 28, -81, 106, 18, -124, 57, -25, -80, -126, -9, -2, -99, -121, 92, -127, 53, -34, -76, -91, -4, -128, -17, -53, -69, 107, 118, -70, 90, 125, 120, 11, -107, -29, -83, 116, -104, 59, 54, 100, 109, -36, -16, 89, -87, 76, 23, 127, -111, -72, -55, 87, 27, -32, 97};

    /* JADX INFO: renamed from: X */
    public static final byte[] f32398X = {-92, -94, -87, -59, 78, -55, 3, -39, 126, 15, -46, -83, -25, -45, 39, 91, -29, -95, -24, -26, 124, 42, 85, 12, -122, 57, -41, -115, -72, 18, 111, 40, -51, -118, 112, 86, 114, -7, -65, 79, 115, -23, -9, 87, 22, -84, 80, -64, -99, -73, 71, 113, 96, -60, 116, 67, 108, 31, -109, 119, -36, -50, 32, -116, -103, 95, 68, 1, -11, 30, -121, 94, 97, 44, 75, 29, -127, 21, -12, 35, -42, -22, -31, 103, -15, 127, -2, -38, 60, 7, 83, 106, -124, -100, -53, 2, -125, 51, -35, 53, -30, 89, 90, -104, -91, -110, 100, 4, 6, 16, 77, 28, -105, 8, 49, -18, -85, 5, -81, 121, -96, 24, 70, 109, -4, -119, -44, -57, -1, -16, -49, 66, -111, -8, 104, 10, 101, -114, -74, -3, -61, -17, 120, 76, -52, -98, 48, 46, -68, 11, 84, 26, -90, -69, 38, -128, 72, -108, 50, 125, -89, 63, -82, 34, 61, 102, -86, -10, 0, 93, -67, 74, -32, 59, -76, 23, -117, -97, 118, -80, 36, -102, 37, 99, -37, -21, 122, 62, 92, -77, -79, 41, -14, -54, 88, 110, -40, -88, 47, 117, -33, 20, -5, 19, 73, -120, -78, -20, -28, 52, 45, -106, -58, 58, -19, -107, 14, -27, -123, 107, 64, 33, -101, 9, 25, 43, 82, -34, 69, -93, -6, 81, -62, -75, -47, -112, -71, -13, 55, -63, 13, -70, 65, 17, 56, 123, -66, -48, -43, 105, 54, -56, 98, 27, -126, -113};

    /* JADX INFO: renamed from: Y */
    public static final byte[] f32399Y = {-125, -14, 42, -21, -23, -65, 123, -100, 52, -106, -115, -104, -71, 105, -116, 41, 61, -120, 104, 6, 57, 17, 76, 14, -96, 86, 64, -110, 21, -68, -77, -36, 111, -8, 38, -70, -66, -67, 49, -5, -61, -2, -128, 97, -31, 122, 50, -46, 112, 32, -95, 69, -20, -39, 26, 93, -76, -40, 9, -91, 85, -114, 55, 118, -87, 103, 16, 23, 54, 101, -79, -107, 98, 89, 116, -93, 80, 47, 75, -56, -48, -113, -51, -44, 60, -122, 18, 29, 35, -17, -12, 83, 25, 53, -26, 127, 94, -42, 121, 81, 34, 20, -9, 30, 74, 66, -101, 65, 115, 45, -63, 92, -90, -94, -32, 46, -45, 40, -69, -55, -82, 106, -47, 90, 48, -112, -124, -7, -78, 88, -49, 126, -59, -53, -105, -28, 22, 108, -6, -80, 109, 31, 82, -103, 13, 78, 3, -111, -62, 77, 100, 119, -97, -35, -60, 73, -118, -102, 36, 56, -89, 87, -123, -57, 124, 125, -25, -10, -73, -84, 39, 70, -34, -33, 59, -41, -98, 43, 11, -43, 19, 117, -16, 114, -74, -99, 27, 1, 63, 68, -27, -121, -3, 7, -15, -85, -108, 24, -22, -4, 58, -126, 95, 5, 84, -37, 0, -117, -29, 72, 12, -54, 120, -119, 10, -1, 62, 91, -127, -18, 113, -30, -38, 44, -72, -75, -52, 110, -88, 107, -83, 96, -58, 8, 4, 2, -24, -11, 79, -92, -13, -64, -50, 67, 37, 28, 33, 51, 15, -81, 71, -19, 102, 99, -109, -86};

    /* JADX INFO: renamed from: Z */
    public static final byte[] f32400Z = {69, -44, 11, 67, -15, 114, -19, -92, -62, 56, -26, 113, -3, -74, 58, -107, 80, 68, 75, -30, 116, 107, 30, 17, 90, -58, -76, -40, -91, -118, 112, -93, -88, -6, 5, -39, -105, 64, -55, -112, -104, -113, -36, 18, 49, 44, 71, 106, -103, -82, -56, 127, -7, 79, 93, -106, 111, -12, -77, 57, 33, -38, -100, -123, -98, 59, -16, -65, -17, 6, -18, -27, 95, 32, 16, -52, 60, 84, 74, 82, -108, 14, -64, 40, -10, 86, 96, -94, -29, 15, -20, -99, 36, -125, 126, -43, 124, -21, 24, -41, -51, -35, 120, -1, -37, -95, 9, -48, 118, -124, 117, -69, 29, 26, 47, -80, -2, -42, 52, 99, 53, -46, 42, 89, 109, 77, 119, -25, -114, 97, -49, -97, -50, 39, -11, -128, -122, -57, -90, -5, -8, -121, -85, 98, 63, -33, 72, 0, 20, -102, -67, 91, 4, -110, 2, 37, 101, 76, 83, 12, -14, 41, -81, 23, 108, 65, 48, -23, -109, 85, -9, -84, 104, 38, -60, 125, -54, 122, 62, -96, 55, 3, -63, 54, 105, 102, 8, 22, -89, -68, -59, -45, 34, -73, 19, 70, 50, -24, 87, -120, 43, -127, -78, 78, 100, 28, -86, -111, 88, 46, -101, 92, 27, 81, 115, 66, 35, 1, 110, -13, 13, -66, 61, 10, 45, 31, 103, 51, 25, 123, 94, -22, -34, -117, -53, -87, -116, -115, -83, 73, -126, -28, -70, -61, 21, -47, -32, -119, -4, -79, -71, -75, 7, 121, -72, -31};

    /* JADX INFO: renamed from: V1 */
    public static final byte[] f32397V1 = {-78, -74, 35, 17, -89, -120, -59, -90, 57, -113, -60, -24, 115, 34, 67, -61, -126, 39, -51, 24, 81, 98, 45, -9, 92, 14, 59, -3, -54, -101, 13, 15, 121, -116, 16, 76, 116, 28, 10, -114, 124, -108, 7, -57, 94, 20, -95, 33, 87, 80, 78, -87, -128, -39, -17, 100, 65, -49, 60, -18, 46, 19, 41, -70, 52, 90, -82, -118, 97, 51, 18, -71, 85, -88, 21, 5, -10, 3, 6, 73, -75, 37, 9, 22, 12, 42, 56, -4, 32, -12, -27, 127, -41, 49, 43, 102, 111, -1, 114, -122, -16, -93, 47, 120, 0, -68, -52, -30, -80, -15, 66, -76, 48, 95, 96, 4, -20, -91, -29, -117, -25, 29, -65, -124, 123, -26, -127, -8, -34, -40, -46, 23, -50, 75, 71, -42, 105, 108, 25, -103, -102, 1, -77, -123, -79, -7, 89, -62, 55, -23, -56, -96, -19, 79, -119, 104, 109, -43, 38, -111, -121, 88, -67, -55, -104, -36, 117, -64, 118, -11, 103, 107, 126, -21, 82, -53, -47, 91, -97, 11, -37, 64, -110, 26, -6, -84, -28, -31, 113, 31, 101, -115, -105, -98, -107, -112, 93, -73, -63, -81, 84, -5, 2, -32, 53, -69, 58, 77, -83, 44, 61, 86, 8, 27, 74, -109, 106, -85, -72, 122, -14, 125, -38, 63, -2, 62, -66, -22, -86, 68, -58, -48, 54, 72, 112, -106, 119, 36, 83, -33, -13, -125, 40, 50, 69, 30, -92, -45, -94, 70, 110, -100, -35, 99, -44, -99};

    public C7742n(int i11) {
        if (i11 != 128 && i11 != 256 && i11 != 512) {
            throw new IllegalArgumentException("unsupported block length: only 128/256/512 are allowed");
        }
        int i12 = i11 >>> 6;
        this.f32404d = i12;
        this.f32401a = new long[i12];
    }

    /* JADX INFO: renamed from: c */
    public static long m16376c(long j11) {
        long jM16378f = m16378f(j11);
        long jM16379g = m16379g(8, j11) ^ j11;
        long jM16379g2 = (jM16379g ^ m16379g(16, jM16379g)) ^ m16379g(48, j11);
        long j12 = (j11 ^ jM16379g2) ^ jM16378f;
        return ((m16379g(32, (((j12 & 4629771061636907072L) >>> 6) * 29) ^ (((4557430888798830399L & j12) << 2) ^ ((((-9187201950435737472L) & j12) >>> 6) * 29))) ^ jM16379g2) ^ m16379g(40, jM16378f)) ^ m16379g(48, jM16378f);
    }

    /* JADX INFO: renamed from: d */
    public static long m16377d(long j11) {
        long jM16379g = m16379g(8, j11) ^ j11;
        long jM16379g2 = (jM16379g ^ m16379g(32, jM16379g)) ^ m16379g(48, j11);
        long j12 = jM16379g2 ^ j11;
        long jM16379g3 = m16379g(48, j11);
        long jM16379g4 = m16379g(56, j11);
        long jM16378f = m16378f(j12 ^ jM16379g4) ^ m16379g(56, j12);
        long jM16378f2 = m16378f(m16379g(40, m16378f(jM16378f) ^ j11) ^ (m16379g(16, j12) ^ j11)) ^ (j12 ^ jM16379g3);
        return m16378f(m16379g(40, ((j11 ^ m16379g(32, j12)) ^ jM16379g4) ^ m16378f(((jM16379g3 ^ (m16379g(24, j11) ^ j12)) ^ jM16379g4) ^ m16378f(m16378f(jM16378f2) ^ m16379g(16, jM16379g2))))) ^ jM16379g2;
    }

    /* JADX INFO: renamed from: f */
    public static long m16378f(long j11) {
        return (((j11 & (-9187201950435737472L)) >>> 7) * 29) ^ ((9187201950435737471L & j11) << 1);
    }

    /* JADX INFO: renamed from: g */
    public static long m16379g(int i11, long j11) {
        return (j11 << (-i11)) | (j11 >>> i11);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0256  */
    /* JADX WARN: Code duplicated, block: B:102:0x027d  */
    /* JADX WARN: Code duplicated, block: B:107:0x029d A[LOOP:14: B:106:0x029b->B:107:0x029d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:109:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:115:0x0091 A[EDGE_INSN: B:115:0x0091->B:40:0x0091 BREAK  A[LOOP:0: B:37:0x0085->B:39:0x008a], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:0x00d1 A[EDGE_INSN: B:116:0x00d1->B:50:0x00d1 BREAK  A[LOOP:1: B:47:0x00c2->B:49:0x00c7], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:0x00ea A[EDGE_INSN: B:117:0x00ea->B:54:0x00ea BREAK  A[LOOP:2: B:51:0x00db->B:53:0x00e0], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x0103 A[EDGE_INSN: B:118:0x0103->B:58:0x0103 BREAK  A[LOOP:3: B:55:0x00f4->B:57:0x00f9], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:0x01e0 A[EDGE_INSN: B:119:0x01e0->B:90:0x01e0 BREAK  A[LOOP:4: B:59:0x0122->B:108:0x02a6], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:120:0x01e0 A[EDGE_INSN: B:120:0x01e0->B:90:0x01e0 BREAK  A[LOOP:4: B:59:0x0122->B:108:0x02a6], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:129:0x024e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x008a A[LOOP:0: B:37:0x0085->B:39:0x008a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:42:0x009b  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:45:0x00be  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c7 A[LOOP:1: B:47:0x00c2->B:49:0x00c7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:53:0x00e0 A[LOOP:2: B:51:0x00db->B:53:0x00e0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:57:0x00f9 A[LOOP:3: B:55:0x00f4->B:57:0x00f9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:61:0x0125 A[LOOP:5: B:60:0x0123->B:61:0x0125, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:64:0x0130 A[LOOP:6: B:63:0x012e->B:64:0x0130, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:67:0x0149 A[LOOP:7: B:66:0x0147->B:67:0x0149, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:70:0x0162 A[LOOP:8: B:69:0x0160->B:70:0x0162, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:74:0x017d  */
    /* JADX WARN: Code duplicated, block: B:76:0x0181  */
    /* JADX WARN: Code duplicated, block: B:78:0x0187 A[LOOP:9: B:77:0x0185->B:78:0x0187, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:81:0x0192 A[LOOP:10: B:80:0x0190->B:81:0x0192, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:84:0x01ad A[LOOP:11: B:83:0x01ab->B:84:0x01ad, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:87:0x01c6 A[LOOP:12: B:86:0x01c4->B:87:0x01c6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:93:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:95:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:97:0x01f8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:98:0x01fa  */
    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: a */
    public final void mo11668a(boolean z9, InterfaceC5238g interfaceC5238g) {
        int i11;
        long[][] jArr;
        long[] jArr2;
        long[] jArr3;
        long[] jArr4;
        long[] jArr5;
        long[] jArr6;
        int i12;
        int i13;
        long[] jArr7;
        int i14;
        long[] jArr8;
        int i15;
        long[] jArr9;
        int i16;
        long[] jArr10;
        long[] jArr11;
        long j11;
        int i17;
        int i18;
        int i19;
        int i21;
        int i22;
        int i23;
        long[] jArr12;
        long[] jArr13;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        if (!(interfaceC5238g instanceof C1388t0)) {
            throw new IllegalArgumentException("Invalid parameter passed to DSTU7624Engine init");
        }
        this.f32407s = z9;
        byte[] bArr = ((C1388t0) interfaceC5238g).f5653a;
        int length = bArr.length << 3;
        int i29 = this.f32404d;
        int i31 = i29 << 6;
        if (length != 128 && length != 256 && length != 512) {
            throw new IllegalArgumentException("unsupported key length: only 128/256/512 are allowed");
        }
        if (length != i31 && length != i31 * 2) {
            throw new IllegalArgumentException("Unsupported key length");
        }
        if (length == 128) {
            this.f32406f = 10;
            if (interfaceC5238g instanceof EnumC5244j) {
                throw new IllegalArgumentException("params should not be CryptoServicePurpose");
            }
        } else {
            if (length != 256) {
                if (length == 512) {
                    this.f32406f = 18;
                    if (interfaceC5238g instanceof EnumC5244j) {
                        throw new IllegalArgumentException("params should not be CryptoServicePurpose");
                    }
                }
                this.f32405e = length >>> 6;
                this.f32403c = new long[this.f32406f + 1][];
                i11 = 0;
                while (true) {
                    jArr = this.f32403c;
                    if (i11 < jArr.length) {
                        break;
                    }
                    jArr[i11] = new long[i29];
                    i11++;
                }
                jArr2 = new long[this.f32405e];
                this.f32402b = jArr2;
                if (bArr.length == (length >>> 3)) {
                    throw new IllegalArgumentException("Invalid key parameter passed to DSTU7624Engine init");
                }
                AbstractC1064d.m2626N(0, bArr, jArr2);
                jArr3 = new long[i29];
                jArr4 = this.f32402b;
                jArr5 = new long[i29];
                jArr6 = new long[i29];
                long[] jArr14 = new long[i29];
                this.f32401a = jArr14;
                long j12 = jArr14[0];
                i12 = this.f32405e;
                jArr14[0] = j12 + ((long) (i29 + i12 + 1));
                System.arraycopy(jArr4, 0, jArr5, 0, i29);
                if (i29 == i12) {
                    System.arraycopy(jArr4, 0, jArr6, 0, i29);
                } else {
                    System.arraycopy(jArr4, i29, jArr6, 0, i29);
                }
                i13 = 0;
                while (true) {
                    jArr7 = this.f32401a;
                    if (i13 < jArr7.length) {
                        break;
                    }
                    jArr7[i13] = jArr7[i13] + jArr5[i13];
                    i13++;
                }
                m16382i();
                m16381h();
                m16380e();
                i14 = 0;
                while (true) {
                    jArr8 = this.f32401a;
                    if (i14 < jArr8.length) {
                        break;
                    }
                    jArr8[i14] = jArr8[i14] ^ jArr6[i14];
                    i14++;
                }
                m16382i();
                m16381h();
                m16380e();
                i15 = 0;
                while (true) {
                    jArr9 = this.f32401a;
                    if (i15 < jArr9.length) {
                        break;
                    }
                    jArr9[i15] = jArr9[i15] + jArr5[i15];
                    i15++;
                }
                m16382i();
                m16381h();
                m16380e();
                System.arraycopy(this.f32401a, 0, jArr3, 0, i29);
                long[] jArr15 = this.f32402b;
                i16 = this.f32405e;
                jArr10 = new long[i16];
                jArr11 = new long[i29];
                System.arraycopy(jArr15, 0, jArr10, 0, i16);
                j11 = 281479271743489L;
                i17 = 0;
                while (true) {
                    for (i18 = 0; i18 < i29; i18++) {
                        jArr11[i18] = jArr3[i18] + j11;
                    }
                    for (i19 = 0; i19 < i29; i19++) {
                        this.f32401a[i19] = jArr10[i19] + jArr11[i19];
                    }
                    m16382i();
                    m16381h();
                    m16380e();
                    for (i21 = 0; i21 < i29; i21++) {
                        long[] jArr16 = this.f32401a;
                        jArr16[i21] = jArr16[i21] ^ jArr11[i21];
                    }
                    m16382i();
                    m16381h();
                    m16380e();
                    for (i22 = 0; i22 < i29; i22++) {
                        long[] jArr17 = this.f32401a;
                        jArr17[i22] = jArr17[i22] + jArr11[i22];
                    }
                    System.arraycopy(this.f32401a, 0, this.f32403c[i17], 0, i29);
                    if (this.f32406f != i17) {
                        break;
                    }
                    if (i29 != this.f32405e) {
                        i17 += 2;
                        j11 <<= 1;
                        for (i25 = 0; i25 < i29; i25++) {
                            jArr11[i25] = jArr3[i25] + j11;
                        }
                        for (i26 = 0; i26 < i29; i26++) {
                            this.f32401a[i26] = jArr10[i29 + i26] + jArr11[i26];
                        }
                        m16382i();
                        m16381h();
                        m16380e();
                        for (i27 = 0; i27 < i29; i27++) {
                            long[] jArr18 = this.f32401a;
                            jArr18[i27] = jArr18[i27] ^ jArr11[i27];
                        }
                        m16382i();
                        m16381h();
                        m16380e();
                        for (i28 = 0; i28 < i29; i28++) {
                            long[] jArr19 = this.f32401a;
                            jArr19[i28] = jArr19[i28] + jArr11[i28];
                        }
                        System.arraycopy(this.f32401a, 0, this.f32403c[i17], 0, i29);
                        if (this.f32406f == i17) {
                            break;
                        }
                    }
                    i17 += 2;
                    j11 <<= 1;
                    long j13 = jArr10[0];
                    for (i24 = 1; i24 < i16; i24++) {
                        jArr10[i24 - 1] = jArr10[i24];
                    }
                    jArr10[i16 - 1] = j13;
                }
                for (i23 = 1; i23 < this.f32406f; i23 += 2) {
                    long[][] jArr20 = this.f32403c;
                    jArr12 = jArr20[i23 - 1];
                    jArr13 = jArr20[i23];
                    if (i29 != 2) {
                        long j14 = jArr12[0];
                        long j15 = jArr12[1];
                        jArr13[0] = (j14 >>> 56) | (j15 << 8);
                        jArr13[1] = (j14 << 8) | (j15 >>> 56);
                    } else if (i29 != 4) {
                        long j16 = jArr12[0];
                        long j17 = jArr12[1];
                        long j18 = jArr12[2];
                        long j19 = jArr12[3];
                        jArr13[0] = (j17 >>> 24) | (j18 << 40);
                        jArr13[1] = (j18 >>> 24) | (j19 << 40);
                        jArr13[2] = (j19 >>> 24) | (j16 << 40);
                        jArr13[3] = (j16 >>> 24) | (j17 << 40);
                    } else {
                        if (i29 == 8) {
                            throw new IllegalStateException("unsupported block length: only 128/256/512 are allowed");
                        }
                        long j21 = jArr12[0];
                        long j22 = jArr12[1];
                        long j23 = jArr12[2];
                        long j24 = jArr12[3];
                        long j25 = jArr12[4];
                        long j26 = jArr12[5];
                        long j27 = jArr12[6];
                        long j28 = jArr12[7];
                        jArr13[0] = (j23 >>> 24) | (j24 << 40);
                        jArr13[1] = (j24 >>> 24) | (j25 << 40);
                        jArr13[2] = (j25 >>> 24) | (j26 << 40);
                        jArr13[3] = (j26 >>> 24) | (j27 << 40);
                        jArr13[4] = (j27 >>> 24) | (j28 << 40);
                        jArr13[5] = (j28 >>> 24) | (j21 << 40);
                        jArr13[6] = (j21 >>> 24) | (j22 << 40);
                        jArr13[7] = (j22 >>> 24) | (j23 << 40);
                    }
                }
            }
            this.f32406f = 14;
            if (interfaceC5238g instanceof EnumC5244j) {
                throw new IllegalArgumentException("params should not be CryptoServicePurpose");
            }
        }
        ((C5248l) AbstractC5254o.f24436e.get()).getClass();
        this.f32405e = length >>> 6;
        this.f32403c = new long[this.f32406f + 1][];
        i11 = 0;
        while (true) {
            jArr = this.f32403c;
            if (i11 < jArr.length) {
                break;
                break;
            } else {
                jArr[i11] = new long[i29];
                i11++;
            }
        }
        jArr2 = new long[this.f32405e];
        this.f32402b = jArr2;
        if (bArr.length == (length >>> 3)) {
            throw new IllegalArgumentException("Invalid key parameter passed to DSTU7624Engine init");
        }
        AbstractC1064d.m2626N(0, bArr, jArr2);
        jArr3 = new long[i29];
        jArr4 = this.f32402b;
        jArr5 = new long[i29];
        jArr6 = new long[i29];
        long[] jArr110 = new long[i29];
        this.f32401a = jArr110;
        long j110 = jArr110[0];
        i12 = this.f32405e;
        jArr110[0] = j110 + ((long) (i29 + i12 + 1));
        System.arraycopy(jArr4, 0, jArr5, 0, i29);
        if (i29 == i12) {
            System.arraycopy(jArr4, 0, jArr6, 0, i29);
        } else {
            System.arraycopy(jArr4, i29, jArr6, 0, i29);
        }
        i13 = 0;
        while (true) {
            jArr7 = this.f32401a;
            if (i13 < jArr7.length) {
                break;
                break;
            } else {
                jArr7[i13] = jArr7[i13] + jArr5[i13];
                i13++;
            }
        }
        m16382i();
        m16381h();
        m16380e();
        i14 = 0;
        while (true) {
            jArr8 = this.f32401a;
            if (i14 < jArr8.length) {
                break;
                break;
            } else {
                jArr8[i14] = jArr8[i14] ^ jArr6[i14];
                i14++;
            }
        }
        m16382i();
        m16381h();
        m16380e();
        i15 = 0;
        while (true) {
            jArr9 = this.f32401a;
            if (i15 < jArr9.length) {
                break;
                break;
            } else {
                jArr9[i15] = jArr9[i15] + jArr5[i15];
                i15++;
            }
        }
        m16382i();
        m16381h();
        m16380e();
        System.arraycopy(this.f32401a, 0, jArr3, 0, i29);
        long[] jArr111 = this.f32402b;
        i16 = this.f32405e;
        jArr10 = new long[i16];
        jArr11 = new long[i29];
        System.arraycopy(jArr111, 0, jArr10, 0, i16);
        j11 = 281479271743489L;
        i17 = 0;
        while (true) {
            while (i18 < i29) {
                jArr11[i18] = jArr3[i18] + j11;
            }
            while (i19 < i29) {
                this.f32401a[i19] = jArr10[i19] + jArr11[i19];
            }
            m16382i();
            m16381h();
            m16380e();
            while (i21 < i29) {
                long[] jArr112 = this.f32401a;
                jArr112[i21] = jArr112[i21] ^ jArr11[i21];
            }
            m16382i();
            m16381h();
            m16380e();
            while (i22 < i29) {
                long[] jArr113 = this.f32401a;
                jArr113[i22] = jArr113[i22] + jArr11[i22];
            }
            System.arraycopy(this.f32401a, 0, this.f32403c[i17], 0, i29);
            if (this.f32406f != i17) {
                break;
                break;
            }
            if (i29 != this.f32405e) {
                i17 += 2;
                j11 <<= 1;
                while (i25 < i29) {
                    jArr11[i25] = jArr3[i25] + j11;
                }
                while (i26 < i29) {
                    this.f32401a[i26] = jArr10[i29 + i26] + jArr11[i26];
                }
                m16382i();
                m16381h();
                m16380e();
                while (i27 < i29) {
                    long[] jArr114 = this.f32401a;
                    jArr114[i27] = jArr114[i27] ^ jArr11[i27];
                }
                m16382i();
                m16381h();
                m16380e();
                while (i28 < i29) {
                    long[] jArr115 = this.f32401a;
                    jArr115[i28] = jArr115[i28] + jArr11[i28];
                }
                System.arraycopy(this.f32401a, 0, this.f32403c[i17], 0, i29);
                if (this.f32406f == i17) {
                    break;
                    break;
                }
            }
            i17 += 2;
            j11 <<= 1;
            long j111 = jArr10[0];
            while (i24 < i16) {
                jArr10[i24 - 1] = jArr10[i24];
            }
            jArr10[i16 - 1] = j111;
        }
        while (i23 < this.f32406f) {
            long[][] jArr21 = this.f32403c;
            jArr12 = jArr21[i23 - 1];
            jArr13 = jArr21[i23];
            if (i29 != 2) {
                long j112 = jArr12[0];
                long j113 = jArr12[1];
                jArr13[0] = (j112 >>> 56) | (j113 << 8);
                jArr13[1] = (j112 << 8) | (j113 >>> 56);
            } else if (i29 != 4) {
                long j114 = jArr12[0];
                long j115 = jArr12[1];
                long j116 = jArr12[2];
                long j117 = jArr12[3];
                jArr13[0] = (j115 >>> 24) | (j116 << 40);
                jArr13[1] = (j116 >>> 24) | (j117 << 40);
                jArr13[2] = (j117 >>> 24) | (j114 << 40);
                jArr13[3] = (j114 >>> 24) | (j115 << 40);
            } else {
                if (i29 == 8) {
                    throw new IllegalStateException("unsupported block length: only 128/256/512 are allowed");
                }
                long j29 = jArr12[0];
                long j210 = jArr12[1];
                long j211 = jArr12[2];
                long j212 = jArr12[3];
                long j213 = jArr12[4];
                long j214 = jArr12[5];
                long j215 = jArr12[6];
                long j216 = jArr12[7];
                jArr13[0] = (j211 >>> 24) | (j212 << 40);
                jArr13[1] = (j212 >>> 24) | (j213 << 40);
                jArr13[2] = (j213 >>> 24) | (j214 << 40);
                jArr13[3] = (j214 >>> 24) | (j215 << 40);
                jArr13[4] = (j215 >>> 24) | (j216 << 40);
                jArr13[5] = (j216 >>> 24) | (j29 << 40);
                jArr13[6] = (j29 >>> 24) | (j210 << 40);
                jArr13[7] = (j210 >>> 24) | (j211 << 40);
            }
        }
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: b */
    public final String mo11669b() {
        return "DSTU7624";
    }

    /* JADX INFO: renamed from: e */
    public final void m16380e() {
        for (int i11 = 0; i11 < this.f32404d; i11++) {
            long[] jArr = this.f32401a;
            jArr[i11] = m16376c(jArr[i11]);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m16381h() {
        int i11 = this.f32404d;
        if (i11 == 2) {
            long[] jArr = this.f32401a;
            long j11 = jArr[0];
            long j12 = jArr[1];
            long j13 = (-4294967296L) & (j11 ^ j12);
            jArr[0] = j11 ^ j13;
            jArr[1] = j13 ^ j12;
            return;
        }
        if (i11 == 4) {
            long[] jArr2 = this.f32401a;
            long j14 = jArr2[0];
            long j15 = jArr2[1];
            long j16 = jArr2[2];
            long j17 = jArr2[3];
            long j18 = (j14 ^ j16) & (-4294967296L);
            long j19 = j14 ^ j18;
            long j21 = j16 ^ j18;
            long j22 = (j15 ^ j17) & 281474976645120L;
            long j23 = j15 ^ j22;
            long j24 = j17 ^ j22;
            long j25 = (j19 ^ j23) & (-281470681808896L);
            long j26 = (j21 ^ j24) & (-281470681808896L);
            jArr2[0] = j19 ^ j25;
            jArr2[1] = j23 ^ j25;
            jArr2[2] = j21 ^ j26;
            jArr2[3] = j24 ^ j26;
            return;
        }
        if (i11 != 8) {
            throw new IllegalStateException("unsupported block length: only 128/256/512 are allowed");
        }
        long[] jArr3 = this.f32401a;
        long j27 = jArr3[0];
        long j28 = jArr3[1];
        long j29 = jArr3[2];
        long j31 = jArr3[3];
        long j32 = jArr3[4];
        long j33 = jArr3[5];
        long j34 = jArr3[6];
        long j35 = jArr3[7];
        long j36 = (j27 ^ j32) & (-4294967296L);
        long j37 = j27 ^ j36;
        long j38 = j32 ^ j36;
        long j39 = (j28 ^ j33) & 72057594021150720L;
        long j41 = j28 ^ j39;
        long j42 = j33 ^ j39;
        long j43 = (j29 ^ j34) & 281474976645120L;
        long j44 = j29 ^ j43;
        long j45 = j34 ^ j43;
        long j46 = (j31 ^ j35) & 1099511627520L;
        long j47 = j31 ^ j46;
        long j48 = j35 ^ j46;
        long j49 = (j37 ^ j44) & (-281470681808896L);
        long j51 = j37 ^ j49;
        long j52 = j44 ^ j49;
        long j53 = (j41 ^ j47) & 72056494543077120L;
        long j54 = j41 ^ j53;
        long j55 = j47 ^ j53;
        long j56 = (j38 ^ j45) & (-281470681808896L);
        long j57 = j38 ^ j56;
        long j58 = j45 ^ j56;
        long j59 = (j42 ^ j48) & 72056494543077120L;
        long j60 = j42 ^ j59;
        long j61 = j48 ^ j59;
        long j62 = (j51 ^ j54) & (-71777214294589696L);
        long j63 = j51 ^ j62;
        long j64 = j54 ^ j62;
        long j65 = (j52 ^ j55) & (-71777214294589696L);
        long j66 = j52 ^ j65;
        long j67 = j55 ^ j65;
        long j68 = (j57 ^ j60) & (-71777214294589696L);
        long j69 = j57 ^ j68;
        long j70 = j60 ^ j68;
        long j71 = (j58 ^ j61) & (-71777214294589696L);
        jArr3[0] = j63;
        jArr3[1] = j64;
        jArr3[2] = j66;
        jArr3[3] = j67;
        jArr3[4] = j69;
        jArr3[5] = j70;
        jArr3[6] = j58 ^ j71;
        jArr3[7] = j61 ^ j71;
    }

    /* JADX INFO: renamed from: i */
    public final void m16382i() {
        for (int i11 = 0; i11 < this.f32404d; i11++) {
            long[] jArr = this.f32401a;
            long j11 = jArr[i11];
            int i12 = (int) j11;
            int i13 = (int) (j11 >>> 32);
            int i14 = i12 & ScoverState.TYPE_NFC_SMART_COVER;
            byte[] bArr = f32393H;
            byte b9 = bArr[i14];
            int i15 = (i12 >>> 8) & ScoverState.TYPE_NFC_SMART_COVER;
            byte[] bArr2 = f32394L;
            byte b11 = bArr2[i15];
            int i16 = (i12 >>> 16) & ScoverState.TYPE_NFC_SMART_COVER;
            byte[] bArr3 = f32395M;
            byte b12 = bArr3[i16];
            byte[] bArr4 = f32396Q;
            int i17 = (b9 & 255) | ((b11 & 255) << 8) | ((b12 & 255) << 16) | (bArr4[i12 >>> 24] << 24);
            byte b13 = bArr[i13 & ScoverState.TYPE_NFC_SMART_COVER];
            byte b14 = bArr2[(i13 >>> 8) & ScoverState.TYPE_NFC_SMART_COVER];
            byte b15 = bArr3[(i13 >>> 16) & ScoverState.TYPE_NFC_SMART_COVER];
            jArr[i11] = (((long) i17) & SeslTokenColorPrimitives.basic_token_gray_white) | (((long) ((bArr4[i13 >>> 24] << 24) | (((b13 & 255) | ((b14 & 255) << 8)) | ((b15 & 255) << 16)))) << 32);
        }
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: p */
    public final int mo11673p() {
        return this.f32404d << 3;
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: q */
    public final int mo11674q(byte[] bArr, byte[] bArr2, int i11, int i12) {
        int i13;
        if (this.f32402b == null) {
            throw new IllegalStateException("DSTU7624Engine not initialised");
        }
        int i14 = this.f32404d;
        int i15 = i14 << 3;
        if (i11 + i15 > bArr.length) {
            throw new C5258q("Input buffer too short");
        }
        if (i12 + i15 > bArr2.length) {
            throw new C5231c0("Output buffer too short");
        }
        int i16 = 2;
        int i17 = 8;
        int i18 = 1;
        int i19 = 0;
        if (!this.f32407s) {
            char c11 = 1;
            byte[] bArr3 = f32397V1;
            byte[] bArr4 = f32400Z;
            byte[] bArr5 = f32399Y;
            byte[] bArr6 = f32398X;
            if (i14 != 2) {
                AbstractC1064d.m2626N(i11, bArr, this.f32401a);
                long[] jArr = this.f32403c[this.f32406f];
                for (int i21 = 0; i21 < i14; i21++) {
                    long[] jArr2 = this.f32401a;
                    jArr2[i21] = jArr2[i21] - jArr[i21];
                }
                int i22 = this.f32406f;
                while (true) {
                    for (int i23 = 0; i23 < i14; i23++) {
                        long[] jArr3 = this.f32401a;
                        jArr3[i23] = m16377d(jArr3[i23]);
                    }
                    if (i14 == i16) {
                        long[] jArr4 = this.f32401a;
                        long j11 = jArr4[0];
                        long j12 = jArr4[c11];
                        long j13 = (j11 ^ j12) & (-4294967296L);
                        jArr4[0] = j11 ^ j13;
                        jArr4[c11] = j12 ^ j13;
                    } else if (i14 == 4) {
                        long[] jArr5 = this.f32401a;
                        long j14 = jArr5[0];
                        long j15 = jArr5[c11];
                        long j16 = jArr5[i16];
                        long j17 = jArr5[3];
                        long j18 = (j14 ^ j15) & (-281470681808896L);
                        long j19 = j14 ^ j18;
                        long j21 = j15 ^ j18;
                        long j22 = (j16 ^ j17) & (-281470681808896L);
                        long j23 = j16 ^ j22;
                        long j24 = j17 ^ j22;
                        long j25 = (j19 ^ j23) & (-4294967296L);
                        long j26 = (j21 ^ j24) & 281474976645120L;
                        jArr5[0] = j19 ^ j25;
                        jArr5[c11] = j21 ^ j26;
                        jArr5[i16] = j23 ^ j25;
                        jArr5[3] = j24 ^ j26;
                    } else {
                        if (i14 != i17) {
                            throw new IllegalStateException("unsupported block length: only 128/256/512 are allowed");
                        }
                        long[] jArr6 = this.f32401a;
                        long j27 = jArr6[0];
                        long j28 = jArr6[c11];
                        long j29 = jArr6[i16];
                        long j31 = jArr6[3];
                        long j32 = jArr6[4];
                        long j33 = jArr6[5];
                        long j34 = jArr6[6];
                        long j35 = jArr6[7];
                        long j36 = (j27 ^ j28) & (-71777214294589696L);
                        long j37 = j27 ^ j36;
                        long j38 = j28 ^ j36;
                        long j39 = (j29 ^ j31) & (-71777214294589696L);
                        long j41 = j29 ^ j39;
                        long j42 = j31 ^ j39;
                        long j43 = (j32 ^ j33) & (-71777214294589696L);
                        long j44 = j32 ^ j43;
                        long j45 = j33 ^ j43;
                        long j46 = (j34 ^ j35) & (-71777214294589696L);
                        long j47 = j34 ^ j46;
                        long j48 = j35 ^ j46;
                        long j49 = (j37 ^ j41) & (-281470681808896L);
                        long j51 = j37 ^ j49;
                        long j52 = j41 ^ j49;
                        long j53 = (j38 ^ j42) & 72056494543077120L;
                        long j54 = j38 ^ j53;
                        long j55 = j42 ^ j53;
                        long j56 = (j44 ^ j47) & (-281470681808896L);
                        long j57 = j44 ^ j56;
                        long j58 = j47 ^ j56;
                        long j59 = (j45 ^ j48) & 72056494543077120L;
                        long j60 = j45 ^ j59;
                        long j61 = j48 ^ j59;
                        long j62 = (j51 ^ j57) & (-4294967296L);
                        long j63 = j51 ^ j62;
                        long j64 = j57 ^ j62;
                        long j65 = (j54 ^ j60) & 72057594021150720L;
                        long j66 = (j52 ^ j58) & 281474976645120L;
                        long j67 = j52 ^ j66;
                        long j68 = j58 ^ j66;
                        long j69 = (j55 ^ j61) & 1099511627520L;
                        jArr6[0] = j63;
                        jArr6[c11] = j54 ^ j65;
                        jArr6[i16] = j67;
                        jArr6[3] = j55 ^ j69;
                        jArr6[4] = j64;
                        jArr6[5] = j60 ^ j65;
                        jArr6[6] = j68;
                        jArr6[7] = j61 ^ j69;
                    }
                    int i24 = 0;
                    while (i24 < i14) {
                        long[] jArr7 = this.f32401a;
                        int i25 = i17;
                        long j70 = jArr7[i24];
                        int i26 = (int) j70;
                        int i27 = (int) (j70 >>> 32);
                        char c12 = c11;
                        int i28 = i22;
                        int i29 = ((bArr4[(i26 >>> 16) & ScoverState.TYPE_NFC_SMART_COVER] & 255) << 16) | (bArr6[i26 & ScoverState.TYPE_NFC_SMART_COVER] & 255) | ((bArr5[(i26 >>> 8) & ScoverState.TYPE_NFC_SMART_COVER] & 255) << 8) | (bArr3[i26 >>> 24] << 24);
                        jArr7[i24] = (((long) ((bArr3[i27 >>> 24] << 24) | (((bArr6[i27 & ScoverState.TYPE_NFC_SMART_COVER] & 255) | ((bArr5[(i27 >>> 8) & ScoverState.TYPE_NFC_SMART_COVER] & 255) << 8)) | ((bArr4[(i27 >>> 16) & ScoverState.TYPE_NFC_SMART_COVER] & 255) << 16)))) << 32) | (((long) i29) & SeslTokenColorPrimitives.basic_token_gray_white);
                        i24++;
                        i22 = i28;
                        i17 = i25;
                        c11 = c12;
                    }
                    int i31 = i17;
                    char c13 = c11;
                    i22--;
                    if (i22 == 0) {
                        long[] jArr8 = this.f32403c[0];
                        for (int i32 = 0; i32 < i14; i32++) {
                            long[] jArr9 = this.f32401a;
                            jArr9[i32] = jArr9[i32] - jArr8[i32];
                        }
                        AbstractC1064d.m2630R(i12, bArr2, this.f32401a);
                        return i15;
                    }
                    long[] jArr10 = this.f32403c[i22];
                    for (int i33 = 0; i33 < i14; i33++) {
                        long[] jArr11 = this.f32401a;
                        jArr11[i33] = jArr11[i33] ^ jArr10[i33];
                    }
                    i17 = i31;
                    c11 = c13;
                    i16 = 2;
                }
            } else {
                long jM2625M = AbstractC1064d.m2625M(i11, bArr);
                long jM2625M2 = AbstractC1064d.m2625M(i11 + 8, bArr);
                long[][] jArr12 = this.f32403c;
                int i34 = this.f32406f;
                long[] jArr13 = jArr12[i34];
                long j71 = jM2625M - jArr13[0];
                long j72 = jM2625M2 - jArr13[1];
                while (true) {
                    long jM16377d = m16377d(j71);
                    long jM16377d2 = m16377d(j72);
                    int i35 = (int) jM16377d;
                    int i36 = (int) (jM16377d >>> 32);
                    int i37 = (int) jM16377d2;
                    int i38 = (int) (jM16377d2 >>> 32);
                    int i39 = (bArr3[i35 >>> 24] << 24) | (bArr6[i35 & ScoverState.TYPE_NFC_SMART_COVER] & 255) | ((bArr5[(i35 >>> 8) & ScoverState.TYPE_NFC_SMART_COVER] & 255) << 8) | ((bArr4[(i35 >>> 16) & ScoverState.TYPE_NFC_SMART_COVER] & 255) << 16);
                    int i41 = (bArr3[i38 >>> 24] << 24) | (bArr6[i38 & ScoverState.TYPE_NFC_SMART_COVER] & 255) | ((bArr5[(i38 >>> 8) & ScoverState.TYPE_NFC_SMART_COVER] & 255) << 8) | ((bArr4[(i38 >>> 16) & ScoverState.TYPE_NFC_SMART_COVER] & 255) << 16);
                    long j73 = ((long) i39) & SeslTokenColorPrimitives.basic_token_gray_white;
                    int i42 = i15;
                    byte[] bArr7 = bArr3;
                    long j74 = (((long) i41) << 32) | j73;
                    long j75 = (((long) ((bArr7[i37 >>> 24] << 24) | (bArr6[i37 & ScoverState.TYPE_NFC_SMART_COVER] & 255) | ((bArr5[(i37 >>> 8) & ScoverState.TYPE_NFC_SMART_COVER] & 255) << 8) | ((bArr4[(i37 >>> 16) & ScoverState.TYPE_NFC_SMART_COVER] & 255) << 16))) & SeslTokenColorPrimitives.basic_token_gray_white) | (((long) ((bArr7[i36 >>> 24] << 24) | (((bArr6[i36 & ScoverState.TYPE_NFC_SMART_COVER] & 255) | ((bArr5[(i36 >>> 8) & ScoverState.TYPE_NFC_SMART_COVER] & 255) << 8)) | ((bArr4[(i36 >>> 16) & ScoverState.TYPE_NFC_SMART_COVER] & 255) << 16)))) << 32);
                    i34--;
                    if (i34 == 0) {
                        long[] jArr14 = this.f32403c[0];
                        long j76 = j74 - jArr14[0];
                        long j77 = j75 - jArr14[1];
                        AbstractC1064d.m2631S(j76, i12, bArr2);
                        AbstractC1064d.m2631S(j77, i12 + 8, bArr2);
                        return i42;
                    }
                    long[] jArr15 = this.f32403c[i34];
                    long j78 = j74 ^ jArr15[0];
                    j72 = jArr15[1] ^ j75;
                    j71 = j78;
                    bArr3 = bArr7;
                    i15 = i42;
                }
            }
        } else {
            if (i14 != 2) {
                AbstractC1064d.m2626N(i11, bArr, this.f32401a);
                long[] jArr16 = this.f32403c[0];
                for (int i43 = 0; i43 < i14; i43++) {
                    long[] jArr17 = this.f32401a;
                    jArr17[i43] = jArr17[i43] + jArr16[i43];
                }
                int i44 = 0;
                while (true) {
                    m16382i();
                    m16381h();
                    m16380e();
                    i44++;
                    i13 = this.f32406f;
                    if (i44 == i13) {
                        break;
                    }
                    long[] jArr18 = this.f32403c[i44];
                    for (int i45 = 0; i45 < i14; i45++) {
                        long[] jArr19 = this.f32401a;
                        jArr19[i45] = jArr19[i45] ^ jArr18[i45];
                    }
                }
                long[] jArr20 = this.f32403c[i13];
                while (i19 < i14) {
                    long[] jArr21 = this.f32401a;
                    jArr21[i19] = jArr21[i19] + jArr20[i19];
                    i19++;
                }
                AbstractC1064d.m2630R(i12, bArr2, this.f32401a);
                return i15;
            }
            long jM2625M3 = AbstractC1064d.m2625M(i11, bArr);
            long jM2625M4 = AbstractC1064d.m2625M(i11 + 8, bArr);
            long[] jArr22 = this.f32403c[0];
            long j79 = jM2625M3 + jArr22[0];
            long j80 = jM2625M4 + jArr22[1];
            int i46 = 0;
            long j81 = j79;
            long j82 = j80;
            char c14 = ' ';
            while (true) {
                int i47 = (int) j81;
                int i48 = (int) (j81 >>> c14);
                int i49 = (int) j82;
                int i51 = (int) (j82 >>> c14);
                int i52 = i47 & ScoverState.TYPE_NFC_SMART_COVER;
                byte[] bArr8 = f32393H;
                byte b9 = bArr8[i52];
                int i53 = (i47 >>> 8) & ScoverState.TYPE_NFC_SMART_COVER;
                byte[] bArr9 = f32394L;
                byte b11 = bArr9[i53];
                char c15 = c14;
                int i54 = (i47 >>> 16) & ScoverState.TYPE_NFC_SMART_COVER;
                byte[] bArr10 = f32395M;
                byte b12 = bArr10[i54];
                byte[] bArr11 = f32396Q;
                int i55 = i18;
                int i56 = i19;
                long j83 = (((long) ((bArr11[i47 >>> 24] << 24) | ((b12 & 255) << 16) | (b9 & 255) | ((b11 & 255) << 8))) & SeslTokenColorPrimitives.basic_token_gray_white) | (((long) ((((bArr8[i51 & ScoverState.TYPE_NFC_SMART_COVER] & 255) | ((bArr9[(i51 >>> 8) & ScoverState.TYPE_NFC_SMART_COVER] & 255) << 8)) | ((bArr10[(i51 >>> 16) & ScoverState.TYPE_NFC_SMART_COVER] & 255) << 16)) | (bArr11[i51 >>> 24] << 24))) << c15);
                long j84 = (((long) ((bArr8[i49 & ScoverState.TYPE_NFC_SMART_COVER] & 255) | ((bArr9[(i49 >>> 8) & ScoverState.TYPE_NFC_SMART_COVER] & 255) << 8) | ((bArr10[(i49 >>> 16) & ScoverState.TYPE_NFC_SMART_COVER] & 255) << 16) | (bArr11[i49 >>> 24] << 24))) & SeslTokenColorPrimitives.basic_token_gray_white) | (((long) ((bArr11[i48 >>> 24] << 24) | (((bArr8[i48 & ScoverState.TYPE_NFC_SMART_COVER] & 255) | ((bArr9[(i48 >>> 8) & ScoverState.TYPE_NFC_SMART_COVER] & 255) << 8)) | ((bArr10[(i48 >>> 16) & ScoverState.TYPE_NFC_SMART_COVER] & 255) << 16)))) << c15);
                long jM16376c = m16376c(j83);
                long jM16376c2 = m16376c(j84);
                i46 += i55;
                int i57 = this.f32406f;
                if (i46 == i57) {
                    long[] jArr23 = this.f32403c[i57];
                    long j85 = jM16376c + jArr23[i56];
                    long j86 = jM16376c2 + jArr23[i55];
                    AbstractC1064d.m2631S(j85, i12, bArr2);
                    AbstractC1064d.m2631S(j86, i12 + 8, bArr2);
                    return i15;
                }
                long[] jArr24 = this.f32403c[i46];
                long j87 = jM16376c ^ jArr24[i56];
                j82 = jM16376c2 ^ jArr24[i55];
                j81 = j87;
                i18 = i55;
                c14 = c15;
                i19 = i56;
            }
        }
    }

    @Override // h00.InterfaceC5232d
    public final void reset() {
        Arrays.fill(this.f32401a, 0L);
    }
}
