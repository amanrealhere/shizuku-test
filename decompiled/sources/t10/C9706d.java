package t10;

import b50.AbstractC1071k;
import p410qz.C8796u0;

/* JADX INFO: renamed from: t10.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C9706d extends C8796u0 {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f40070c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C9706d(String str, int i11) {
        super(str);
        this.f40070c = i11;
    }

    @Override // p410qz.C8796u0
    public final String toString() {
        switch (this.f40070c) {
            case 0:
                return "NetscapeRevocationURL: ".concat(AbstractC1071k.m2673a(this.f36730a));
            default:
                return "VerisignCzagExtension: ".concat(AbstractC1071k.m2673a(this.f36730a));
        }
    }
}
