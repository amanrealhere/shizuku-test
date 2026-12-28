package p382q0;

import com.samsung.android.ocr.MOCRLang;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6406k;
import p274l1.C6518c;
import p333o1.InterfaceC7765d;

/* JADX INFO: renamed from: q0.y1 */
/* JADX INFO: loaded from: classes.dex */
public final class C8465y1 extends AbstractC6406k implements Function2 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C8453v1 f35915b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f35916c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8465y1(C8453v1 c8453v1, boolean z9) {
        super(2);
        this.f35915b = c8453v1;
        this.f35916c = z9;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        InterfaceC7765d interfaceC7765d = (InterfaceC7765d) obj;
        long j11 = ((C6518c) obj2).f28596a;
        C8372b2 c8372b2 = C8372b2.f35460a;
        InterfaceC7765d.m16447A(interfaceC7765d, this.f35915b.m17526a(this.f35916c, true), interfaceC7765d.mo118N(C8372b2.f35461b) / 2.0f, j11, null, MOCRLang.KANNADA);
        return Unit.f28134a;
    }
}
