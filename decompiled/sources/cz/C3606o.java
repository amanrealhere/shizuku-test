package cz;

import java.io.IOException;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import p598yy.AbstractC12899a;

/* JADX INFO: renamed from: cz.o */
/* JADX INFO: loaded from: classes2.dex */
public final class C3606o extends AbstractC12899a {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f19491e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C3610s f19492f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ int f19493g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ Object f19494h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3606o(String str, C3610s c3610s, int i11, Object obj, int i12) {
        super(str, true);
        this.f19491e = i12;
        this.f19492f = c3610s;
        this.f19493g = i11;
        this.f19494h = obj;
    }

    @Override // p598yy.AbstractC12899a
    /* JADX INFO: renamed from: a */
    public final long mo10841a() {
        switch (this.f19491e) {
            case 0:
                this.f19492f.f19506Q.getClass();
                try {
                    this.f19492f.f19524o2.m10819r(this.f19493g, EnumC3589c.CANCEL);
                    synchronized (this.f19492f) {
                        this.f19492f.f19526q2.remove(Integer.valueOf(this.f19493g));
                    }
                    return -1L;
                } catch (IOException unused) {
                    return -1L;
                }
            case 1:
                this.f19492f.f19506Q.getClass();
                try {
                    this.f19492f.f19524o2.m10819r(this.f19493g, EnumC3589c.CANCEL);
                    synchronized (this.f19492f) {
                        this.f19492f.f19526q2.remove(Integer.valueOf(this.f19493g));
                    }
                    return -1L;
                } catch (IOException unused2) {
                    return -1L;
                }
            default:
                C3610s c3610s = this.f19492f;
                try {
                    int i11 = this.f19493g;
                    EnumC3589c statusCode = (EnumC3589c) this.f19494h;
                    AbstractC6405j.m14278f(statusCode, "statusCode");
                    c3610s.f19524o2.m10819r(i11, statusCode);
                    return -1L;
                } catch (IOException e2) {
                    c3610s.m10843d(e2);
                    return -1L;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3606o(String str, C3610s c3610s, int i11, List list, boolean z9) {
        super(str, true);
        this.f19491e = 0;
        this.f19492f = c3610s;
        this.f19493g = i11;
        this.f19494h = list;
    }
}
