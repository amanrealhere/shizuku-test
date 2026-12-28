package p572y2;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6406k;
import p494v2.EnumC10649j;

/* JADX INFO: renamed from: y2.b */
/* JADX INFO: loaded from: classes.dex */
public final class C12245b extends AbstractC6406k implements Function0 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ DialogC12256m f46447b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Function0 f46448c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C12254k f46449d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ EnumC10649j f46450e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12245b(DialogC12256m dialogC12256m, Function0 function0, C12254k c12254k, EnumC10649j enumC10649j) {
        super(0);
        this.f46447b = dialogC12256m;
        this.f46448c = function0;
        this.f46449d = c12254k;
        this.f46450e = enumC10649j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f46447b.m21790c(this.f46448c, this.f46449d, this.f46450e);
        return Unit.f28134a;
    }
}
