package com.google.gson;

import androidx.fragment.app.C0422a2;
import cd.C1677r;
import java.io.IOException;
import java.math.BigDecimal;
import p193hd.C5414c;
import p610zc.C13109m;
import p610zc.C13113q;
import p610zc.C13115s;
import p610zc.EnumC13122z;

/* JADX INFO: loaded from: classes.dex */
public abstract class JsonElement {
    /* JADX INFO: renamed from: e */
    public abstract JsonElement mo3818e();

    /* JADX INFO: renamed from: f */
    public BigDecimal mo3819f() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* JADX INFO: renamed from: h */
    public boolean mo3820h() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* JADX INFO: renamed from: j */
    public double mo3821j() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* JADX INFO: renamed from: k */
    public float mo3822k() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* JADX INFO: renamed from: l */
    public int mo3823l() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* JADX INFO: renamed from: m */
    public final C13109m m3824m() {
        if (this instanceof C13109m) {
            return (C13109m) this;
        }
        throw new IllegalStateException("Not a JSON Array: " + this);
    }

    /* JADX INFO: renamed from: q */
    public final C13113q m3825q() {
        if (this instanceof C13113q) {
            return (C13113q) this;
        }
        throw new IllegalStateException("Not a JSON Object: " + this);
    }

    /* JADX INFO: renamed from: r */
    public final C13115s m3826r() {
        if (this instanceof C13115s) {
            return (C13115s) this;
        }
        throw new IllegalStateException("Not a JSON Primitive: " + this);
    }

    /* JADX INFO: renamed from: s */
    public long mo3827s() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* JADX INFO: renamed from: t */
    public String mo3828t() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public final String toString() {
        try {
            StringBuilder sb2 = new StringBuilder();
            C5414c c5414c = new C5414c(new C0422a2(sb2));
            c5414c.m12951D(EnumC13122z.LENIENT);
            C1677r.f6667a.getClass();
            C1677r.m3497g(this, c5414c);
            return sb2.toString();
        } catch (IOException e2) {
            throw new AssertionError(e2);
        }
    }
}
