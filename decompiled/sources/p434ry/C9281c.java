package p434ry;

import py.InterfaceC8354g;

/* JADX INFO: renamed from: ry.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C9281c extends AbstractC9312l0 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f38248b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C9281c(InterfaceC8354g interfaceC8354g, int i11) {
        super(interfaceC8354g);
        this.f38248b = i11;
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: g */
    public final String mo17473g() {
        switch (this.f38248b) {
            case 0:
                return "kotlin.Array";
            case 1:
                return "kotlin.collections.ArrayList";
            case 2:
                return "kotlin.collections.HashSet";
            default:
                return "kotlin.collections.LinkedHashSet";
        }
    }
}
