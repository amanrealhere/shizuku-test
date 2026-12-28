package p395qg;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import p104dv.AbstractC4040a;
import p450t0.C9688w0;

/* JADX INFO: renamed from: qg.p */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C8587p implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f36242a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Function1 f36243b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C9688w0 f36244c;

    public /* synthetic */ C8587p(Function1 function1, C9688w0 c9688w0, int i11) {
        this.f36242a = i11;
        this.f36243b = function1;
        this.f36244c = c9688w0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i11 = this.f36242a;
        float fFloatValue = ((Float) obj).floatValue();
        switch (i11) {
            case 0:
                float fM11465b = AbstractC4040a.m11465b(fFloatValue);
                C9688w0 c9688w0 = this.f36244c;
                c9688w0.m18964g(fM11465b);
                this.f36243b.invoke(Float.valueOf(c9688w0.m18963d()));
                break;
            default:
                float fM11465b2 = AbstractC4040a.m11465b(fFloatValue);
                C9688w0 c9688w1 = this.f36244c;
                c9688w1.m18964g(fM11465b2);
                this.f36243b.invoke(Float.valueOf(c9688w1.m18963d()));
                break;
        }
        return Unit.f28134a;
    }
}
