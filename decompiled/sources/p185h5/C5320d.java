package p185h5;

import android.graphics.Color;
import java.util.Arrays;
import p301m3.AbstractC7140c;

/* JADX INFO: renamed from: h5.d */
/* JADX INFO: loaded from: classes.dex */
public final class C5320d {

    /* JADX INFO: renamed from: a */
    public final int f24679a;

    /* JADX INFO: renamed from: b */
    public final int f24680b;

    /* JADX INFO: renamed from: c */
    public final int f24681c;

    /* JADX INFO: renamed from: d */
    public final int f24682d;

    /* JADX INFO: renamed from: e */
    public final int f24683e;

    /* JADX INFO: renamed from: f */
    public boolean f24684f;

    /* JADX INFO: renamed from: g */
    public int f24685g;

    /* JADX INFO: renamed from: h */
    public int f24686h;

    /* JADX INFO: renamed from: i */
    public float[] f24687i;

    public C5320d(int i11, int i12) {
        this.f24679a = Color.red(i11);
        this.f24680b = Color.green(i11);
        this.f24681c = Color.blue(i11);
        this.f24682d = i11;
        this.f24683e = i12;
    }

    /* JADX INFO: renamed from: a */
    public final void m12793a() {
        if (this.f24684f) {
            return;
        }
        int i11 = this.f24682d;
        int iM15472f = AbstractC7140c.m15472f(4.5f, -1, i11);
        int iM15472f2 = AbstractC7140c.m15472f(3.0f, -1, i11);
        if (iM15472f != -1 && iM15472f2 != -1) {
            this.f24686h = AbstractC7140c.m15475i(-1, iM15472f);
            this.f24685g = AbstractC7140c.m15475i(-1, iM15472f2);
            this.f24684f = true;
            return;
        }
        int iM15472f3 = AbstractC7140c.m15472f(4.5f, -16777216, i11);
        int iM15472f4 = AbstractC7140c.m15472f(3.0f, -16777216, i11);
        if (iM15472f3 == -1 || iM15472f4 == -1) {
            this.f24686h = iM15472f != -1 ? AbstractC7140c.m15475i(-1, iM15472f) : AbstractC7140c.m15475i(-16777216, iM15472f3);
            this.f24685g = iM15472f2 != -1 ? AbstractC7140c.m15475i(-1, iM15472f2) : AbstractC7140c.m15475i(-16777216, iM15472f4);
            this.f24684f = true;
        } else {
            this.f24686h = AbstractC7140c.m15475i(-16777216, iM15472f3);
            this.f24685g = AbstractC7140c.m15475i(-16777216, iM15472f4);
            this.f24684f = true;
        }
    }

    /* JADX INFO: renamed from: b */
    public final float[] m12794b() {
        if (this.f24687i == null) {
            this.f24687i = new float[3];
        }
        AbstractC7140c.m15467a(this.f24679a, this.f24680b, this.f24681c, this.f24687i);
        return this.f24687i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C5320d.class == obj.getClass()) {
            C5320d c5320d = (C5320d) obj;
            if (this.f24683e == c5320d.f24683e && this.f24682d == c5320d.f24682d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.f24682d * 31) + this.f24683e;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(C5320d.class.getSimpleName());
        sb2.append(" [RGB: #");
        sb2.append(Integer.toHexString(this.f24682d));
        sb2.append("] [HSL: ");
        sb2.append(Arrays.toString(m12794b()));
        sb2.append("] [Population: ");
        sb2.append(this.f24683e);
        sb2.append("] [Title Text: #");
        m12793a();
        sb2.append(Integer.toHexString(this.f24685g));
        sb2.append("] [Body Text: #");
        m12793a();
        sb2.append(Integer.toHexString(this.f24686h));
        sb2.append(']');
        return sb2.toString();
    }
}
