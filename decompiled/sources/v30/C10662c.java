package v30;

import com.google.protobuf.EnumC1814f0;
import java.io.Serializable;

/* JADX INFO: renamed from: v30.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C10662c implements Serializable, Cloneable {

    /* JADX INFO: renamed from: a */
    public C10677r f42574a;

    /* JADX INFO: renamed from: b */
    public final int f42575b;

    /* JADX INFO: renamed from: c */
    public int f42576c;

    /* JADX INFO: renamed from: d */
    public int f42577d;

    /* JADX INFO: renamed from: e */
    public boolean f42578e = false;

    /* JADX INFO: renamed from: f */
    public boolean f42579f = false;

    public C10662c(int i11) {
        this.f42575b = i11;
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C10662c clone() {
        C10662c c10662c = new C10662c(this.f42575b);
        c10662c.f42574a = this.f42574a;
        c10662c.f42576c = this.f42576c;
        c10662c.f42577d = this.f42577d;
        c10662c.f42578e = this.f42578e;
        c10662c.f42579f = this.f42579f;
        return c10662c;
    }

    /* JADX INFO: renamed from: b */
    public final int m20008b() {
        return (!this.f42578e || this.f42579f) ? EnumC1814f0.EDITION_MAX_VALUE : this.f42576c;
    }
}
