package p079d0;

import androidx.compose.material3.ColorScheme;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6406k;
import p003a2.C0047o0;
import p024b1.C0972b;
import p135f1.C4511d;
import p135f1.InterfaceC4519l;
import p382q0.AbstractC8399i;
import p382q0.AbstractC8444t0;
import p382q0.C8368a3;
import p382q0.C8437r1;
import p383q1.C8490a;
import p450t0.C9629d;
import p450t0.C9663o;
import p474u9.AbstractC10117f6;
import p572y2.C12254k;

/* JADX INFO: renamed from: d0.k0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3654k0 extends AbstractC6406k implements Function2 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f19675b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f19676c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f19677d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f19678e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Object f19679f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Object f19680s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3654k0(Object obj, Object obj2, Object obj3, Object obj4, int i11, int i12) {
        super(2);
        this.f19675b = i12;
        this.f19678e = obj;
        this.f19676c = obj2;
        this.f19679f = obj3;
        this.f19680s = obj4;
        this.f19677d = i11;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        switch (this.f19675b) {
            case 0:
                ((Number) obj2).intValue();
                AbstractC10117f6.m19357a((C8490a) this.f19678e, (InterfaceC4519l) this.f19676c, (C4511d) this.f19679f, (C0047o0) this.f19680s, (C9663o) obj, C9629d.m18758P(this.f19677d | 1));
                break;
            case 1:
                ((Number) obj2).intValue();
                AbstractC8399i.m17504d((Function0) this.f19678e, (InterfaceC4519l) this.f19676c, (C12254k) this.f19679f, (C0972b) this.f19680s, (C9663o) obj, C9629d.m18758P(this.f19677d | 1));
                break;
            default:
                ((Number) obj2).intValue();
                AbstractC8444t0.m17523a((ColorScheme) this.f19678e, (C8437r1) this.f19676c, (C8368a3) this.f19679f, (Function2) this.f19680s, (C9663o) obj, C9629d.m18758P(this.f19677d | 1));
                break;
        }
        return Unit.f28134a;
    }
}
