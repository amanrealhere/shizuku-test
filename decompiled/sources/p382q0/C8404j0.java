package p382q0;

import com.samsung.android.ocr.MOCRLang;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AbstractC6406k;
import p274l1.C6518c;
import p299m1.C7064p;
import p333o1.InterfaceC7765d;
import p450t0.C9663o;

/* JADX INFO: renamed from: q0.j0 */
/* JADX INFO: loaded from: classes.dex */
public final class C8404j0 extends AbstractC6406k implements Function3 {

    /* JADX INFO: renamed from: c */
    public static final C8404j0 f35636c;

    /* JADX INFO: renamed from: d */
    public static final C8404j0 f35637d;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f35638b;

    static {
        int i11 = 3;
        f35636c = new C8404j0(i11, 0);
        f35637d = new C8404j0(i11, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8404j0(int i11, int i12) {
        super(i11);
        this.f35638b = i12;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f35638b) {
            case 0:
                C9663o c9663o = (C9663o) obj2;
                if ((((Number) obj3).intValue() & 17) == 16 && c9663o.m18879x()) {
                    c9663o.m18838L();
                }
                break;
            default:
                InterfaceC7765d interfaceC7765d = (InterfaceC7765d) obj;
                InterfaceC7765d.m16447A(interfaceC7765d, ((C7064p) obj3).f30212a, interfaceC7765d.mo118N(C8372b2.f35462c) / 2.0f, ((C6518c) obj2).f28596a, null, MOCRLang.KANNADA);
                break;
        }
        return Unit.f28134a;
    }
}
