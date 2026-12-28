package p359ow;

import p031b8.AbstractC1084g;

/* JADX INFO: renamed from: ow.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C8054c extends AbstractC1084g {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f34112c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f34113d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8054c(int i11, Object obj) {
        super(5);
        this.f34112c = i11;
        this.f34113d = obj;
    }

    @Override // p031b8.AbstractC1084g
    /* JADX INFO: renamed from: W0 */
    public final void mo2713W0(String[] strArr) {
        switch (this.f34112c) {
            case 0:
                if (strArr == null) {
                    throw new IllegalArgumentException("Argument for @NotNull parameter 'result' of kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinMetadataArgumentVisitor$1.visitEnd must not be null");
                }
                ((C8058g) ((C8055d) this.f34113d).f34114a).f34125d = strArr;
                return;
            case 1:
                if (strArr == null) {
                    throw new IllegalArgumentException("Argument for @NotNull parameter 'result' of kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinMetadataArgumentVisitor$2.visitEnd must not be null");
                }
                ((C8058g) ((C8055d) this.f34113d).f34114a).f34126e = strArr;
                return;
            default:
                if (strArr == null) {
                    throw new IllegalArgumentException("Argument for @NotNull parameter 'result' of kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinSerializedIrArgumentVisitor$1.visitEnd must not be null");
                }
                ((C8058g) ((C8056e) this.f34113d).f34116b).f34121H = strArr;
                return;
        }
    }
}
