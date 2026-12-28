package p452t2;

import android.graphics.Paint;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
import kotlin.jvm.internal.AbstractC6405j;
import p333o1.AbstractC7764c;
import p333o1.C7767f;
import p333o1.C7768g;

/* JADX INFO: renamed from: t2.a */
/* JADX INFO: loaded from: classes.dex */
public final class C9708a extends CharacterStyle implements UpdateAppearance {

    /* JADX INFO: renamed from: a */
    public final AbstractC7764c f40076a;

    public C9708a(AbstractC7764c abstractC7764c) {
        this.f40076a = abstractC7764c;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        Paint.Join join;
        Paint.Cap cap;
        if (textPaint != null) {
            C7767f c7767f = C7767f.f32519b;
            AbstractC7764c abstractC7764c = this.f40076a;
            if (AbstractC6405j.m14274b(abstractC7764c, c7767f)) {
                textPaint.setStyle(Paint.Style.FILL);
                return;
            }
            if (abstractC7764c instanceof C7768g) {
                textPaint.setStyle(Paint.Style.STROKE);
                textPaint.setStrokeWidth(((C7768g) abstractC7764c).f32520b);
                textPaint.setStrokeMiter(((C7768g) abstractC7764c).f32521c);
                int i11 = ((C7768g) abstractC7764c).f32523e;
                if (i11 == 0) {
                    join = Paint.Join.MITER;
                } else if (i11 == 1) {
                    join = Paint.Join.ROUND;
                } else {
                    join = i11 == 2 ? Paint.Join.BEVEL : Paint.Join.MITER;
                }
                textPaint.setStrokeJoin(join);
                int i12 = ((C7768g) abstractC7764c).f32522d;
                if (i12 == 0) {
                    cap = Paint.Cap.BUTT;
                } else if (i12 == 1) {
                    cap = Paint.Cap.ROUND;
                } else {
                    cap = i12 == 2 ? Paint.Cap.SQUARE : Paint.Cap.BUTT;
                }
                textPaint.setStrokeCap(cap);
                ((C7768g) abstractC7764c).getClass();
                textPaint.setPathEffect(null);
            }
        }
    }
}
