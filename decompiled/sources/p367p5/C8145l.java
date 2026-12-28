package p367p5;

import android.R;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import androidx.recyclerview.widget.AbstractC0589d0;
import androidx.recyclerview.widget.RecyclerView;
import com.samsung.android.sdk.cover.ScoverState;
import java.util.ArrayList;
import p144fa.C4708o;

/* JADX INFO: renamed from: p5.l */
/* JADX INFO: loaded from: classes.dex */
public final class C8145l extends AbstractC8126b0 {

    /* JADX INFO: renamed from: C */
    public static final int[] f34423C = {R.attr.state_pressed};

    /* JADX INFO: renamed from: D */
    public static final int[] f34424D = new int[0];

    /* JADX INFO: renamed from: A */
    public int f34425A;

    /* JADX INFO: renamed from: B */
    public final RunnableC8139i f34426B;

    /* JADX INFO: renamed from: a */
    public final int f34427a;

    /* JADX INFO: renamed from: b */
    public final int f34428b;

    /* JADX INFO: renamed from: c */
    public final StateListDrawable f34429c;

    /* JADX INFO: renamed from: d */
    public final Drawable f34430d;

    /* JADX INFO: renamed from: e */
    public final int f34431e;

    /* JADX INFO: renamed from: f */
    public final int f34432f;

    /* JADX INFO: renamed from: g */
    public final StateListDrawable f34433g;

    /* JADX INFO: renamed from: h */
    public final Drawable f34434h;

    /* JADX INFO: renamed from: i */
    public final int f34435i;

    /* JADX INFO: renamed from: j */
    public final int f34436j;

    /* JADX INFO: renamed from: k */
    public int f34437k;

    /* JADX INFO: renamed from: l */
    public int f34438l;

    /* JADX INFO: renamed from: m */
    public float f34439m;

    /* JADX INFO: renamed from: n */
    public int f34440n;

    /* JADX INFO: renamed from: o */
    public int f34441o;

    /* JADX INFO: renamed from: p */
    public float f34442p;

    /* JADX INFO: renamed from: s */
    public final RecyclerView f34445s;

    /* JADX INFO: renamed from: z */
    public final ValueAnimator f34452z;

    /* JADX INFO: renamed from: q */
    public int f34443q = 0;

    /* JADX INFO: renamed from: r */
    public int f34444r = 0;

    /* JADX INFO: renamed from: t */
    public boolean f34446t = false;

    /* JADX INFO: renamed from: u */
    public boolean f34447u = false;

    /* JADX INFO: renamed from: v */
    public int f34448v = 0;

    /* JADX INFO: renamed from: w */
    public int f34449w = 0;

    /* JADX INFO: renamed from: x */
    public final int[] f34450x = new int[2];

    /* JADX INFO: renamed from: y */
    public final int[] f34451y = new int[2];

    /* JADX WARN: Multi-variable type inference failed */
    public C8145l(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i11, int i12, int i13) {
        boolean z9 = false;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f34452z = valueAnimatorOfFloat;
        this.f34425A = 0;
        this.f34426B = new RunnableC8139i(0 == true ? 1 : 0, this);
        C8141j c8141j = new C8141j(0 == true ? 1 : 0, this);
        this.f34429c = stateListDrawable;
        this.f34430d = drawable;
        this.f34433g = stateListDrawable2;
        this.f34434h = drawable2;
        this.f34431e = Math.max(i11, stateListDrawable.getIntrinsicWidth());
        this.f34432f = Math.max(i11, drawable.getIntrinsicWidth());
        this.f34435i = Math.max(i11, stateListDrawable2.getIntrinsicWidth());
        this.f34436j = Math.max(i11, drawable2.getIntrinsicWidth());
        this.f34427a = i12;
        this.f34428b = i13;
        stateListDrawable.setAlpha(ScoverState.TYPE_NFC_SMART_COVER);
        drawable.setAlpha(ScoverState.TYPE_NFC_SMART_COVER);
        valueAnimatorOfFloat.addListener(new C8143k(this));
        valueAnimatorOfFloat.addUpdateListener(new C4708o(4, this));
        RecyclerView recyclerView2 = this.f34445s;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            ArrayList arrayList = recyclerView2.f2802l2;
            AbstractC0589d0 abstractC0589d0 = recyclerView2.f2794j2;
            if (abstractC0589d0 != null) {
                abstractC0589d0.mo1730c("Cannot remove item decoration during a scroll  or layout");
            }
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                recyclerView2.setWillNotDraw(recyclerView2.getOverScrollMode() == 2);
            }
            int size = arrayList.size();
            for (int i14 = 0; i14 < size; i14++) {
                if (arrayList.get(i14) instanceof InterfaceC8152o0) {
                    z9 = true;
                    break;
                }
            }
            recyclerView2.f2845v4 = z9;
            recyclerView2.m1818i0();
            recyclerView2.requestLayout();
            RecyclerView recyclerView3 = this.f34445s;
            recyclerView3.f2806m2.remove(this);
            if (recyclerView3.f2810n2 == this) {
                recyclerView3.f2810n2 = null;
            }
            ArrayList arrayList2 = this.f34445s.f2768c3;
            if (arrayList2 != null) {
                arrayList2.remove(c8141j);
            }
            this.f34445s.removeCallbacks(this.f34426B);
        }
        this.f34445s = recyclerView;
        recyclerView.m1815h(this);
        this.f34445s.f2806m2.add(this);
        this.f34445s.m1817i(c8141j);
    }

    /* JADX INFO: renamed from: f */
    public static int m17267f(float f11, float f12, int[] iArr, int i11, int i12, int i13) {
        int i14 = iArr[1] - iArr[0];
        if (i14 != 0) {
            int i15 = i11 - i13;
            int i16 = (int) (((f12 - f11) / i14) * i15);
            int i17 = i12 + i16;
            if (i17 < i15 && i17 >= 0) {
                return i16;
            }
        }
        return 0;
    }

    @Override // p367p5.AbstractC8126b0
    /* JADX INFO: renamed from: b */
    public final void mo15577b(Canvas canvas, RecyclerView recyclerView) {
        if (this.f34443q != this.f34445s.getWidth() || this.f34444r != this.f34445s.getHeight()) {
            this.f34443q = this.f34445s.getWidth();
            this.f34444r = this.f34445s.getHeight();
            m17270g(0);
            return;
        }
        if (this.f34425A != 0) {
            if (this.f34446t) {
                int i11 = this.f34443q;
                int i12 = this.f34431e;
                int i13 = i11 - i12;
                int i14 = this.f34438l;
                int i15 = this.f34437k;
                int i16 = i14 - (i15 / 2);
                StateListDrawable stateListDrawable = this.f34429c;
                stateListDrawable.setBounds(0, 0, i12, i15);
                int i17 = this.f34432f;
                int i18 = this.f34444r;
                Drawable drawable = this.f34430d;
                drawable.setBounds(0, 0, i17, i18);
                if (this.f34445s.getLayoutDirection() == 1) {
                    drawable.draw(canvas);
                    canvas.translate(i12, i16);
                    canvas.scale(-1.0f, 1.0f);
                    stateListDrawable.draw(canvas);
                    canvas.scale(-1.0f, 1.0f);
                    canvas.translate(-i12, -i16);
                } else {
                    canvas.translate(i13, 0.0f);
                    drawable.draw(canvas);
                    canvas.translate(0.0f, i16);
                    stateListDrawable.draw(canvas);
                    canvas.translate(-i13, -i16);
                }
            }
            if (this.f34447u) {
                int i19 = this.f34444r;
                int i21 = this.f34435i;
                int i22 = i19 - i21;
                int i23 = this.f34441o;
                int i24 = this.f34440n;
                int i25 = i23 - (i24 / 2);
                StateListDrawable stateListDrawable2 = this.f34433g;
                stateListDrawable2.setBounds(0, 0, i24, i21);
                int i26 = this.f34443q;
                int i27 = this.f34436j;
                Drawable drawable2 = this.f34434h;
                drawable2.setBounds(0, 0, i26, i27);
                canvas.translate(0.0f, i22);
                drawable2.draw(canvas);
                canvas.translate(i25, 0.0f);
                stateListDrawable2.draw(canvas);
                canvas.translate(-i25, -i22);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m17268d(float f11, float f12) {
        if (f12 < this.f34444r - this.f34435i) {
            return false;
        }
        int i11 = this.f34441o;
        int i12 = this.f34440n;
        return f11 >= ((float) (i11 - (i12 / 2))) && f11 <= ((float) ((i12 / 2) + i11));
    }

    /* JADX INFO: renamed from: e */
    public final boolean m17269e(float f11, float f12) {
        int layoutDirection = this.f34445s.getLayoutDirection();
        int i11 = this.f34431e;
        if (layoutDirection == 1) {
            if (f11 > i11) {
                return false;
            }
        } else if (f11 < this.f34443q - i11) {
            return false;
        }
        int i12 = this.f34438l;
        int i13 = this.f34437k / 2;
        return f12 >= ((float) (i12 - i13)) && f12 <= ((float) (i13 + i12));
    }

    /* JADX INFO: renamed from: g */
    public final void m17270g(int i11) {
        RunnableC8139i runnableC8139i = this.f34426B;
        StateListDrawable stateListDrawable = this.f34429c;
        if (i11 == 2 && this.f34448v != 2) {
            stateListDrawable.setState(f34423C);
            this.f34445s.removeCallbacks(runnableC8139i);
        }
        if (i11 == 0) {
            this.f34445s.invalidate();
        } else {
            m17271h();
        }
        if (this.f34448v == 2 && i11 != 2) {
            stateListDrawable.setState(f34424D);
            this.f34445s.removeCallbacks(runnableC8139i);
            this.f34445s.postDelayed(runnableC8139i, 1200);
        } else if (i11 == 1) {
            this.f34445s.removeCallbacks(runnableC8139i);
            this.f34445s.postDelayed(runnableC8139i, 1500);
        }
        this.f34448v = i11;
    }

    /* JADX INFO: renamed from: h */
    public final void m17271h() {
        int i11 = this.f34425A;
        ValueAnimator valueAnimator = this.f34452z;
        if (i11 != 0) {
            if (i11 != 3) {
                return;
            } else {
                valueAnimator.cancel();
            }
        }
        this.f34425A = 1;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        valueAnimator.setDuration(500L);
        valueAnimator.setStartDelay(0L);
        valueAnimator.start();
    }
}
