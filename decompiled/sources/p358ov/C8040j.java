package p358ov;

import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: ov.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C8040j implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f34020a;

    /* JADX INFO: renamed from: b */
    public final EnumC8042l f34021b;

    public /* synthetic */ C8040j(EnumC8042l enumC8042l, int i11) {
        this.f34020a = i11;
        this.f34021b = enumC8042l;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f34020a) {
            case 0:
                return EnumC8042l.m17101a(this.f34021b);
            default:
                return EnumC8042l.m17102b(this.f34021b);
        }
    }
}
