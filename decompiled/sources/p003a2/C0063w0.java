package p003a2;

import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6406k;

/* JADX INFO: renamed from: a2.w0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0063w0 extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f127b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ArrayList f128c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0063w0(int i11, ArrayList arrayList) {
        super(1);
        this.f127b = i11;
        this.f128c = arrayList;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f127b) {
            case 0:
                AbstractC0053r0 abstractC0053r0 = (AbstractC0053r0) obj;
                ArrayList arrayList = this.f128c;
                int size = arrayList.size();
                for (int i11 = 0; i11 < size; i11++) {
                    AbstractC0053r0.m130g(abstractC0053r0, (AbstractC0055s0) arrayList.get(i11), 0, 0);
                }
                break;
            default:
                AbstractC0053r0 abstractC0053r1 = (AbstractC0053r0) obj;
                ArrayList arrayList2 = this.f128c;
                int size2 = arrayList2.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    AbstractC0053r0.m129f(abstractC0053r1, (AbstractC0055s0) arrayList2.get(i12), 0, 0);
                }
                break;
        }
        return Unit.f28134a;
    }
}
