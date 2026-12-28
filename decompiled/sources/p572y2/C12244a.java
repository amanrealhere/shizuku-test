package p572y2;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6406k;
import p078d.C3619b;

/* JADX INFO: renamed from: y2.a */
/* JADX INFO: loaded from: classes.dex */
public final class C12244a extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f46445b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ DialogC12256m f46446c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C12244a(DialogC12256m dialogC12256m, int i11) {
        super(1);
        this.f46445b = i11;
        this.f46446c = dialogC12256m;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f46445b) {
            case 0:
                DialogC12256m dialogC12256m = this.f46446c;
                dialogC12256m.show();
                return new C3619b(5, dialogC12256m);
            default:
                DialogC12256m dialogC12256m2 = this.f46446c;
                dialogC12256m2.f46468b.getClass();
                dialogC12256m2.f46467a.invoke();
                return Unit.f28134a;
        }
    }
}
