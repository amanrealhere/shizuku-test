package p589ym;

import android.content.Context;
import com.samsung.context.sdk.samsunganalytics.internal.sender.C3295d;
import com.samsung.context.sdk.samsunganalytics.internal.sender.EnumC3293b;
import p016an.C0275a;
import p522w9.AbstractC11268qf;
import p578y9.AbstractC12344cc;

/* JADX INFO: renamed from: ym.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C12813b extends AbstractC11268qf {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f47402a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C12814c f47403b;

    public C12813b(C12814c c12814c, int i11) {
        this.f47403b = c12814c;
        this.f47402a = i11;
    }

    /* JADX INFO: renamed from: a */
    public final void m22304a(String str, String str2, String str3) {
        C12814c c12814c = this.f47403b;
        C0275a c0275a = (C0275a) c12814c.f18770c;
        long j11 = Long.parseLong(str);
        EnumC3293b enumC3293b = EnumC3293b.DEVICE;
        if (!str3.equals(enumC3293b.m10008a())) {
            enumC3293b = EnumC3293b.UIX;
        }
        c0275a.getClass();
        c0275a.m589m(new C3295d(j11, str2, enumC3293b));
        AbstractC12344cc.m21877d((Context) c12814c.f18768a, this.f47402a, str2.getBytes().length * (-1));
    }
}
