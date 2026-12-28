package p299m1;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.OCDHelperConstant;
import com.samsung.android.sdk.cover.ScoverState;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import p312n1.AbstractC7440c;
import p312n1.AbstractC7446i;
import p312n1.AbstractC7448k;
import p312n1.C7442e;
import p312n1.C7445h;
import p522w9.AbstractC11286re;
import p600z.C12949p;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: m1.p */
/* JADX INFO: loaded from: classes.dex */
public final class C7064p {

    /* JADX INFO: renamed from: b */
    public static final long f30205b = AbstractC7044d0.m15264c(SeslTokenColorPrimitives.basic_token_gray_black);

    /* JADX INFO: renamed from: c */
    public static final long f30206c;

    /* JADX INFO: renamed from: d */
    public static final long f30207d;

    /* JADX INFO: renamed from: e */
    public static final long f30208e;

    /* JADX INFO: renamed from: f */
    public static final long f30209f;

    /* JADX INFO: renamed from: g */
    public static final long f30210g;

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ int f30211h = 0;

    /* JADX INFO: renamed from: a */
    public final long f30212a;

    static {
        AbstractC7044d0.m15264c(4282664004L);
        f30206c = AbstractC7044d0.m15264c(4287137928L);
        AbstractC7044d0.m15264c(4291611852L);
        AbstractC7044d0.m15264c(SeslTokenColorPrimitives.basic_token_gray_white);
        f30207d = AbstractC7044d0.m15264c(4294901760L);
        AbstractC7044d0.m15264c(4278255360L);
        f30208e = AbstractC7044d0.m15264c(4278190335L);
        AbstractC7044d0.m15264c(4294967040L);
        AbstractC7044d0.m15264c(4278255615L);
        AbstractC7044d0.m15264c(4294902015L);
        f30209f = AbstractC7044d0.m15263b(0);
        f30210g = AbstractC7044d0.m15262a(0.0f, 0.0f, 0.0f, 0.0f, C7442e.f31160s);
    }

    public /* synthetic */ C7064p(long j11) {
        this.f30212a = j11;
    }

    /* JADX INFO: renamed from: a */
    public static final long m15305a(long j11, AbstractC7440c abstractC7440c) {
        C7445h c7445hM15981e;
        AbstractC7440c abstractC7440cM15310f = m15310f(j11);
        int i11 = abstractC7440cM15310f.f31140c;
        int i12 = abstractC7440c.f31140c;
        if ((i11 | i12) < 0) {
            c7445hM15981e = AbstractC7448k.m15981e(abstractC7440cM15310f, abstractC7440c);
        } else {
            C12949p c12949p = AbstractC7446i.f31170a;
            int i13 = i11 | (i12 << 6);
            Object objM22453d = c12949p.m22453d(i13);
            if (objM22453d == null) {
                objM22453d = AbstractC7448k.m15981e(abstractC7440cM15310f, abstractC7440c);
                c12949p.m22456g(i13, objM22453d);
            }
            c7445hM15981e = (C7445h) objM22453d;
        }
        return c7445hM15981e.mo15976a(j11);
    }

    /* JADX INFO: renamed from: b */
    public static long m15306b(long j11, float f11) {
        return AbstractC7044d0.m15262a(m15312h(j11), m15311g(j11), m15309e(j11), f11, m15310f(j11));
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m15307c(long j11, long j12) {
        return j11 == j12;
    }

    /* JADX INFO: renamed from: d */
    public static final float m15308d(long j11) {
        float fM20548a;
        float f11;
        if ((63 & j11) == 0) {
            fM20548a = (float) AbstractC11286re.m20548a((j11 >>> 56) & 255);
            f11 = 255.0f;
        } else {
            fM20548a = (float) AbstractC11286re.m20548a((j11 >>> 6) & 1023);
            f11 = 1023.0f;
        }
        return fM20548a / f11;
    }

    /* JADX INFO: renamed from: e */
    public static final float m15309e(long j11) {
        int i11;
        int i12;
        int i13;
        if ((63 & j11) == 0) {
            return ((float) AbstractC11286re.m20548a((j11 >>> 32) & 255)) / 255.0f;
        }
        short s5 = (short) ((j11 >>> 16) & 65535);
        int i14 = Short.MIN_VALUE & s5;
        int i15 = ((65535 & s5) >>> 10) & 31;
        int i16 = s5 & 1023;
        if (i15 != 0) {
            int i17 = i16 << 13;
            if (i15 == 31) {
                i11 = ScoverState.TYPE_NFC_SMART_COVER;
                if (i17 != 0) {
                    i17 |= OCDHelperConstant.TEMP_TO_CHECK_OBJECT_CAPTURE;
                }
            } else {
                i11 = i15 + 112;
            }
            int i18 = i11;
            i12 = i17;
            i13 = i18;
        } else {
            if (i16 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i16 + 1056964608) - AbstractC7068t.f30217a;
                return i14 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i13 = 0;
            i12 = 0;
        }
        return Float.intBitsToFloat((i13 << 23) | (i14 << 16) | i12);
    }

    /* JADX INFO: renamed from: f */
    public static final AbstractC7440c m15310f(long j11) {
        float[] fArr = C7442e.f31142a;
        return C7442e.f31162u[(int) (j11 & 63)];
    }

    /* JADX INFO: renamed from: g */
    public static final float m15311g(long j11) {
        int i11;
        int i12;
        int i13;
        if ((63 & j11) == 0) {
            return ((float) AbstractC11286re.m20548a((j11 >>> 40) & 255)) / 255.0f;
        }
        short s5 = (short) ((j11 >>> 32) & 65535);
        int i14 = Short.MIN_VALUE & s5;
        int i15 = ((65535 & s5) >>> 10) & 31;
        int i16 = s5 & 1023;
        if (i15 != 0) {
            int i17 = i16 << 13;
            if (i15 == 31) {
                i11 = ScoverState.TYPE_NFC_SMART_COVER;
                if (i17 != 0) {
                    i17 |= OCDHelperConstant.TEMP_TO_CHECK_OBJECT_CAPTURE;
                }
            } else {
                i11 = i15 + 112;
            }
            int i18 = i11;
            i12 = i17;
            i13 = i18;
        } else {
            if (i16 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i16 + 1056964608) - AbstractC7068t.f30217a;
                return i14 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i13 = 0;
            i12 = 0;
        }
        return Float.intBitsToFloat((i13 << 23) | (i14 << 16) | i12);
    }

    /* JADX INFO: renamed from: h */
    public static final float m15312h(long j11) {
        int i11;
        int i12;
        int i13;
        if ((63 & j11) == 0) {
            return ((float) AbstractC11286re.m20548a((j11 >>> 48) & 255)) / 255.0f;
        }
        short s5 = (short) ((j11 >>> 48) & 65535);
        int i14 = Short.MIN_VALUE & s5;
        int i15 = ((65535 & s5) >>> 10) & 31;
        int i16 = s5 & 1023;
        if (i15 != 0) {
            int i17 = i16 << 13;
            if (i15 == 31) {
                i11 = ScoverState.TYPE_NFC_SMART_COVER;
                if (i17 != 0) {
                    i17 |= OCDHelperConstant.TEMP_TO_CHECK_OBJECT_CAPTURE;
                }
            } else {
                i11 = i15 + 112;
            }
            int i18 = i11;
            i12 = i17;
            i13 = i18;
        } else {
            if (i16 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i16 + 1056964608) - AbstractC7068t.f30217a;
                return i14 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i13 = 0;
            i12 = 0;
        }
        return Float.intBitsToFloat((i13 << 23) | (i14 << 16) | i12);
    }

    /* JADX INFO: renamed from: i */
    public static String m15313i(long j11) {
        StringBuilder sb2 = new StringBuilder("Color(");
        sb2.append(m15312h(j11));
        sb2.append(ArcCommonLog.TAG_COMMA);
        sb2.append(m15311g(j11));
        sb2.append(ArcCommonLog.TAG_COMMA);
        sb2.append(m15309e(j11));
        sb2.append(ArcCommonLog.TAG_COMMA);
        sb2.append(m15308d(j11));
        sb2.append(ArcCommonLog.TAG_COMMA);
        return AbstractC8471a.m17550k(sb2, m15310f(j11).f31138a, ')');
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C7064p) {
            return this.f30212a == ((C7064p) obj).f30212a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f30212a);
    }

    public final String toString() {
        return m15313i(this.f30212a);
    }
}
