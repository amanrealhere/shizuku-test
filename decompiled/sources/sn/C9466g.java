package sn;

import bd.C1106b;
import java.util.Map;
import p141f7.AbstractC4628f;
import p306m8.C7238b;
import p348on.C7884b;

/* JADX INFO: renamed from: sn.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C9466g extends AbstractC4628f {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f38906f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C9466g(C7884b c7884b, String str, int i11) {
        super(c7884b, str);
        this.f38906f = i11;
    }

    @Override // p141f7.AbstractC4628f
    /* JADX INFO: renamed from: d */
    public Map mo12087d(C7884b c7884b) {
        switch (this.f38906f) {
            case 1:
                super.mo12087d(c7884b);
                ((C7238b) c7884b.f32792c).getClass();
                throw null;
            default:
                return super.mo12087d(c7884b);
        }
    }

    @Override // p141f7.AbstractC4628f
    /* JADX INFO: renamed from: g */
    public final void mo12088g(long j11, String str) {
        switch (this.f38906f) {
            case 0:
                C9470k c9470k = AbstractC9469j.f38908a;
                c9470k.f38919e.accept(str);
                c9470k.f38920f.accept(Long.valueOf(j11));
                ((C1106b) this.f22784b).m2770e("Success to renew device token");
                break;
            default:
                C9470k c9470k2 = AbstractC9469j.f38908a;
                c9470k2.f38917c.accept(str);
                c9470k2.f38918d.accept(Long.valueOf(j11));
                ((C1106b) this.f22784b).m2770e("Success to renew user token");
                break;
        }
    }
}
