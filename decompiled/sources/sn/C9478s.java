package sn;

import bd.C1106b;
import com.samsung.android.scloud.lib.platform.api.ScpmApiContract;
import p306m8.C7238b;
import p348on.AbstractC7883a;
import p348on.C7886d;
import p545x9.AbstractC11950y8;

/* JADX INFO: renamed from: sn.s */
/* JADX INFO: loaded from: classes2.dex */
public final class C9478s extends AbstractC11950y8 {

    /* JADX INFO: renamed from: a */
    public final C1106b f38934a = new C1106b("UserRegistration");

    public C9478s(C9463d c9463d) {
    }

    @Override // p545x9.AbstractC11950y8
    /* JADX INFO: renamed from: a */
    public final void mo18612a() throws C7886d {
        this.f38934a.m2770e(ScpmApiContract.Method.REGISTER);
        C7238b c7238b = AbstractC7883a.f32789a;
        AbstractC9469j.f38908a.m18618X0();
        throw new C7886d(80000000, "Not support your feature when accountInfo is not valid");
    }
}
