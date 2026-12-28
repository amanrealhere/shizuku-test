package p206i0;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6406k;
import p024b1.C0972b;
import p180h0.C5209i;
import p450t0.C9629d;
import p450t0.C9663o;
import p522w9.AbstractC10990c2;
import p522w9.AbstractC11047f2;

/* JADX INFO: renamed from: i0.s */
/* JADX INFO: loaded from: classes.dex */
public final class C5578s extends AbstractC6406k implements Function2 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f25511b = 0;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f25512c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f25513d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f25514e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Object f25515f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Object f25516s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5578s(C5209i c5209i, Object obj, int i11, Object obj2, int i12) {
        super(2);
        this.f25515f = c5209i;
        this.f25512c = obj;
        this.f25513d = i11;
        this.f25516s = obj2;
        this.f25514e = i12;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f25511b) {
            case 0:
                ((Number) obj2).intValue();
                C5209i c5209i = (C5209i) this.f25515f;
                AbstractC10990c2.m20349a(c5209i, this.f25512c, this.f25513d, this.f25516s, (C9663o) obj, C9629d.m18758P(this.f25514e | 1));
                break;
            default:
                ((Number) obj2).intValue();
                C5584y c5584y = (C5584y) this.f25515f;
                C0972b c0972b = (C0972b) this.f25516s;
                AbstractC11047f2.m20379a(this.f25512c, this.f25513d, c5584y, c0972b, (C9663o) obj, C9629d.m18758P(this.f25514e | 1));
                break;
        }
        return Unit.f28134a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5578s(Object obj, int i11, C5584y c5584y, C0972b c0972b, int i12) {
        super(2);
        this.f25512c = obj;
        this.f25513d = i11;
        this.f25515f = c5584y;
        this.f25516s = c0972b;
        this.f25514e = i12;
    }
}
