package p498v7;

import android.animation.Animator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.Choreographer;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.widget.C0332s;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.cover.ScoverState;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p009a8.C0171f;
import p009a8.C0174i;
import p009a8.InterfaceC0172g;
import p010a9.C0179d;
import p031b8.C1082e;
import p048c8.EnumC1584h;
import p087d8.C3959e;
import p087d8.C3963i;
import p087d8.C3967m;
import p087d8.EnumC3961g;
import p087d8.EnumC3962h;
import p142f8.AbstractC4660t;
import p143f9.C4679l;
import p188h8.AbstractC5359b;
import p188h8.AbstractC5363f;
import p188h8.ChoreographerFrameCallbackC5361d;
import p188h8.ThreadFactoryC5360c;
import p491v.RunnableC10523f1;
import p607z7.C13068a;

/* JADX INFO: renamed from: v7.w */
/* JADX INFO: loaded from: classes.dex */
public final class C10718w extends Drawable implements Drawable.Callback, Animatable {

    /* JADX INFO: renamed from: G2 */
    public static final List f42747G2 = Arrays.asList("reduced motion", "reduced_motion", "reduced-motion", "reducedmotion");

    /* JADX INFO: renamed from: H2 */
    public static final ThreadPoolExecutor f42748H2 = new ThreadPoolExecutor(0, 2, 35, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new ThreadFactoryC5360c());

    /* JADX INFO: renamed from: A2 */
    public Matrix f42749A2;

    /* JADX INFO: renamed from: B2 */
    public boolean f42750B2;

    /* JADX INFO: renamed from: C2 */
    public EnumC10687a f42751C2;

    /* JADX INFO: renamed from: D2 */
    public final Semaphore f42752D2;

    /* JADX INFO: renamed from: E2 */
    public final RunnableC10523f1 f42753E2;

    /* JADX INFO: renamed from: F2 */
    public float f42754F2;

    /* JADX INFO: renamed from: H */
    public C13068a f42755H;

    /* JADX INFO: renamed from: L */
    public String f42756L;

    /* JADX INFO: renamed from: M */
    public C0179d f42757M;

    /* JADX INFO: renamed from: Q */
    public Map f42758Q;

    /* JADX INFO: renamed from: V1 */
    public boolean f42759V1;

    /* JADX INFO: renamed from: X */
    public String f42760X;

    /* JADX INFO: renamed from: Y */
    public boolean f42761Y;

    /* JADX INFO: renamed from: Z */
    public boolean f42762Z;

    /* JADX INFO: renamed from: a */
    public C10703i f42763a;

    /* JADX INFO: renamed from: b */
    public final ChoreographerFrameCallbackC5361d f42764b;

    /* JADX INFO: renamed from: c */
    public boolean f42765c;

    /* JADX INFO: renamed from: d */
    public boolean f42766d;

    /* JADX INFO: renamed from: e */
    public boolean f42767e;

    /* JADX INFO: renamed from: f */
    public EnumC10717v f42768f;

    /* JADX INFO: renamed from: h2 */
    public C3959e f42769h2;

    /* JADX INFO: renamed from: i2 */
    public int f42770i2;

    /* JADX INFO: renamed from: j2 */
    public boolean f42771j2;

    /* JADX INFO: renamed from: k2 */
    public boolean f42772k2;

    /* JADX INFO: renamed from: l2 */
    public boolean f42773l2;

    /* JADX INFO: renamed from: m2 */
    public boolean f42774m2;

    /* JADX INFO: renamed from: n2 */
    public EnumC10700g0 f42775n2;

    /* JADX INFO: renamed from: o2 */
    public boolean f42776o2;

    /* JADX INFO: renamed from: p2 */
    public final Matrix f42777p2;

    /* JADX INFO: renamed from: q2 */
    public Bitmap f42778q2;

    /* JADX INFO: renamed from: r2 */
    public Canvas f42779r2;

    /* JADX INFO: renamed from: s */
    public final ArrayList f42780s;

    /* JADX INFO: renamed from: s2 */
    public Rect f42781s2;

    /* JADX INFO: renamed from: t2 */
    public RectF f42782t2;

    /* JADX INFO: renamed from: u2 */
    public C3967m f42783u2;

    /* JADX INFO: renamed from: v2 */
    public Rect f42784v2;

    /* JADX INFO: renamed from: w2 */
    public Rect f42785w2;

    /* JADX INFO: renamed from: x2 */
    public RectF f42786x2;

    /* JADX INFO: renamed from: y2 */
    public RectF f42787y2;

    /* JADX INFO: renamed from: z2 */
    public Matrix f42788z2;

    public C10718w() {
        ChoreographerFrameCallbackC5361d choreographerFrameCallbackC5361d = new ChoreographerFrameCallbackC5361d();
        this.f42764b = choreographerFrameCallbackC5361d;
        this.f42765c = true;
        this.f42766d = false;
        this.f42767e = false;
        this.f42768f = EnumC10717v.NONE;
        this.f42780s = new ArrayList();
        this.f42762Z = false;
        this.f42759V1 = true;
        this.f42770i2 = ScoverState.TYPE_NFC_SMART_COVER;
        this.f42774m2 = false;
        this.f42775n2 = EnumC10700g0.AUTOMATIC;
        this.f42776o2 = false;
        this.f42777p2 = new Matrix();
        this.f42750B2 = false;
        C0332s c0332s = new C0332s(20, this);
        this.f42752D2 = new Semaphore(1);
        this.f42753E2 = new RunnableC10523f1(2, this);
        this.f42754F2 = -3.4028235E38f;
        choreographerFrameCallbackC5361d.addUpdateListener(c0332s);
    }

    /* JADX INFO: renamed from: f */
    public static void m20040f(RectF rectF, Rect rect) {
        rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
    }

    /* JADX INFO: renamed from: a */
    public final void m20041a(final C0171f c0171f, final Object obj, final C4679l c4679l) {
        C3959e c3959e = this.f42769h2;
        if (c3959e == null) {
            this.f42780s.add(new InterfaceC10716u() { // from class: v7.q
                @Override // p498v7.InterfaceC10716u
                public final void run() {
                    this.f42735a.m20041a(c0171f, obj, c4679l);
                }
            });
            return;
        }
        boolean zIsEmpty = true;
        if (c0171f == C0171f.f496c) {
            c3959e.mo406h(c4679l, obj);
        } else {
            InterfaceC0172g interfaceC0172g = c0171f.f498b;
            if (interfaceC0172g != null) {
                interfaceC0172g.mo406h(c4679l, obj);
            } else {
                ArrayList arrayList = new ArrayList();
                this.f42769h2.mo405f(c0171f, 0, arrayList, new C0171f(new String[0]));
                for (int i11 = 0; i11 < arrayList.size(); i11++) {
                    ((C0171f) arrayList.get(i11)).f498b.mo406h(c4679l, obj);
                }
                zIsEmpty = true ^ arrayList.isEmpty();
            }
        }
        if (zIsEmpty) {
            invalidateSelf();
            if (obj == InterfaceC10721z.f42831z) {
                m20059t(this.f42764b.m12839a());
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m20042b() {
        return this.f42765c || this.f42766d;
    }

    /* JADX INFO: renamed from: c */
    public final void m20043c() {
        C10703i c10703i = this.f42763a;
        if (c10703i == null) {
            return;
        }
        C4679l c4679l = AbstractC4660t.f22844a;
        Rect rect = c10703i.f42707k;
        List list = Collections.EMPTY_LIST;
        C3959e c3959e = new C3959e(this, new C3963i(list, c10703i, "__container", -1L, EnumC3961g.PRE_COMP, -1L, null, list, new C1082e(), 0, 0, 0, 0.0f, 0.0f, rect.width(), rect.height(), null, null, list, EnumC3962h.NONE, null, false, null, null, EnumC1584h.NORMAL), c10703i.f42706j, c10703i);
        this.f42769h2 = c3959e;
        if (this.f42772k2) {
            c3959e.mo11395q(true);
        }
        this.f42769h2.f20613I = this.f42759V1;
    }

    /* JADX INFO: renamed from: d */
    public final void m20044d() {
        ChoreographerFrameCallbackC5361d choreographerFrameCallbackC5361d = this.f42764b;
        if (choreographerFrameCallbackC5361d.f24825Y) {
            choreographerFrameCallbackC5361d.cancel();
            if (!isVisible()) {
                this.f42768f = EnumC10717v.NONE;
            }
        }
        this.f42763a = null;
        this.f42769h2 = null;
        this.f42755H = null;
        this.f42754F2 = -3.4028235E38f;
        choreographerFrameCallbackC5361d.f24824X = null;
        choreographerFrameCallbackC5361d.f24822M = -2.14748365E9f;
        choreographerFrameCallbackC5361d.f24823Q = 2.14748365E9f;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        C10703i c10703i;
        C3959e c3959e = this.f42769h2;
        if (c3959e == null) {
            return;
        }
        EnumC10687a enumC10687a = this.f42751C2;
        if (enumC10687a == null) {
            enumC10687a = AbstractC10693d.f42680a;
        }
        boolean z9 = enumC10687a == EnumC10687a.ENABLED;
        RunnableC10523f1 runnableC10523f1 = this.f42753E2;
        ThreadPoolExecutor threadPoolExecutor = f42748H2;
        Semaphore semaphore = this.f42752D2;
        ChoreographerFrameCallbackC5361d choreographerFrameCallbackC5361d = this.f42764b;
        if (z9) {
            try {
                semaphore.acquire();
            } catch (InterruptedException unused) {
                EnumC10687a enumC10687a2 = AbstractC10693d.f42680a;
                if (!z9) {
                    return;
                }
                semaphore.release();
                if (c3959e.f20612H == choreographerFrameCallbackC5361d.m12839a()) {
                    return;
                }
            } catch (Throwable th2) {
                EnumC10687a enumC10687a3 = AbstractC10693d.f42680a;
                if (z9) {
                    semaphore.release();
                    if (c3959e.f20612H != choreographerFrameCallbackC5361d.m12839a()) {
                        threadPoolExecutor.execute(runnableC10523f1);
                    }
                }
                throw th2;
            }
        }
        EnumC10687a enumC10687a4 = AbstractC10693d.f42680a;
        if (z9 && (c10703i = this.f42763a) != null) {
            float f11 = this.f42754F2;
            float fM12839a = choreographerFrameCallbackC5361d.m12839a();
            this.f42754F2 = fM12839a;
            if (Math.abs(fM12839a - f11) * c10703i.m20027b() >= 50.0f) {
                m20059t(choreographerFrameCallbackC5361d.m12839a());
            }
        }
        if (this.f42767e) {
            try {
                if (this.f42776o2) {
                    m20051l(canvas, c3959e);
                } else {
                    m20046g(canvas);
                }
            } catch (Throwable unused2) {
                AbstractC5359b.f24815a.getClass();
                EnumC10687a enumC10687a5 = AbstractC10693d.f42680a;
            }
        } else if (this.f42776o2) {
            m20051l(canvas, c3959e);
        } else {
            m20046g(canvas);
        }
        this.f42750B2 = false;
        if (z9) {
            semaphore.release();
            if (c3959e.f20612H == choreographerFrameCallbackC5361d.m12839a()) {
                return;
            }
            threadPoolExecutor.execute(runnableC10523f1);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m20045e() {
        C10703i c10703i = this.f42763a;
        if (c10703i == null) {
            return;
        }
        EnumC10700g0 enumC10700g0 = this.f42775n2;
        int i11 = c10703i.f42711o;
        enumC10700g0.getClass();
        int i12 = AbstractC10698f0.f42694a[enumC10700g0.ordinal()];
        boolean z9 = false;
        if (i12 != 1 && (i12 == 2 || i11 > 4)) {
            z9 = true;
        }
        this.f42776o2 = z9;
    }

    /* JADX INFO: renamed from: g */
    public final void m20046g(Canvas canvas) {
        C3959e c3959e = this.f42769h2;
        C10703i c10703i = this.f42763a;
        if (c3959e == null || c10703i == null) {
            return;
        }
        Matrix matrix = this.f42777p2;
        matrix.reset();
        Rect bounds = getBounds();
        if (!bounds.isEmpty()) {
            matrix.preScale(bounds.width() / c10703i.f42707k.width(), bounds.height() / c10703i.f42707k.height());
            matrix.preTranslate(bounds.left, bounds.top);
        }
        c3959e.mo11386e(canvas, matrix, this.f42770i2);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f42770i2;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        C10703i c10703i = this.f42763a;
        if (c10703i == null) {
            return -1;
        }
        return c10703i.f42707k.height();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        C10703i c10703i = this.f42763a;
        if (c10703i == null) {
            return -1;
        }
        return c10703i.f42707k.width();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    /* JADX INFO: renamed from: h */
    public final C0179d m20047h() {
        if (getCallback() == null) {
            return null;
        }
        if (this.f42757M == null) {
            C0179d c0179d = new C0179d(getCallback());
            this.f42757M = c0179d;
            String str = this.f42760X;
            if (str != null) {
                c0179d.f527f = str;
            }
        }
        return this.f42757M;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m20048i() {
        ChoreographerFrameCallbackC5361d choreographerFrameCallbackC5361d = this.f42764b;
        if (choreographerFrameCallbackC5361d == null) {
            return false;
        }
        return choreographerFrameCallbackC5361d.f24825Y;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        if (this.f42750B2) {
            return;
        }
        this.f42750B2 = true;
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return m20048i();
    }

    /* JADX INFO: renamed from: j */
    public final void m20049j() {
        this.f42780s.clear();
        ChoreographerFrameCallbackC5361d choreographerFrameCallbackC5361d = this.f42764b;
        choreographerFrameCallbackC5361d.m12845g(true);
        Iterator it = choreographerFrameCallbackC5361d.f24829c.iterator();
        while (it.hasNext()) {
            ((Animator.AnimatorPauseListener) it.next()).onAnimationPause(choreographerFrameCallbackC5361d);
        }
        if (isVisible()) {
            return;
        }
        this.f42768f = EnumC10717v.NONE;
    }

    /* JADX INFO: renamed from: k */
    public final void m20050k() {
        if (this.f42769h2 == null) {
            this.f42780s.add(new C10715t(this, 1));
            return;
        }
        m20045e();
        boolean zM20042b = m20042b();
        ChoreographerFrameCallbackC5361d choreographerFrameCallbackC5361d = this.f42764b;
        if (zM20042b || choreographerFrameCallbackC5361d.getRepeatCount() == 0) {
            if (isVisible()) {
                choreographerFrameCallbackC5361d.f24825Y = true;
                boolean zM12842d = choreographerFrameCallbackC5361d.m12842d();
                Iterator it = choreographerFrameCallbackC5361d.f24828b.iterator();
                while (it.hasNext()) {
                    ((Animator.AnimatorListener) it.next()).onAnimationStart(choreographerFrameCallbackC5361d, zM12842d);
                }
                choreographerFrameCallbackC5361d.m12846i((int) (choreographerFrameCallbackC5361d.m12842d() ? choreographerFrameCallbackC5361d.m12840b() : choreographerFrameCallbackC5361d.m12841c()));
                choreographerFrameCallbackC5361d.f24832f = 0L;
                choreographerFrameCallbackC5361d.f24821L = 0;
                if (choreographerFrameCallbackC5361d.f24825Y) {
                    choreographerFrameCallbackC5361d.m12845g(false);
                    Choreographer.getInstance().postFrameCallback(choreographerFrameCallbackC5361d);
                }
                this.f42768f = EnumC10717v.NONE;
            } else {
                this.f42768f = EnumC10717v.PLAY;
            }
        }
        if (m20042b()) {
            return;
        }
        Iterator it2 = f42747G2.iterator();
        C0174i c0174iM20029d = null;
        while (it2.hasNext()) {
            c0174iM20029d = this.f42763a.m20029d((String) it2.next());
            if (c0174iM20029d != null) {
                break;
            }
        }
        if (c0174iM20029d != null) {
            m20053n((int) c0174iM20029d.f502b);
        } else {
            m20053n((int) (choreographerFrameCallbackC5361d.f24830d < 0.0f ? choreographerFrameCallbackC5361d.m12841c() : choreographerFrameCallbackC5361d.m12840b()));
        }
        choreographerFrameCallbackC5361d.m12845g(true);
        choreographerFrameCallbackC5361d.m12843e(choreographerFrameCallbackC5361d.m12842d());
        if (isVisible()) {
            return;
        }
        this.f42768f = EnumC10717v.NONE;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x00d5  */
    /* JADX INFO: renamed from: l */
    public final void m20051l(Canvas canvas, C3959e c3959e) {
        boolean z9;
        if (this.f42763a == null || c3959e == null) {
            return;
        }
        if (this.f42779r2 == null) {
            this.f42779r2 = new Canvas();
            this.f42787y2 = new RectF();
            this.f42788z2 = new Matrix();
            this.f42749A2 = new Matrix();
            this.f42781s2 = new Rect();
            this.f42782t2 = new RectF();
            this.f42783u2 = new C3967m();
            this.f42784v2 = new Rect();
            this.f42785w2 = new Rect();
            this.f42786x2 = new RectF();
        }
        canvas.getMatrix(this.f42788z2);
        canvas.getClipBounds(this.f42781s2);
        Rect rect = this.f42781s2;
        this.f42782t2.set(rect.left, rect.top, rect.right, rect.bottom);
        this.f42788z2.mapRect(this.f42782t2);
        m20040f(this.f42782t2, this.f42781s2);
        if (this.f42759V1) {
            this.f42787y2.set(0.0f, 0.0f, getIntrinsicWidth(), getIntrinsicHeight());
        } else {
            c3959e.mo11384c(this.f42787y2, null, false);
        }
        this.f42788z2.mapRect(this.f42787y2);
        Rect bounds = getBounds();
        float fWidth = bounds.width() / getIntrinsicWidth();
        float fHeight = bounds.height() / getIntrinsicHeight();
        RectF rectF = this.f42787y2;
        rectF.set(rectF.left * fWidth, rectF.top * fHeight, rectF.right * fWidth, rectF.bottom * fHeight);
        Drawable.Callback callback = getCallback();
        if (callback instanceof View) {
            ViewParent parent = ((View) callback).getParent();
            if (parent instanceof ViewGroup) {
                z9 = !((ViewGroup) parent).getClipChildren();
            } else {
                z9 = false;
            }
        } else {
            z9 = false;
        }
        if (!z9) {
            RectF rectF2 = this.f42787y2;
            Rect rect2 = this.f42781s2;
            rectF2.intersect(rect2.left, rect2.top, rect2.right, rect2.bottom);
        }
        int iCeil = (int) Math.ceil(this.f42787y2.width());
        int iCeil2 = (int) Math.ceil(this.f42787y2.height());
        if (iCeil <= 0 || iCeil2 <= 0) {
            return;
        }
        Bitmap bitmap = this.f42778q2;
        if (bitmap == null || bitmap.getWidth() < iCeil || this.f42778q2.getHeight() < iCeil2) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iCeil, iCeil2, Bitmap.Config.ARGB_8888);
            this.f42778q2 = bitmapCreateBitmap;
            this.f42779r2.setBitmap(bitmapCreateBitmap);
            this.f42750B2 = true;
        } else if (this.f42778q2.getWidth() > iCeil || this.f42778q2.getHeight() > iCeil2) {
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(this.f42778q2, 0, 0, iCeil, iCeil2);
            this.f42778q2 = bitmapCreateBitmap2;
            this.f42779r2.setBitmap(bitmapCreateBitmap2);
            this.f42750B2 = true;
        }
        if (this.f42750B2) {
            Matrix matrix = this.f42788z2;
            Matrix matrix2 = this.f42777p2;
            matrix2.set(matrix);
            matrix2.preScale(fWidth, fHeight);
            RectF rectF3 = this.f42787y2;
            matrix2.postTranslate(-rectF3.left, -rectF3.top);
            this.f42778q2.eraseColor(0);
            c3959e.mo11386e(this.f42779r2, matrix2, this.f42770i2);
            this.f42788z2.invert(this.f42749A2);
            this.f42749A2.mapRect(this.f42786x2, this.f42787y2);
            m20040f(this.f42786x2, this.f42785w2);
        }
        this.f42784v2.set(0, 0, iCeil, iCeil2);
        canvas.drawBitmap(this.f42778q2, this.f42784v2, this.f42785w2, this.f42783u2);
    }

    /* JADX INFO: renamed from: m */
    public final void m20052m() {
        if (this.f42769h2 == null) {
            this.f42780s.add(new C10715t(this, 0));
            return;
        }
        m20045e();
        boolean zM20042b = m20042b();
        ChoreographerFrameCallbackC5361d choreographerFrameCallbackC5361d = this.f42764b;
        if (zM20042b || choreographerFrameCallbackC5361d.getRepeatCount() == 0) {
            if (isVisible()) {
                choreographerFrameCallbackC5361d.f24825Y = true;
                choreographerFrameCallbackC5361d.m12845g(false);
                Choreographer.getInstance().postFrameCallback(choreographerFrameCallbackC5361d);
                choreographerFrameCallbackC5361d.f24832f = 0L;
                if (choreographerFrameCallbackC5361d.m12842d() && choreographerFrameCallbackC5361d.f24820H == choreographerFrameCallbackC5361d.m12841c()) {
                    choreographerFrameCallbackC5361d.m12846i(choreographerFrameCallbackC5361d.m12840b());
                } else if (!choreographerFrameCallbackC5361d.m12842d() && choreographerFrameCallbackC5361d.f24820H == choreographerFrameCallbackC5361d.m12840b()) {
                    choreographerFrameCallbackC5361d.m12846i(choreographerFrameCallbackC5361d.m12841c());
                }
                Iterator it = choreographerFrameCallbackC5361d.f24829c.iterator();
                while (it.hasNext()) {
                    ((Animator.AnimatorPauseListener) it.next()).onAnimationResume(choreographerFrameCallbackC5361d);
                }
                this.f42768f = EnumC10717v.NONE;
            } else {
                this.f42768f = EnumC10717v.RESUME;
            }
        }
        if (m20042b()) {
            return;
        }
        m20053n((int) (choreographerFrameCallbackC5361d.f24830d < 0.0f ? choreographerFrameCallbackC5361d.m12841c() : choreographerFrameCallbackC5361d.m12840b()));
        choreographerFrameCallbackC5361d.m12845g(true);
        choreographerFrameCallbackC5361d.m12843e(choreographerFrameCallbackC5361d.m12842d());
        if (isVisible()) {
            return;
        }
        this.f42768f = EnumC10717v.NONE;
    }

    /* JADX INFO: renamed from: n */
    public final void m20053n(int i11) {
        if (this.f42763a != null) {
            this.f42764b.m12846i(i11);
        } else {
            this.f42780s.add(new C10711p(this, i11, 2));
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m20054o(int i11) {
        if (this.f42763a == null) {
            this.f42780s.add(new C10711p(this, i11, 0));
        } else {
            ChoreographerFrameCallbackC5361d choreographerFrameCallbackC5361d = this.f42764b;
            choreographerFrameCallbackC5361d.m12847k(choreographerFrameCallbackC5361d.f24822M, i11 + 0.99f);
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m20055p(String str) {
        C10703i c10703i = this.f42763a;
        if (c10703i == null) {
            this.f42780s.add(new C10710o(this, str, 1));
        } else {
            C0174i c0174iM20029d = c10703i.m20029d(str);
            if (c0174iM20029d == null) {
                throw new IllegalArgumentException(AbstractC2834b.m8493j("Cannot find marker with name ", str, "."));
            }
            m20054o((int) (c0174iM20029d.f502b + c0174iM20029d.f503c));
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m20056q(String str) {
        C10703i c10703i = this.f42763a;
        ArrayList arrayList = this.f42780s;
        if (c10703i == null) {
            arrayList.add(new C10710o(this, str, 0));
            return;
        }
        C0174i c0174iM20029d = c10703i.m20029d(str);
        if (c0174iM20029d == null) {
            throw new IllegalArgumentException(AbstractC2834b.m8493j("Cannot find marker with name ", str, "."));
        }
        int i11 = (int) c0174iM20029d.f502b;
        int i12 = ((int) c0174iM20029d.f503c) + i11;
        if (this.f42763a == null) {
            arrayList.add(new C10714s(this, i11, i12));
        } else {
            this.f42764b.m12847k(i11, i12 + 0.99f);
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m20057r(int i11) {
        if (this.f42763a == null) {
            this.f42780s.add(new C10711p(this, i11, 1));
        } else {
            ChoreographerFrameCallbackC5361d choreographerFrameCallbackC5361d = this.f42764b;
            choreographerFrameCallbackC5361d.m12847k(i11, (int) choreographerFrameCallbackC5361d.f24823Q);
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m20058s(String str) {
        C10703i c10703i = this.f42763a;
        if (c10703i == null) {
            this.f42780s.add(new C10710o(this, str, 2));
        } else {
            C0174i c0174iM20029d = c10703i.m20029d(str);
            if (c0174iM20029d == null) {
                throw new IllegalArgumentException(AbstractC2834b.m8493j("Cannot find marker with name ", str, "."));
            }
            m20057r((int) c0174iM20029d.f502b);
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j11) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.scheduleDrawable(this, runnable, j11);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i11) {
        this.f42770i2 = i11;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        AbstractC5359b.m12837b("Use addColorFilter instead.");
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z9, boolean z11) {
        boolean zIsVisible = isVisible();
        boolean visible = super.setVisible(z9, z11);
        if (z9) {
            EnumC10717v enumC10717v = this.f42768f;
            if (enumC10717v == EnumC10717v.PLAY) {
                m20050k();
                return visible;
            }
            if (enumC10717v == EnumC10717v.RESUME) {
                m20052m();
                return visible;
            }
        } else {
            if (this.f42764b.f24825Y) {
                m20049j();
                this.f42768f = EnumC10717v.RESUME;
                return visible;
            }
            if (zIsVisible) {
                this.f42768f = EnumC10717v.NONE;
            }
        }
        return visible;
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        Drawable.Callback callback = getCallback();
        if ((callback instanceof View) && ((View) callback).isInEditMode()) {
            return;
        }
        m20050k();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.f42780s.clear();
        ChoreographerFrameCallbackC5361d choreographerFrameCallbackC5361d = this.f42764b;
        choreographerFrameCallbackC5361d.m12845g(true);
        choreographerFrameCallbackC5361d.m12843e(choreographerFrameCallbackC5361d.m12842d());
        if (isVisible()) {
            return;
        }
        this.f42768f = EnumC10717v.NONE;
    }

    /* JADX INFO: renamed from: t */
    public final void m20059t(float f11) {
        C10703i c10703i = this.f42763a;
        if (c10703i == null) {
            this.f42780s.add(new C10713r(this, f11, 2));
        } else {
            EnumC10687a enumC10687a = AbstractC10693d.f42680a;
            this.f42764b.m12846i(AbstractC5363f.m12852e(c10703i.f42708l, c10703i.f42709m, f11));
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.unscheduleDrawable(this, runnable);
    }
}
