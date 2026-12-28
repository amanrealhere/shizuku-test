package tn;

import java.util.function.IntPredicate;

/* JADX INFO: renamed from: tn.e */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C9814e implements IntPredicate {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40266a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Integer f40267b;

    public /* synthetic */ C9814e(Integer num, int i11) {
        this.f40266a = i11;
        this.f40267b = num;
    }

    @Override // java.util.function.IntPredicate
    public final boolean test(int i11) {
        int i12 = this.f40266a;
        Integer num = this.f40267b;
        switch (i12) {
            case 0:
                return num.intValue() == i11;
            default:
                return num.intValue() == i11;
        }
    }
}
