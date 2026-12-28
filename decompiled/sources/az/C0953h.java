package az;

import java.util.regex.Pattern;
import p227iz.C5906g;
import p227iz.C5918s;
import p227iz.InterfaceC5908i;
import p513vy.AbstractC10855c;
import p513vy.AbstractC10866h0;
import p513vy.C10884w;

/* JADX INFO: renamed from: az.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C0953h extends AbstractC10866h0 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f4018b;

    /* JADX INFO: renamed from: c */
    public final long f4019c;

    /* JADX INFO: renamed from: d */
    public final Object f4020d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC5908i f4021e;

    public /* synthetic */ C0953h(Object obj, long j11, InterfaceC5908i interfaceC5908i, int i11) {
        this.f4018b = i11;
        this.f4020d = obj;
        this.f4019c = j11;
        this.f4021e = interfaceC5908i;
    }

    @Override // p513vy.AbstractC10866h0
    /* JADX INFO: renamed from: d */
    public final long mo2498d() {
        switch (this.f4018b) {
            case 0:
                break;
        }
        return this.f4019c;
    }

    @Override // p513vy.AbstractC10866h0
    /* JADX INFO: renamed from: e */
    public final C10884w mo2499e() {
        int i11 = this.f4018b;
        Object obj = this.f4020d;
        switch (i11) {
            case 0:
                String str = (String) obj;
                if (str == null) {
                    return null;
                }
                Pattern pattern = C10884w.f43341d;
                return AbstractC10855c.m20242h(str);
            default:
                return (C10884w) obj;
        }
    }

    @Override // p513vy.AbstractC10866h0
    /* JADX INFO: renamed from: h */
    public final InterfaceC5908i mo2500h() {
        switch (this.f4018b) {
            case 0:
                return (C5918s) this.f4021e;
            default:
                return (C5906g) this.f4021e;
        }
    }
}
