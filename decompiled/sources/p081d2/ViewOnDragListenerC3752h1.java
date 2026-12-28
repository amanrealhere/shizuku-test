package p081d2;

import android.view.DragEvent;
import android.view.View;
import androidx.compose.p017ui.platform.DragAndDropModifierOnDragListener$modifier$1;
import kotlin.jvm.internal.Ref$BooleanRef;
import p023b0.C0960d;
import p042c2.AbstractC1414b1;
import p042c2.AbstractC1426f;
import p042c2.EnumC1411a2;
import p135f1.AbstractC4518k;
import p207i1.C5596d;
import p207i1.C5597e;
import p207i1.InterfaceC5594b;
import p403qr.C8642l;
import p600z.C12927a;
import p600z.C12937f;

/* JADX INFO: renamed from: d2.h1 */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnDragListenerC3752h1 implements View.OnDragListener, InterfaceC5594b {

    /* JADX INFO: renamed from: a */
    public final C5597e f20034a = new C5597e();

    /* JADX INFO: renamed from: b */
    public final C12937f f20035b = new C12937f(null);

    /* JADX INFO: renamed from: c */
    public final DragAndDropModifierOnDragListener$modifier$1 f20036c = new AbstractC1414b1() { // from class: androidx.compose.ui.platform.DragAndDropModifierOnDragListener$modifier$1
        public final boolean equals(Object obj) {
            return obj == this;
        }

        @Override // p042c2.AbstractC1414b1
        /* JADX INFO: renamed from: f */
        public final AbstractC4518k mo733f() {
            return this.f1422a.f20034a;
        }

        @Override // p042c2.AbstractC1414b1
        /* JADX INFO: renamed from: g */
        public final /* bridge */ /* synthetic */ void mo734g(AbstractC4518k abstractC4518k) {
        }

        public final int hashCode() {
            return this.f1422a.f20034a.hashCode();
        }
    };

    /* JADX WARN: Type inference failed for: r2v3, types: [androidx.compose.ui.platform.DragAndDropModifierOnDragListener$modifier$1] */
    public ViewOnDragListenerC3752h1(C3774n c3774n) {
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.View.OnDragListener
    public final boolean onDrag(View view, DragEvent dragEvent) {
        C8642l c8642l = new C8642l(17, dragEvent);
        int action = dragEvent.getAction();
        C5597e c5597e = this.f20034a;
        switch (action) {
            case 1:
                Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
                C0960d c0960d = new C0960d(c8642l, c5597e, ref$BooleanRef);
                if (c0960d.invoke(c5597e) == EnumC1411a2.ContinueTraversal) {
                    AbstractC1426f.m3139x(c5597e, c0960d);
                }
                boolean z9 = ref$BooleanRef.f28135a;
                C12937f c12937f = this.f20035b;
                c12937f.getClass();
                C12927a c12927a = new C12927a(c12937f);
                while (c12927a.hasNext()) {
                    ((C5597e) c12927a.next()).m13109z0(c8642l);
                }
                return z9;
            case 2:
                c5597e.m13108y0(c8642l);
                return false;
            case 3:
                return c5597e.m13105v0(c8642l);
            case 4:
                C5596d c5596d = new C5596d(c8642l);
                if (c5596d.invoke(c5597e) == EnumC1411a2.ContinueTraversal) {
                    AbstractC1426f.m3139x(c5597e, c5596d);
                    return false;
                }
                return false;
            case 5:
                c5597e.m13106w0(c8642l);
                return false;
            case 6:
                c5597e.m13107x0(c8642l);
                return false;
            default:
                return false;
        }
    }
}
