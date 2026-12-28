package p207i1;

import android.graphics.Canvas;
import android.graphics.Point;
import android.view.View;
import kotlin.jvm.functions.Function1;
import p274l1.C6521f;
import p299m1.AbstractC7041c;
import p299m1.C7039b;
import p299m1.InterfaceC7062n;
import p333o1.C7762a;
import p333o1.C7763b;
import p494v2.C10642c;
import p494v2.EnumC10649j;
import p494v2.InterfaceC10641b;

/* JADX INFO: renamed from: i1.a */
/* JADX INFO: loaded from: classes.dex */
public final class C5593a extends View.DragShadowBuilder {

    /* JADX INFO: renamed from: a */
    public final C10642c f25545a;

    /* JADX INFO: renamed from: b */
    public final long f25546b;

    /* JADX INFO: renamed from: c */
    public final Function1 f25547c;

    public C5593a(C10642c c10642c, long j11, Function1 function1) {
        this.f25545a = c10642c;
        this.f25546b = j11;
        this.f25547c = function1;
    }

    @Override // android.view.View.DragShadowBuilder
    public final void onDrawShadow(Canvas canvas) {
        C7763b c7763b = new C7763b();
        EnumC10649j enumC10649j = EnumC10649j.Ltr;
        Canvas canvas2 = AbstractC7041c.f30153a;
        C7039b c7039b = new C7039b();
        c7039b.f30150a = canvas;
        C7762a c7762a = c7763b.f32514a;
        InterfaceC10641b interfaceC10641b = c7762a.f32510a;
        EnumC10649j enumC10649j2 = c7762a.f32511b;
        InterfaceC7062n interfaceC7062n = c7762a.f32512c;
        long j11 = c7762a.f32513d;
        c7762a.f32510a = this.f25545a;
        c7762a.f32511b = enumC10649j;
        c7762a.f32512c = c7039b;
        c7762a.f32513d = this.f25546b;
        c7039b.save();
        this.f25547c.invoke(c7763b);
        c7039b.mo15256n();
        c7762a.f32510a = interfaceC10641b;
        c7762a.f32511b = enumC10649j2;
        c7762a.f32512c = interfaceC7062n;
        c7762a.f32513d = j11;
    }

    @Override // android.view.View.DragShadowBuilder
    public final void onProvideShadowMetrics(Point point, Point point2) {
        long j11 = this.f25546b;
        float fM14539d = C6521f.m14539d(j11);
        C10642c c10642c = this.f25545a;
        point.set(c10642c.mo119T(fM14539d / c10642c.mo122b()), c10642c.mo119T(C6521f.m14537b(j11) / c10642c.mo122b()));
        point2.set(point.x / 2, point.y / 2);
    }
}
