package r50;

import java.util.Objects;

/* JADX INFO: renamed from: r50.a0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8851a0 extends AbstractC8887s0 {

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f36932d;

    /* JADX INFO: renamed from: e */
    public final String f36933e;

    /* JADX INFO: renamed from: f */
    public final C8850a f36934f;

    /* JADX INFO: renamed from: g */
    public final boolean f36935g;

    public C8851a0(int i11, String str, boolean z9) {
        this.f36932d = i11;
        switch (i11) {
            case 1:
                C8850a c8850a = C8850a.f36925b;
                Objects.requireNonNull(str, "name == null");
                this.f36933e = str;
                this.f36934f = c8850a;
                this.f36935g = z9;
                break;
            case 2:
                C8850a c8850a2 = C8850a.f36925b;
                Objects.requireNonNull(str, "name == null");
                this.f36933e = str;
                this.f36934f = c8850a2;
                this.f36935g = z9;
                break;
            default:
                C8850a c8850a3 = C8850a.f36925b;
                Objects.requireNonNull(str, "name == null");
                this.f36933e = str;
                this.f36934f = c8850a3;
                this.f36935g = z9;
                break;
        }
    }

    @Override // r50.AbstractC8887s0
    /* JADX INFO: renamed from: a */
    public final void mo18134a(C8873l0 c8873l0, Object obj) {
        switch (this.f36932d) {
            case 0:
                if (obj != null) {
                    this.f36934f.getClass();
                    String string = obj.toString();
                    if (string != null) {
                        c8873l0.m18141a(this.f36933e, string, this.f36935g);
                        break;
                    }
                }
                break;
            case 1:
                if (obj != null) {
                    this.f36934f.getClass();
                    String string2 = obj.toString();
                    if (string2 != null) {
                        c8873l0.m18142b(this.f36933e, string2, this.f36935g);
                        break;
                    }
                }
                break;
            default:
                if (obj != null) {
                    this.f36934f.getClass();
                    String string3 = obj.toString();
                    if (string3 != null) {
                        c8873l0.m18144d(this.f36933e, string3, this.f36935g);
                        break;
                    }
                }
                break;
        }
    }
}
