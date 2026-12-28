package p143f9;

import java.util.Arrays;
import p004a3.C0080h;
import p116e9.InterfaceC4210b;
import p172g9.AbstractC5116s;

/* JADX INFO: renamed from: f9.b */
/* JADX INFO: loaded from: classes.dex */
public final class C4669b {

    /* JADX INFO: renamed from: a */
    public final int f22859a;

    /* JADX INFO: renamed from: b */
    public final C0080h f22860b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC4210b f22861c;

    /* JADX INFO: renamed from: d */
    public final String f22862d;

    public C4669b(C0080h c0080h, InterfaceC4210b interfaceC4210b, String str) {
        this.f22860b = c0080h;
        this.f22861c = interfaceC4210b;
        this.f22862d = str;
        this.f22859a = Arrays.hashCode(new Object[]{c0080h, interfaceC4210b, str});
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C4669b)) {
            return false;
        }
        C4669b c4669b = (C4669b) obj;
        return AbstractC5116s.m12598h(this.f22860b, c4669b.f22860b) && AbstractC5116s.m12598h(this.f22861c, c4669b.f22861c) && AbstractC5116s.m12598h(this.f22862d, c4669b.f22862d);
    }

    public final int hashCode() {
        return this.f22859a;
    }
}
