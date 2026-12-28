package p245jr;

import android.graphics.Path;
import android.graphics.PointF;
import com.samsung.android.app.smartcapture.aiassist.view.OverlayView;
import hr.AbstractC5455a;
import ir.C5826a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import p010a9.C0179d;

/* JADX INFO: renamed from: jr.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C6187b {

    /* JADX INFO: renamed from: a */
    public final OverlayView f27526a;

    /* JADX INFO: renamed from: b */
    public final Function0 f27527b;

    /* JADX INFO: renamed from: c */
    public final C0179d f27528c = new C0179d(new C5826a(new PointF(), new PointF(), new PointF(), new PointF()), this);

    public C6187b(OverlayView overlayView, Function0 function0) {
        this.f27526a = overlayView;
        this.f27527b = function0;
    }

    /* JADX INFO: renamed from: a */
    public final void m14003a(C5826a c5826a, boolean z9) {
        EnumC6188c enumC6188c = EnumC6188c.MOVE;
        C0179d c0179d = this.f27528c;
        c0179d.m423N(enumC6188c, z9);
        ((C6186a) c0179d.f524c).m14002b(c5826a.f26341a);
        ((C6186a) c0179d.f525d).m14002b(c5826a.f26342b);
        ((C6186a) c0179d.f526e).m14002b(c5826a.f26343c);
        ((C6186a) c0179d.f527f).m14002b(c5826a.f26344d);
    }

    /* JADX INFO: renamed from: b */
    public final Path m14004b() {
        float f11 = AbstractC5455a.f25160a;
        C0179d springs = this.f27528c;
        AbstractC6405j.m14278f(springs, "springs");
        Path path = new Path();
        C6186a c6186a = (C6186a) springs.f524c;
        path.moveTo((float) c6186a.f27524a.f29048c.f29043a, (float) c6186a.f27525b.f29048c.f29043a);
        C6186a c6186a2 = (C6186a) springs.f525d;
        path.lineTo((float) c6186a2.f27524a.f29048c.f29043a, (float) c6186a2.f27525b.f29048c.f29043a);
        C6186a c6186a3 = (C6186a) springs.f527f;
        path.lineTo((float) c6186a3.f27524a.f29048c.f29043a, (float) c6186a3.f27525b.f29048c.f29043a);
        C6186a c6186a4 = (C6186a) springs.f526e;
        path.lineTo((float) c6186a4.f27524a.f29048c.f29043a, (float) c6186a4.f27525b.f29048c.f29043a);
        path.close();
        return path;
    }

    /* JADX INFO: renamed from: c */
    public final void m14005c(C5826a c5826a) {
        EnumC6188c enumC6188c = EnumC6188c.SHOW;
        C0179d c0179d = this.f27528c;
        c0179d.m423N(enumC6188c, false);
        ((C6186a) c0179d.f524c).m14001a(c5826a.f26341a);
        ((C6186a) c0179d.f525d).m14001a(c5826a.f26342b);
        ((C6186a) c0179d.f526e).m14001a(c5826a.f26343c);
        ((C6186a) c0179d.f527f).m14001a(c5826a.f26344d);
    }
}
