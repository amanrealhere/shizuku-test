package p229j0;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6403h;
import kotlin.jvm.internal.AbstractC6404i;
import kotlin.jvm.internal.AbstractC6406k;
import p042c2.AbstractC1440j1;

/* JADX INFO: renamed from: j0.b */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C5971b extends AbstractC6403h implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C5973d f26797a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC1440j1 f26798b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC6406k f26799c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C5971b(C5973d c5973d, AbstractC1440j1 abstractC1440j1, Function0 function0) {
        super(0, AbstractC6404i.class, "localRect", "bringChildIntoView$localRect(Landroidx/compose/foundation/relocation/BringIntoViewResponderNode;Landroidx/compose/ui/layout/LayoutCoordinates;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/geometry/Rect;", 0);
        this.f26797a = c5973d;
        this.f26798b = abstractC1440j1;
        this.f26799c = (AbstractC6406k) function0;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.k] */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return C5973d.m13680v0(this.f26797a, this.f26798b, this.f26799c);
    }
}
