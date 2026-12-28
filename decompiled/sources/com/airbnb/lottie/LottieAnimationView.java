package com.airbnb.lottie;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import az.C0948c;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.ocr.AbstractC2834b;
import java.io.ByteArrayInputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;
import p008a7.CallableC0148o0;
import p009a8.C0171f;
import p010a9.C0179d;
import p087d8.C3959e;
import p143f9.C4679l;
import p188h8.AbstractC5363f;
import p188h8.AbstractC5364g;
import p188h8.ChoreographerFrameCallbackC5361d;
import p213i7.CallableC5651e;
import p491v.RunnableC10523f1;
import p498v7.AbstractC10689b;
import p498v7.AbstractC10693d;
import p498v7.AbstractC10696e0;
import p498v7.AbstractC10704i0;
import p498v7.AbstractC10709n;
import p498v7.C10688a0;
import p498v7.C10692c0;
import p498v7.C10694d0;
import p498v7.C10695e;
import p498v7.C10697f;
import p498v7.C10701h;
import p498v7.C10702h0;
import p498v7.C10703i;
import p498v7.C10713r;
import p498v7.C10718w;
import p498v7.CallableC10705j;
import p498v7.CallableC10706k;
import p498v7.EnumC10687a;
import p498v7.EnumC10699g;
import p498v7.EnumC10700g0;
import p498v7.EnumC10717v;
import p498v7.InterfaceC10691c;
import p498v7.InterfaceC10716u;
import p498v7.InterfaceC10720y;
import p498v7.InterfaceC10721z;
import p522w9.AbstractC11411yc;
import p607z7.C13068a;

/* JADX INFO: loaded from: classes.dex */
public class LottieAnimationView extends AppCompatImageView {

    /* JADX INFO: renamed from: i2 */
    public static final C10695e f6753i2 = new C10695e();

    /* JADX INFO: renamed from: H */
    public boolean f6754H;

    /* JADX INFO: renamed from: L */
    public boolean f6755L;

    /* JADX INFO: renamed from: M */
    public boolean f6756M;

    /* JADX INFO: renamed from: Q */
    public final HashSet f6757Q;

    /* JADX INFO: renamed from: V1 */
    public final HashSet f6758V1;

    /* JADX INFO: renamed from: a */
    public final C10701h f6759a;

    /* JADX INFO: renamed from: b */
    public final C10701h f6760b;

    /* JADX INFO: renamed from: c */
    public InterfaceC10720y f6761c;

    /* JADX INFO: renamed from: d */
    public int f6762d;

    /* JADX INFO: renamed from: e */
    public final C10718w f6763e;

    /* JADX INFO: renamed from: f */
    public String f6764f;

    /* JADX INFO: renamed from: h2 */
    public C10692c0 f6765h2;

    /* JADX INFO: renamed from: s */
    public int f6766s;

    public LottieAnimationView(Context context) throws Throwable {
        super(context);
        this.f6759a = new C10701h(this, 1);
        this.f6760b = new C10701h(this, 0);
        this.f6762d = 0;
        this.f6763e = new C10718w();
        this.f6754H = false;
        this.f6755L = false;
        this.f6756M = true;
        this.f6757Q = new HashSet();
        this.f6758V1 = new HashSet();
        m3557c(null, R.attr.lottieAnimationViewStyle);
    }

    private void setCompositionTask(C10692c0 c10692c0) {
        C10688a0 c10688a0 = c10692c0.f42679d;
        C10718w c10718w = this.f6763e;
        if (c10688a0 != null && c10718w == getDrawable() && c10718w.f42763a == c10688a0.f42672a) {
            return;
        }
        this.f6757Q.add(EnumC10699g.SET_ANIMATION);
        this.f6763e.m20044d();
        m3556b();
        c10692c0.m20023b(this.f6759a);
        c10692c0.m20022a(this.f6760b);
        this.f6765h2 = c10692c0;
    }

    /* JADX INFO: renamed from: a */
    public final void m3555a() {
        this.f6755L = false;
        this.f6757Q.add(EnumC10699g.PLAY_OPTION);
        C10718w c10718w = this.f6763e;
        c10718w.f42780s.clear();
        c10718w.f42764b.cancel();
        if (c10718w.isVisible()) {
            return;
        }
        c10718w.f42768f = EnumC10717v.NONE;
    }

    /* JADX INFO: renamed from: b */
    public final void m3556b() {
        C10692c0 c10692c0 = this.f6765h2;
        if (c10692c0 != null) {
            C10701h c10701h = this.f6759a;
            synchronized (c10692c0) {
                c10692c0.f42676a.remove(c10701h);
            }
            C10692c0 c10692c1 = this.f6765h2;
            C10701h c10701h2 = this.f6760b;
            synchronized (c10692c1) {
                c10692c1.f42677b.remove(c10701h2);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m3557c(AttributeSet attributeSet, int i11) throws Throwable {
        String string;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, AbstractC10696e0.f42686a, i11, 0);
        this.f6756M = typedArrayObtainStyledAttributes.getBoolean(2, true);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(14);
        boolean zHasValue2 = typedArrayObtainStyledAttributes.hasValue(9);
        boolean zHasValue3 = typedArrayObtainStyledAttributes.hasValue(19);
        if (zHasValue && zHasValue2) {
            throw new IllegalArgumentException("lottie_rawRes and lottie_fileName cannot be used at the same time. Please use only one at once.");
        }
        if (zHasValue) {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(14, 0);
            if (resourceId != 0) {
                setAnimation(resourceId);
            }
        } else if (zHasValue2) {
            String string2 = typedArrayObtainStyledAttributes.getString(9);
            if (string2 != null) {
                setAnimation(string2);
            }
        } else if (zHasValue3 && (string = typedArrayObtainStyledAttributes.getString(19)) != null) {
            setAnimationFromUrl(string);
        }
        setFallbackResource(typedArrayObtainStyledAttributes.getResourceId(8, 0));
        if (typedArrayObtainStyledAttributes.getBoolean(1, false)) {
            this.f6755L = true;
        }
        boolean z9 = typedArrayObtainStyledAttributes.getBoolean(12, false);
        C10718w c10718w = this.f6763e;
        if (z9) {
            c10718w.f42764b.setRepeatCount(-1);
        }
        if (typedArrayObtainStyledAttributes.hasValue(17)) {
            setRepeatMode(typedArrayObtainStyledAttributes.getInt(17, 1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(16)) {
            setRepeatCount(typedArrayObtainStyledAttributes.getInt(16, -1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(18)) {
            setSpeed(typedArrayObtainStyledAttributes.getFloat(18, 1.0f));
        }
        if (typedArrayObtainStyledAttributes.hasValue(4)) {
            setClipToCompositionBounds(typedArrayObtainStyledAttributes.getBoolean(4, true));
        }
        if (typedArrayObtainStyledAttributes.hasValue(3)) {
            setClipTextToBoundingBox(typedArrayObtainStyledAttributes.getBoolean(3, false));
        }
        if (typedArrayObtainStyledAttributes.hasValue(6)) {
            setDefaultFontFileExtension(typedArrayObtainStyledAttributes.getString(6));
        }
        setImageAssetsFolder(typedArrayObtainStyledAttributes.getString(11));
        boolean zHasValue4 = typedArrayObtainStyledAttributes.hasValue(13);
        float f11 = typedArrayObtainStyledAttributes.getFloat(13, 0.0f);
        if (zHasValue4) {
            this.f6757Q.add(EnumC10699g.SET_PROGRESS);
        }
        c10718w.m20059t(f11);
        boolean z11 = typedArrayObtainStyledAttributes.getBoolean(7, false);
        if (c10718w.f42761Y != z11) {
            c10718w.f42761Y = z11;
            if (c10718w.f42763a != null) {
                c10718w.m20043c();
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(5)) {
            c10718w.m20041a(new C0171f("**"), InterfaceC10721z.f42800F, new C4679l(new C10702h0(AbstractC11411yc.m20680a(getContext(), typedArrayObtainStyledAttributes.getResourceId(5, -1)).getDefaultColor(), PorterDuff.Mode.SRC_ATOP)));
        }
        if (typedArrayObtainStyledAttributes.hasValue(15)) {
            EnumC10700g0 enumC10700g0 = EnumC10700g0.AUTOMATIC;
            int iOrdinal = typedArrayObtainStyledAttributes.getInt(15, enumC10700g0.ordinal());
            if (iOrdinal >= EnumC10700g0.values().length) {
                iOrdinal = enumC10700g0.ordinal();
            }
            setRenderMode(EnumC10700g0.values()[iOrdinal]);
        }
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            EnumC10687a enumC10687a = EnumC10687a.AUTOMATIC;
            int iOrdinal2 = typedArrayObtainStyledAttributes.getInt(0, enumC10687a.ordinal());
            if (iOrdinal2 >= EnumC10700g0.values().length) {
                iOrdinal2 = enumC10687a.ordinal();
            }
            setAsyncUpdates(EnumC10687a.values()[iOrdinal2]);
        }
        setIgnoreDisabledSystemAnimations(typedArrayObtainStyledAttributes.getBoolean(10, false));
        if (typedArrayObtainStyledAttributes.hasValue(20)) {
            setUseCompositionFrameRate(typedArrayObtainStyledAttributes.getBoolean(20, false));
        }
        typedArrayObtainStyledAttributes.recycle();
        Context context = getContext();
        C0948c c0948c = AbstractC5364g.f24836a;
        c10718w.f42765c = Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f) != 0.0f;
    }

    /* JADX INFO: renamed from: d */
    public final void m3558d() {
        this.f6757Q.add(EnumC10699g.PLAY_OPTION);
        this.f6763e.m20050k();
    }

    public EnumC10687a getAsyncUpdates() {
        EnumC10687a enumC10687a = this.f6763e.f42751C2;
        return enumC10687a != null ? enumC10687a : AbstractC10693d.f42680a;
    }

    public boolean getAsyncUpdatesEnabled() {
        EnumC10687a enumC10687a = this.f6763e.f42751C2;
        if (enumC10687a == null) {
            enumC10687a = AbstractC10693d.f42680a;
        }
        return enumC10687a == EnumC10687a.ENABLED;
    }

    public boolean getClipTextToBoundingBox() {
        return this.f6763e.f42774m2;
    }

    public boolean getClipToCompositionBounds() {
        return this.f6763e.f42759V1;
    }

    public C10703i getComposition() {
        Drawable drawable = getDrawable();
        C10718w c10718w = this.f6763e;
        if (drawable == c10718w) {
            return c10718w.f42763a;
        }
        return null;
    }

    public long getDuration() {
        C10703i composition = getComposition();
        if (composition != null) {
            return (long) composition.m20027b();
        }
        return 0L;
    }

    public int getFrame() {
        return (int) this.f6763e.f42764b.f24820H;
    }

    public String getImageAssetsFolder() {
        return this.f6763e.f42756L;
    }

    public boolean getMaintainOriginalImageBounds() {
        return this.f6763e.f42762Z;
    }

    public float getMaxFrame() {
        return this.f6763e.f42764b.m12840b();
    }

    public float getMinFrame() {
        return this.f6763e.f42764b.m12841c();
    }

    public C10694d0 getPerformanceTracker() {
        C10703i c10703i = this.f6763e.f42763a;
        if (c10703i != null) {
            return c10703i.f42697a;
        }
        return null;
    }

    public float getProgress() {
        return this.f6763e.f42764b.m12839a();
    }

    public EnumC10700g0 getRenderMode() {
        return this.f6763e.f42776o2 ? EnumC10700g0.SOFTWARE : EnumC10700g0.HARDWARE;
    }

    public int getRepeatCount() {
        return this.f6763e.f42764b.getRepeatCount();
    }

    public int getRepeatMode() {
        return this.f6763e.f42764b.getRepeatMode();
    }

    public float getSpeed() {
        return this.f6763e.f42764b.f24830d;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        Drawable drawable = getDrawable();
        if (drawable instanceof C10718w) {
            if ((((C10718w) drawable).f42776o2 ? EnumC10700g0.SOFTWARE : EnumC10700g0.HARDWARE) == EnumC10700g0.SOFTWARE) {
                this.f6763e.invalidateSelf();
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Drawable drawable2 = getDrawable();
        C10718w c10718w = this.f6763e;
        if (drawable2 == c10718w) {
            super.invalidateDrawable(c10718w);
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isInEditMode() || !this.f6755L) {
            return;
        }
        this.f6763e.m20050k();
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        int i11;
        if (!(parcelable instanceof C10697f)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C10697f c10697f = (C10697f) parcelable;
        super.onRestoreInstanceState(c10697f.getSuperState());
        this.f6764f = c10697f.f42687a;
        EnumC10699g enumC10699g = EnumC10699g.SET_ANIMATION;
        HashSet hashSet = this.f6757Q;
        if (!hashSet.contains(enumC10699g) && !TextUtils.isEmpty(this.f6764f)) {
            setAnimation(this.f6764f);
        }
        this.f6766s = c10697f.f42688b;
        if (!hashSet.contains(enumC10699g) && (i11 = this.f6766s) != 0) {
            setAnimation(i11);
        }
        if (!hashSet.contains(EnumC10699g.SET_PROGRESS)) {
            this.f6763e.m20059t(c10697f.f42689c);
        }
        if (!hashSet.contains(EnumC10699g.PLAY_OPTION) && c10697f.f42690d) {
            m3558d();
        }
        if (!hashSet.contains(EnumC10699g.SET_IMAGE_ASSETS)) {
            setImageAssetsFolder(c10697f.f42691e);
        }
        if (!hashSet.contains(EnumC10699g.SET_REPEAT_MODE)) {
            setRepeatMode(c10697f.f42692f);
        }
        if (hashSet.contains(EnumC10699g.SET_REPEAT_COUNT)) {
            return;
        }
        setRepeatCount(c10697f.f42693s);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        boolean z9;
        C10697f c10697f = new C10697f(super.onSaveInstanceState());
        c10697f.f42687a = this.f6764f;
        c10697f.f42688b = this.f6766s;
        C10718w c10718w = this.f6763e;
        ChoreographerFrameCallbackC5361d choreographerFrameCallbackC5361d = c10718w.f42764b;
        ChoreographerFrameCallbackC5361d choreographerFrameCallbackC5361d2 = c10718w.f42764b;
        c10697f.f42689c = choreographerFrameCallbackC5361d.m12839a();
        if (c10718w.isVisible()) {
            z9 = choreographerFrameCallbackC5361d2.f24825Y;
        } else {
            EnumC10717v enumC10717v = c10718w.f42768f;
            z9 = enumC10717v == EnumC10717v.PLAY || enumC10717v == EnumC10717v.RESUME;
        }
        c10697f.f42690d = z9;
        c10697f.f42691e = c10718w.f42756L;
        c10697f.f42692f = choreographerFrameCallbackC5361d2.getRepeatMode();
        c10697f.f42693s = choreographerFrameCallbackC5361d2.getRepeatCount();
        return c10697f;
    }

    public void setAnimation(final int i11) {
        C10692c0 c10692c0M20030a;
        this.f6766s = i11;
        final String str = null;
        this.f6764f = null;
        if (isInEditMode()) {
            c10692c0M20030a = new C10692c0(new CallableC5651e(i11, 1, this), true);
        } else if (this.f6756M) {
            Context context = getContext();
            final String strM20039j = AbstractC10709n.m20039j(context, i11);
            final WeakReference weakReference = new WeakReference(context);
            final Context applicationContext = context.getApplicationContext();
            c10692c0M20030a = AbstractC10709n.m20030a(strM20039j, new Callable() { // from class: v7.m
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Context context2 = (Context) weakReference.get();
                    if (context2 == null) {
                        context2 = applicationContext;
                    }
                    return AbstractC10709n.m20034e(context2, i11, strM20039j);
                }
            }, null);
        } else {
            Context context2 = getContext();
            HashMap map = AbstractC10709n.f42725a;
            final WeakReference weakReference2 = new WeakReference(context2);
            final Context applicationContext2 = context2.getApplicationContext();
            c10692c0M20030a = AbstractC10709n.m20030a(null, new Callable() { // from class: v7.m
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Context context3 = (Context) weakReference2.get();
                    if (context3 == null) {
                        context3 = applicationContext2;
                    }
                    return AbstractC10709n.m20034e(context3, i11, str);
                }
            }, null);
        }
        setCompositionTask(c10692c0M20030a);
    }

    @Deprecated
    public void setAnimationFromJson(String str) {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(str.getBytes());
        setCompositionTask(AbstractC10709n.m20030a(null, new CallableC10706k(0, byteArrayInputStream), new RunnableC10523f1(1, byteArrayInputStream)));
    }

    public void setAnimationFromUrl(String str) throws Throwable {
        C10692c0 c10692c0M20030a;
        int i11 = 0;
        String str2 = null;
        if (this.f6756M) {
            Context context = getContext();
            HashMap map = AbstractC10709n.f42725a;
            String strM8492i = AbstractC2834b.m8492i("url_", str);
            c10692c0M20030a = AbstractC10709n.m20030a(strM8492i, new CallableC10705j(context, str, i11, strM8492i), null);
        } else {
            c10692c0M20030a = AbstractC10709n.m20030a(null, new CallableC10705j(getContext(), str, i11, str2), null);
        }
        setCompositionTask(c10692c0M20030a);
    }

    public void setApplyingOpacityToLayersEnabled(boolean z9) {
        this.f6763e.f42773l2 = z9;
    }

    public void setAsyncUpdates(EnumC10687a enumC10687a) {
        this.f6763e.f42751C2 = enumC10687a;
    }

    public void setCacheComposition(boolean z9) {
        this.f6756M = z9;
    }

    public void setClipTextToBoundingBox(boolean z9) {
        C10718w c10718w = this.f6763e;
        if (z9 != c10718w.f42774m2) {
            c10718w.f42774m2 = z9;
            c10718w.invalidateSelf();
        }
    }

    public void setClipToCompositionBounds(boolean z9) {
        C10718w c10718w = this.f6763e;
        if (z9 != c10718w.f42759V1) {
            c10718w.f42759V1 = z9;
            C3959e c3959e = c10718w.f42769h2;
            if (c3959e != null) {
                c3959e.f20613I = z9;
            }
            c10718w.invalidateSelf();
        }
    }

    public void setComposition(C10703i c10703i) {
        EnumC10687a enumC10687a = AbstractC10693d.f42680a;
        C10718w c10718w = this.f6763e;
        c10718w.setCallback(this);
        boolean z9 = true;
        this.f6754H = true;
        ArrayList arrayList = c10718w.f42780s;
        ChoreographerFrameCallbackC5361d choreographerFrameCallbackC5361d = c10718w.f42764b;
        if (c10718w.f42763a == c10703i) {
            z9 = false;
        } else {
            c10718w.f42750B2 = true;
            c10718w.m20044d();
            c10718w.f42763a = c10703i;
            c10718w.m20043c();
            boolean z11 = choreographerFrameCallbackC5361d.f24824X == null;
            choreographerFrameCallbackC5361d.f24824X = c10703i;
            if (z11) {
                choreographerFrameCallbackC5361d.m12847k(Math.max(choreographerFrameCallbackC5361d.f24822M, c10703i.f42708l), Math.min(choreographerFrameCallbackC5361d.f24823Q, c10703i.f42709m));
            } else {
                choreographerFrameCallbackC5361d.m12847k((int) c10703i.f42708l, (int) c10703i.f42709m);
            }
            float f11 = choreographerFrameCallbackC5361d.f24820H;
            choreographerFrameCallbackC5361d.f24820H = 0.0f;
            choreographerFrameCallbackC5361d.f24833s = 0.0f;
            choreographerFrameCallbackC5361d.m12846i((int) f11);
            choreographerFrameCallbackC5361d.m12844f();
            c10718w.m20059t(choreographerFrameCallbackC5361d.getAnimatedFraction());
            Iterator it = new ArrayList(arrayList).iterator();
            while (it.hasNext()) {
                InterfaceC10716u interfaceC10716u = (InterfaceC10716u) it.next();
                if (interfaceC10716u != null) {
                    interfaceC10716u.run();
                }
                it.remove();
            }
            arrayList.clear();
            c10703i.f42697a.f42683a = c10718w.f42771j2;
            c10718w.m20045e();
            Drawable.Callback callback = c10718w.getCallback();
            if (callback instanceof ImageView) {
                ImageView imageView = (ImageView) callback;
                imageView.setImageDrawable(null);
                imageView.setImageDrawable(c10718w);
            }
        }
        if (this.f6755L) {
            c10718w.m20050k();
        }
        this.f6754H = false;
        if (getDrawable() != c10718w || z9) {
            if (!z9) {
                boolean zM20048i = c10718w.m20048i();
                setImageDrawable(null);
                setImageDrawable(c10718w);
                if (zM20048i) {
                    c10718w.m20052m();
                }
            }
            onVisibilityChanged(this, getVisibility());
            requestLayout();
            Iterator it2 = this.f6758V1.iterator();
            if (it2.hasNext()) {
                throw AbstractC2834b.m8490g(it2);
            }
        }
    }

    public void setDefaultFontFileExtension(String str) {
        C10718w c10718w = this.f6763e;
        c10718w.f42760X = str;
        C0179d c0179dM20047h = c10718w.m20047h();
        if (c0179dM20047h != null) {
            c0179dM20047h.f527f = str;
        }
    }

    public void setFailureListener(InterfaceC10720y interfaceC10720y) {
        this.f6761c = interfaceC10720y;
    }

    public void setFallbackResource(int i11) {
        this.f6762d = i11;
    }

    public void setFontAssetDelegate(AbstractC10689b abstractC10689b) {
        C0179d c0179d = this.f6763e.f42757M;
    }

    public void setFontMap(Map<String, Typeface> map) {
        C10718w c10718w = this.f6763e;
        if (map == c10718w.f42758Q) {
            return;
        }
        c10718w.f42758Q = map;
        c10718w.invalidateSelf();
    }

    public void setFrame(int i11) {
        this.f6763e.m20053n(i11);
    }

    public void setIgnoreDisabledSystemAnimations(boolean z9) {
        this.f6763e.f42766d = z9;
    }

    public void setImageAssetDelegate(InterfaceC10691c interfaceC10691c) {
        C13068a c13068a = this.f6763e.f42755H;
    }

    public void setImageAssetsFolder(String str) {
        this.f6763e.f42756L = str;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        this.f6766s = 0;
        this.f6764f = null;
        m3556b();
        super.setImageBitmap(bitmap);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        this.f6766s = 0;
        this.f6764f = null;
        m3556b();
        super.setImageDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i11) {
        this.f6766s = 0;
        this.f6764f = null;
        m3556b();
        super.setImageResource(i11);
    }

    public void setMaintainOriginalImageBounds(boolean z9) {
        this.f6763e.f42762Z = z9;
    }

    public void setMaxFrame(int i11) {
        this.f6763e.m20054o(i11);
    }

    public void setMaxProgress(float f11) {
        C10718w c10718w = this.f6763e;
        C10703i c10703i = c10718w.f42763a;
        if (c10703i == null) {
            c10718w.f42780s.add(new C10713r(c10718w, f11, 0));
            return;
        }
        ChoreographerFrameCallbackC5361d choreographerFrameCallbackC5361d = c10718w.f42764b;
        choreographerFrameCallbackC5361d.m12847k(choreographerFrameCallbackC5361d.f24822M, AbstractC5363f.m12852e(c10703i.f42708l, c10703i.f42709m, f11));
    }

    public void setMinAndMaxFrame(String str) {
        this.f6763e.m20056q(str);
    }

    public void setMinFrame(int i11) {
        this.f6763e.m20057r(i11);
    }

    public void setMinProgress(float f11) {
        C10718w c10718w = this.f6763e;
        C10703i c10703i = c10718w.f42763a;
        if (c10703i == null) {
            c10718w.f42780s.add(new C10713r(c10718w, f11, 1));
        } else {
            c10718w.m20057r((int) AbstractC5363f.m12852e(c10703i.f42708l, c10703i.f42709m, f11));
        }
    }

    public void setOutlineMasksAndMattes(boolean z9) {
        C10718w c10718w = this.f6763e;
        if (c10718w.f42772k2 == z9) {
            return;
        }
        c10718w.f42772k2 = z9;
        C3959e c3959e = c10718w.f42769h2;
        if (c3959e != null) {
            c3959e.mo11395q(z9);
        }
    }

    public void setPerformanceTrackingEnabled(boolean z9) {
        C10718w c10718w = this.f6763e;
        c10718w.f42771j2 = z9;
        C10703i c10703i = c10718w.f42763a;
        if (c10703i != null) {
            c10703i.f42697a.f42683a = z9;
        }
    }

    public void setProgress(float f11) {
        this.f6757Q.add(EnumC10699g.SET_PROGRESS);
        this.f6763e.m20059t(f11);
    }

    public void setRenderMode(EnumC10700g0 enumC10700g0) {
        C10718w c10718w = this.f6763e;
        c10718w.f42775n2 = enumC10700g0;
        c10718w.m20045e();
    }

    public void setRepeatCount(int i11) {
        this.f6757Q.add(EnumC10699g.SET_REPEAT_COUNT);
        this.f6763e.f42764b.setRepeatCount(i11);
    }

    public void setRepeatMode(int i11) {
        this.f6757Q.add(EnumC10699g.SET_REPEAT_MODE);
        this.f6763e.f42764b.setRepeatMode(i11);
    }

    public void setSafeMode(boolean z9) {
        this.f6763e.f42767e = z9;
    }

    public void setSpeed(float f11) {
        this.f6763e.f42764b.f24830d = f11;
    }

    public void setTextDelegate(AbstractC10704i0 abstractC10704i0) {
        this.f6763e.getClass();
    }

    public void setUseCompositionFrameRate(boolean z9) {
        this.f6763e.f42764b.f24826Z = z9;
    }

    @Override // android.view.View
    public final void unscheduleDrawable(Drawable drawable) {
        C10718w c10718w;
        if (!this.f6754H && drawable == (c10718w = this.f6763e) && c10718w.m20048i()) {
            this.f6755L = false;
            c10718w.m20049j();
        } else if (!this.f6754H && (drawable instanceof C10718w)) {
            C10718w c10718w2 = (C10718w) drawable;
            if (c10718w2.m20048i()) {
                c10718w2.m20049j();
            }
        }
        super.unscheduleDrawable(drawable);
    }

    public void setMaxFrame(String str) {
        this.f6763e.m20055p(str);
    }

    public void setMinFrame(String str) {
        this.f6763e.m20058s(str);
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet);
        this.f6759a = new C10701h(this, 1);
        this.f6760b = new C10701h(this, 0);
        this.f6762d = 0;
        this.f6763e = new C10718w();
        this.f6754H = false;
        this.f6755L = false;
        this.f6756M = true;
        this.f6757Q = new HashSet();
        this.f6758V1 = new HashSet();
        m3557c(attributeSet, R.attr.lottieAnimationViewStyle);
    }

    public void setAnimation(String str) {
        C10692c0 c10692c0M20030a;
        this.f6764f = str;
        this.f6766s = 0;
        int i11 = 1;
        if (isInEditMode()) {
            c10692c0M20030a = new C10692c0(new CallableC0148o0(6, this, str), true);
        } else {
            String str2 = null;
            if (this.f6756M) {
                Context context = getContext();
                HashMap map = AbstractC10709n.f42725a;
                String strM8492i = AbstractC2834b.m8492i("asset_", str);
                c10692c0M20030a = AbstractC10709n.m20030a(strM8492i, new CallableC10705j(context.getApplicationContext(), str, i11, strM8492i), null);
            } else {
                Context context2 = getContext();
                HashMap map2 = AbstractC10709n.f42725a;
                c10692c0M20030a = AbstractC10709n.m20030a(null, new CallableC10705j(context2.getApplicationContext(), str, i11, str2), null);
            }
        }
        setCompositionTask(c10692c0M20030a);
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet, int i11) throws Throwable {
        super(context, attributeSet, i11);
        this.f6759a = new C10701h(this, 1);
        this.f6760b = new C10701h(this, 0);
        this.f6762d = 0;
        this.f6763e = new C10718w();
        this.f6754H = false;
        this.f6755L = false;
        this.f6756M = true;
        this.f6757Q = new HashSet();
        this.f6758V1 = new HashSet();
        m3557c(attributeSet, i11);
    }
}
