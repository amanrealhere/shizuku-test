package bz;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import ca.InterfaceC1606d;
import kotlin.jvm.internal.AbstractC6405j;
import p031b8.C1080c;
import p108e0.EnumC4118i0;
import p227iz.InterfaceC5908i;
import p319n8.C7514b;
import p319n8.EnumC7515c;
import p389q8.C8541b;
import p513vy.C10880s;
import p521w8.C10945g;
import p521w8.InterfaceC10943e;
import p522w9.C11397xg;
import p566xx.AbstractC12165o;
import p608z8.AbstractC13069a;

/* JADX INFO: renamed from: bz.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C1227a implements InterfaceC10943e, InterfaceC1606d {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5142a;

    /* JADX INFO: renamed from: b */
    public long f5143b;

    /* JADX INFO: renamed from: c */
    public Object f5144c;

    public C1227a(long j11, C8541b c8541b) {
        this.f5142a = 4;
        this.f5143b = j11;
        this.f5144c = c8541b;
    }

    /* JADX INFO: renamed from: a */
    public void m2952a(int i11) {
        if (i11 < 64) {
            this.f5143b &= ~(1 << i11);
            return;
        }
        C1227a c1227a = (C1227a) this.f5144c;
        if (c1227a != null) {
            c1227a.m2952a(i11 - 64);
        }
    }

    @Override // p521w8.InterfaceC10943e
    public Object apply(Object obj) {
        long j11 = this.f5143b;
        C8541b c8541b = (C8541b) this.f5144c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        C7514b c7514b = C10945g.f43588e;
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(j11));
        String str = c8541b.f36128a;
        EnumC7515c enumC7515c = c8541b.f36130c;
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{str, String.valueOf(AbstractC13069a.m22555a(enumC7515c))}) < 1) {
            contentValues.put("backend_name", c8541b.f36128a);
            contentValues.put("priority", Integer.valueOf(AbstractC13069a.m22555a(enumC7515c)));
            sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public int m2953b(int i11) {
        C1227a c1227a = (C1227a) this.f5144c;
        if (c1227a == null) {
            if (i11 >= 64) {
                return Long.bitCount(this.f5143b);
            }
            return Long.bitCount(((1 << i11) - 1) & this.f5143b);
        }
        if (i11 < 64) {
            return Long.bitCount(((1 << i11) - 1) & this.f5143b);
        }
        return Long.bitCount(this.f5143b) + c1227a.m2953b(i11 - 64);
    }

    /* JADX INFO: renamed from: c */
    public void m2954c() {
        if (((C1227a) this.f5144c) == null) {
            this.f5144c = new C1227a();
        }
    }

    /* JADX INFO: renamed from: d */
    public boolean m2955d(int i11) {
        if (i11 < 64) {
            return ((1 << i11) & this.f5143b) != 0;
        }
        m2954c();
        return ((C1227a) this.f5144c).m2955d(i11 - 64);
    }

    /* JADX INFO: renamed from: e */
    public void m2956e(int i11, boolean z9) {
        if (i11 >= 64) {
            m2954c();
            ((C1227a) this.f5144c).m2956e(i11 - 64, z9);
            return;
        }
        long j11 = this.f5143b;
        boolean z11 = (Long.MIN_VALUE & j11) != 0;
        long j12 = (1 << i11) - 1;
        this.f5143b = ((j11 & (~j12)) << 1) | (j11 & j12);
        if (z9) {
            m2960i(i11);
        } else {
            m2952a(i11);
        }
        if (z11 || ((C1227a) this.f5144c) != null) {
            m2954c();
            ((C1227a) this.f5144c).m2956e(0, z11);
        }
    }

    /* JADX INFO: renamed from: f */
    public C10880s m2957f() {
        C1080c c1080c = new C1080c(2);
        while (true) {
            String strMo13541v = ((InterfaceC5908i) this.f5144c).mo13541v(this.f5143b);
            this.f5143b -= (long) strMo13541v.length();
            if (strMo13541v.length() == 0) {
                return c1080c.m2691e();
            }
            int iM21679z = AbstractC12165o.m21679z(strMo13541v, ':', 1, 4);
            if (iM21679z != -1) {
                String strSubstring = strMo13541v.substring(0, iM21679z);
                AbstractC6405j.m14277e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                String strSubstring2 = strMo13541v.substring(iM21679z + 1);
                AbstractC6405j.m14277e(strSubstring2, "this as java.lang.String).substring(startIndex)");
                c1080c.m2689c(strSubstring, strSubstring2);
            } else if (strMo13541v.charAt(0) == ':') {
                String strSubstring3 = strMo13541v.substring(1);
                AbstractC6405j.m14277e(strSubstring3, "this as java.lang.String).substring(startIndex)");
                c1080c.m2689c("", strSubstring3);
            } else {
                c1080c.m2689c("", strMo13541v);
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public boolean m2958g(int i11) {
        if (i11 >= 64) {
            m2954c();
            return ((C1227a) this.f5144c).m2958g(i11 - 64);
        }
        long j11 = 1 << i11;
        long j12 = this.f5143b;
        boolean z9 = (j12 & j11) != 0;
        long j13 = j12 & (~j11);
        this.f5143b = j13;
        long j14 = j11 - 1;
        this.f5143b = (j13 & j14) | Long.rotateRight((~j14) & j13, 1);
        C1227a c1227a = (C1227a) this.f5144c;
        if (c1227a != null) {
            if (c1227a.m2955d(0)) {
                m2960i(63);
            }
            ((C1227a) this.f5144c).m2958g(0);
        }
        return z9;
    }

    /* JADX INFO: renamed from: h */
    public void m2959h() {
        this.f5143b = 0L;
        C1227a c1227a = (C1227a) this.f5144c;
        if (c1227a != null) {
            c1227a.m2959h();
        }
    }

    /* JADX INFO: renamed from: i */
    public void m2960i(int i11) {
        if (i11 < 64) {
            this.f5143b |= 1 << i11;
        } else {
            m2954c();
            ((C1227a) this.f5144c).m2960i(i11 - 64);
        }
    }

    @Override // ca.InterfaceC1606d
    /* JADX INFO: renamed from: p */
    public void mo2961p(Exception exc) {
        switch (this.f5142a) {
            case 5:
                C11397xg c11397xg = (C11397xg) this.f5144c;
                c11397xg.f44292b.set(this.f5143b);
                break;
            default:
                C11397xg c11397xg2 = (C11397xg) this.f5144c;
                c11397xg2.f44292b.set(this.f5143b);
                break;
        }
    }

    public String toString() {
        switch (this.f5142a) {
            case 2:
                if (((C1227a) this.f5144c) == null) {
                    return Long.toBinaryString(this.f5143b);
                }
                return ((C1227a) this.f5144c).toString() + "xx" + Long.toBinaryString(this.f5143b);
            default:
                return super.toString();
        }
    }

    public /* synthetic */ C1227a(Object obj, long j11, int i11) {
        this.f5142a = i11;
        this.f5144c = obj;
        this.f5143b = j11;
    }

    public C1227a(InterfaceC5908i source) {
        this.f5142a = 0;
        AbstractC6405j.m14278f(source, "source");
        this.f5144c = source;
        this.f5143b = 262144L;
    }

    public C1227a() {
        this.f5142a = 2;
        this.f5143b = 0L;
    }

    public C1227a(EnumC4118i0 enumC4118i0) {
        this.f5142a = 1;
        this.f5144c = enumC4118i0;
        this.f5143b = 0L;
    }
}
