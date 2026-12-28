package p359ow;

import p031b8.AbstractC1084g;
import p334o2.C7783n;

/* JADX INFO: renamed from: ow.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C8057f extends AbstractC1084g {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f34117c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C7783n f34118d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8057f(C7783n c7783n, int i11) {
        super(5);
        this.f34117c = i11;
        this.f34118d = c7783n;
    }

    @Override // p031b8.AbstractC1084g
    /* JADX INFO: renamed from: W0 */
    public final void mo2713W0(String[] strArr) {
        switch (this.f34117c) {
            case 0:
                if (strArr == null) {
                    throw new IllegalArgumentException("Argument for @NotNull parameter 'data' of kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$OldDeprecatedAnnotationArgumentVisitor$1.visitEnd must not be null");
                }
                ((C8058g) this.f34118d.f32546a).f34125d = strArr;
                return;
            default:
                if (strArr == null) {
                    throw new IllegalArgumentException("Argument for @NotNull parameter 'data' of kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$OldDeprecatedAnnotationArgumentVisitor$2.visitEnd must not be null");
                }
                ((C8058g) this.f34118d.f32546a).f34126e = strArr;
                return;
        }
    }
}
