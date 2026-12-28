package androidx.appcompat.widget;

import android.R;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewDebug;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationUtils;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import android.view.animation.Transformation;
import android.widget.ProgressBar;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.ocr.MOCRLang;
import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import com.samsung.android.sdk.cover.ScoverState;
import com.samsung.android.sivs.p073ai.sdkcommon.language.LlmServiceConst;
import com.samsung.android.sivs.p073ai.sdkcommon.tts.TextToSpeechConst;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Locale;
import java.util.WeakHashMap;
import p083d4.AbstractC3898n0;
import p179h.AbstractC5200a;
import p276l3.C6556h;
import p449t.C9606d;
import p491v.AbstractC10518e1;
import p491v.C10496a3;
import p491v.C10502b3;
import p491v.C10508c3;
import p491v.C10514d3;
import p491v.C10604v2;
import p491v.C10619y2;
import p491v.C10624z2;
import p491v.RunnableC10609w2;
import p545x9.AbstractC11660a6;
import p545x9.AbstractC11782k8;
import p545x9.AbstractC11804m6;
import p578y9.AbstractC12736y9;

/* JADX INFO: loaded from: classes.dex */
public class SeslProgressBar extends View {

    /* JADX INFO: renamed from: d3 */
    public static final DecelerateInterpolator f1036d3 = new DecelerateInterpolator();

    /* JADX INFO: renamed from: A2 */
    public final int f1037A2;

    /* JADX INFO: renamed from: B2 */
    public final int f1038B2;

    /* JADX INFO: renamed from: C2 */
    public boolean f1039C2;

    /* JADX INFO: renamed from: D2 */
    public boolean f1040D2;

    /* JADX INFO: renamed from: E2 */
    public Transformation f1041E2;

    /* JADX INFO: renamed from: F2 */
    public AlphaAnimation f1042F2;

    /* JADX INFO: renamed from: G2 */
    public boolean f1043G2;

    /* JADX INFO: renamed from: H */
    public boolean f1044H;

    /* JADX INFO: renamed from: H2 */
    public Drawable f1045H2;

    /* JADX INFO: renamed from: I2 */
    public Drawable f1046I2;

    /* JADX INFO: renamed from: J2 */
    public Drawable f1047J2;

    /* JADX INFO: renamed from: K2 */
    public C10502b3 f1048K2;

    /* JADX INFO: renamed from: L */
    public final int f1049L;

    /* JADX INFO: renamed from: L2 */
    public int f1050L2;

    /* JADX INFO: renamed from: M */
    public int[] f1051M;

    /* JADX INFO: renamed from: M2 */
    public final boolean f1052M2;

    /* JADX INFO: renamed from: N2 */
    public Interpolator f1053N2;

    /* JADX INFO: renamed from: O2 */
    public RunnableC10609w2 f1054O2;

    /* JADX INFO: renamed from: P2 */
    public final long f1055P2;

    /* JADX INFO: renamed from: Q */
    public float[] f1056Q;

    /* JADX INFO: renamed from: Q2 */
    public boolean f1057Q2;

    /* JADX INFO: renamed from: R2 */
    public boolean f1058R2;

    /* JADX INFO: renamed from: S2 */
    public boolean f1059S2;

    /* JADX INFO: renamed from: T2 */
    public boolean f1060T2;

    /* JADX INFO: renamed from: U2 */
    public float f1061U2;

    /* JADX INFO: renamed from: V1 */
    public ValueAnimator f1062V1;

    /* JADX INFO: renamed from: V2 */
    public ObjectAnimator f1063V2;

    /* JADX INFO: renamed from: W2 */
    public final boolean f1064W2;

    /* JADX INFO: renamed from: X2 */
    public boolean f1065X2;

    /* JADX INFO: renamed from: Y2 */
    public final ArrayList f1066Y2;

    /* JADX INFO: renamed from: Z2 */
    public RunnableC10609w2 f1067Z2;

    /* JADX INFO: renamed from: a */
    public final boolean f1068a;

    /* JADX INFO: renamed from: a3 */
    public NumberFormat f1069a3;

    /* JADX INFO: renamed from: b */
    public final PathInterpolator f1070b;

    /* JADX INFO: renamed from: b3 */
    public Locale f1071b3;

    /* JADX INFO: renamed from: c */
    public int f1072c;

    /* JADX INFO: renamed from: c3 */
    public final C10604v2 f1073c3;

    /* JADX INFO: renamed from: d */
    public final float f1074d;

    /* JADX INFO: renamed from: e */
    public final boolean f1075e;

    /* JADX INFO: renamed from: f */
    public int f1076f;

    /* JADX INFO: renamed from: h2 */
    public final boolean f1077h2;

    /* JADX INFO: renamed from: i2 */
    public final boolean f1078i2;

    /* JADX INFO: renamed from: j2 */
    public final Drawable f1079j2;

    /* JADX INFO: renamed from: k2 */
    public final Drawable f1080k2;

    /* JADX INFO: renamed from: l2 */
    public final Drawable f1081l2;

    /* JADX INFO: renamed from: m2 */
    public final Drawable f1082m2;

    /* JADX INFO: renamed from: n2 */
    public final Drawable f1083n2;

    /* JADX INFO: renamed from: o2 */
    public final C10624z2 f1084o2;

    /* JADX INFO: renamed from: p2 */
    public boolean f1085p2;

    /* JADX INFO: renamed from: q2 */
    public int f1086q2;

    /* JADX INFO: renamed from: r2 */
    public int f1087r2;

    /* JADX INFO: renamed from: s */
    public int f1088s;

    /* JADX INFO: renamed from: s2 */
    public int f1089s2;

    /* JADX INFO: renamed from: t2 */
    public int f1090t2;

    /* JADX INFO: renamed from: u2 */
    public int f1091u2;

    /* JADX INFO: renamed from: v2 */
    public int f1092v2;

    /* JADX INFO: renamed from: w2 */
    public int f1093w2;

    /* JADX INFO: renamed from: x2 */
    public boolean f1094x2;

    /* JADX INFO: renamed from: y2 */
    public int f1095y2;

    /* JADX INFO: renamed from: z2 */
    public boolean f1096z2;

    public SeslProgressBar(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: a */
    public static ValueAnimator m668a(SeslProgressBar seslProgressBar, ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(2000L);
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setRepeatMode(1);
        valueAnimatorOfFloat.setInterpolator(seslProgressBar.f1070b);
        valueAnimatorOfFloat.addUpdateListener(animatorUpdateListener);
        return valueAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: f */
    public static C6556h m669f(int[] iArr, float[] fArr) {
        int i11;
        int[] iArr2 = iArr;
        float[] fArr2 = fArr;
        if (iArr2 == null) {
            return new C6556h(iArr2, fArr2);
        }
        if (iArr2.length < 2 || iArr2.length != fArr2.length) {
            return new C6556h(iArr, fArr);
        }
        int length = iArr2.length;
        int i12 = length - 1;
        int i13 = i12 * 17;
        int i14 = i13 + 1;
        int[] iArr3 = new int[i14];
        float[] fArr3 = new float[i14];
        int i15 = 0;
        for (int i16 = 0; i16 < i12; i16 = i11) {
            int i17 = i16 - 1;
            if (i17 < 0) {
                i17 = 0;
            } else if (i17 >= length) {
                i17 = i12;
            }
            int i18 = iArr2[i17];
            int i19 = iArr2[i16];
            i11 = i16 + 1;
            int i21 = iArr2[i11];
            int i22 = i16 + 2;
            if (i22 < 0) {
                i22 = 0;
            } else if (i22 >= length) {
                i22 = i12;
            }
            int i23 = iArr2[i22];
            float f11 = fArr2[i16];
            float f12 = fArr2[i11];
            int i24 = length;
            int i25 = i12;
            int i26 = 0;
            while (i26 < 17) {
                int i27 = i13;
                float f13 = i26 / 17;
                float fAlpha = Color.alpha(i18) / 255.0f;
                int i28 = i26;
                float fAlpha2 = Color.alpha(i19) / 255.0f;
                int i29 = i15;
                float fAlpha3 = Color.alpha(i21) / 255.0f;
                int i31 = i18;
                float fAlpha4 = Color.alpha(i23) / 255.0f;
                int i32 = i19;
                float fM22245d = AbstractC12736y9.m22245d(Color.red(i31) / 255.0f);
                int i33 = i11;
                float fM22245d2 = AbstractC12736y9.m22245d(Color.green(i31) / 255.0f);
                int i34 = i21;
                float fM22245d3 = AbstractC12736y9.m22245d(Color.blue(i31) / 255.0f);
                int i35 = i23;
                float fM22245d4 = AbstractC12736y9.m22245d(Color.red(i32) / 255.0f);
                float fM22245d5 = AbstractC12736y9.m22245d(Color.green(i32) / 255.0f);
                float fM22245d6 = AbstractC12736y9.m22245d(Color.blue(i32) / 255.0f);
                int[] iArr4 = iArr3;
                float fM22245d7 = AbstractC12736y9.m22245d(Color.red(i34) / 255.0f);
                float[] fArr4 = fArr3;
                float fM22245d8 = AbstractC12736y9.m22245d(Color.green(i34) / 255.0f);
                int i36 = i14;
                float fM22245d9 = AbstractC12736y9.m22245d(Color.blue(i34) / 255.0f);
                float f14 = f12;
                float fM22245d10 = AbstractC12736y9.m22245d(Color.red(i35) / 255.0f);
                float f15 = f11;
                float fM22245d11 = AbstractC12736y9.m22245d(Color.green(i35) / 255.0f);
                float fM22245d12 = AbstractC12736y9.m22245d(Color.blue(i35) / 255.0f);
                float fM22242a = AbstractC12736y9.m22242a(fAlpha, fAlpha2, fAlpha3, fAlpha4, f13);
                float fM22242a2 = AbstractC12736y9.m22242a(fM22245d, fM22245d4, fM22245d7, fM22245d10, f13);
                float fM22242a3 = AbstractC12736y9.m22242a(fM22245d2, fM22245d5, fM22245d8, fM22245d11, f13);
                float fM22242a4 = AbstractC12736y9.m22242a(fM22245d3, fM22245d6, fM22245d9, fM22245d12, f13);
                iArr4[i29] = Color.argb(Math.round(AbstractC12736y9.m22243b(fM22242a) * 255.0f), Math.round(AbstractC12736y9.m22244c(AbstractC12736y9.m22243b(fM22242a2)) * 255.0f), Math.round(AbstractC12736y9.m22244c(AbstractC12736y9.m22243b(fM22242a3)) * 255.0f), Math.round(AbstractC12736y9.m22244c(AbstractC12736y9.m22243b(fM22242a4)) * 255.0f));
                fArr4[i29] = AbstractC2834b.m8484a(f14, f15, f13, f15);
                i15 = i29 + 1;
                i26 = i28 + 1;
                f11 = f15;
                f12 = f14;
                i13 = i27;
                i18 = i31;
                i19 = i32;
                i11 = i33;
                i21 = i34;
                i23 = i35;
                iArr3 = iArr4;
                fArr3 = fArr4;
                i14 = i36;
            }
            iArr2 = iArr;
            fArr2 = fArr;
            length = i24;
            i12 = i25;
        }
        int i37 = i12;
        int i38 = i13;
        int i39 = i14;
        int[] iArr5 = iArr3;
        float[] fArr5 = fArr3;
        iArr5[i15] = iArr[i37];
        fArr5[i15] = fArr[i37];
        if (i39 != 0) {
            fArr5[0] = AbstractC12736y9.m22243b(fArr5[0]);
            int i41 = 1;
            while (true) {
                int i42 = i39;
                if (i41 >= i42) {
                    break;
                }
                float fM22243b = AbstractC12736y9.m22243b(fArr5[i41]);
                float f16 = fArr5[i41 - 1];
                if (fM22243b <= f16) {
                    fM22243b = Math.min(1.0f, f16 + 1.0E-6f);
                }
                fArr5[i41] = fM22243b;
                i41++;
                i39 = i42;
            }
            for (int i43 = i38 - 1; -1 < i43; i43--) {
                float f17 = fArr5[i43];
                float f18 = fArr5[i43 + 1];
                if (f17 >= f18) {
                    fArr5[i43] = Math.max(0.0f, f18 - 1.0E-6f);
                }
            }
            fArr5[0] = Math.max(0.0f, fArr5[0]);
            fArr5[i38] = Math.min(1.0f, fArr5[i38]);
        }
        return new C6556h(iArr5, fArr5);
    }

    /* JADX INFO: renamed from: l */
    public static boolean m670l(Drawable drawable) {
        if (!(drawable instanceof LayerDrawable)) {
            return !(drawable instanceof StateListDrawable) && (drawable instanceof BitmapDrawable);
        }
        LayerDrawable layerDrawable = (LayerDrawable) drawable;
        int numberOfLayers = layerDrawable.getNumberOfLayers();
        for (int i11 = 0; i11 < numberOfLayers; i11++) {
            if (m670l(layerDrawable.getDrawable(i11))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final void m671b() {
        C10502b3 c10502b3;
        Drawable drawable = this.f1045H2;
        if (drawable == null || (c10502b3 = this.f1048K2) == null) {
            return;
        }
        if (c10502b3.f42007c || c10502b3.f42008d) {
            Drawable drawableMutate = drawable.mutate();
            this.f1045H2 = drawableMutate;
            if (c10502b3.f42007c) {
                drawableMutate.setTintList(c10502b3.f42005a);
            }
            if (c10502b3.f42008d) {
                this.f1045H2.setTintMode(c10502b3.f42006b);
            }
            if (this.f1045H2.isStateful()) {
                this.f1045H2.setState(getDrawableState());
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m672c() {
        Drawable drawableM677i;
        C10502b3 c10502b3 = this.f1048K2;
        if ((c10502b3.f42011g || c10502b3.f42012h) && (drawableM677i = m677i(R.id.progress, true)) != null) {
            C10502b3 c10502b4 = this.f1048K2;
            if (c10502b4.f42011g) {
                drawableM677i.setTintList(c10502b4.f42009e);
            }
            C10502b3 c10502b5 = this.f1048K2;
            if (c10502b5.f42012h) {
                drawableM677i.setTintMode(c10502b5.f42010f);
            }
            if (drawableM677i.isStateful()) {
                drawableM677i.setState(getDrawableState());
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m673d() {
        Drawable drawableM677i;
        C10502b3 c10502b3 = this.f1048K2;
        if ((c10502b3.f42015k || c10502b3.f42016l) && (drawableM677i = m677i(R.id.background, false)) != null) {
            C10502b3 c10502b4 = this.f1048K2;
            if (c10502b4.f42015k) {
                drawableM677i.setTintList(c10502b4.f42013i);
            }
            C10502b3 c10502b5 = this.f1048K2;
            if (c10502b5.f42016l) {
                drawableM677i.setTintMode(c10502b5.f42014j);
            }
            if (drawableM677i.isStateful()) {
                drawableM677i.setState(getDrawableState());
            }
        }
    }

    @Override // android.view.View
    public void drawableHotspotChanged(float f11, float f12) {
        super.drawableHotspotChanged(f11, f12);
        Drawable drawable = this.f1046I2;
        if (drawable != null) {
            drawable.setHotspot(f11, f12);
        }
        Drawable drawable2 = this.f1045H2;
        if (drawable2 != null) {
            drawable2.setHotspot(f11, f12);
        }
    }

    @Override // android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        m691x();
    }

    /* JADX INFO: renamed from: e */
    public final void m674e() {
        Drawable drawableM677i;
        C10502b3 c10502b3 = this.f1048K2;
        if ((c10502b3.f42019o || c10502b3.f42020p) && (drawableM677i = m677i(R.id.secondaryProgress, false)) != null) {
            C10502b3 c10502b4 = this.f1048K2;
            if (c10502b4.f42019o) {
                drawableM677i.setTintList(c10502b4.f42017m);
            }
            C10502b3 c10502b5 = this.f1048K2;
            if (c10502b5.f42020p) {
                drawableM677i.setTintMode(c10502b5.f42018n);
            }
            if (drawableM677i.isStateful()) {
                drawableM677i.setState(getDrawableState());
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final synchronized void m675g(int i11, int i12, boolean z9, boolean z11, boolean z12) {
        try {
            int i13 = this.f1095y2;
            int i14 = this.f1093w2;
            int i15 = i13 - i14;
            float f11 = i15 > 0 ? (i12 - i14) / i15 : 0.0f;
            float f12 = i15 > 0 ? (this.f1061U2 - i14) / i15 : 0.0f;
            boolean z13 = i11 == 16908301;
            Drawable drawable = this.f1047J2;
            if (drawable != null) {
                int i16 = (int) (10000.0f * f11);
                if (drawable instanceof LayerDrawable) {
                    Drawable drawableFindDrawableByLayerId = ((LayerDrawable) drawable).findDrawableByLayerId(i11);
                    if (drawableFindDrawableByLayerId != null && canResolveLayoutDirection()) {
                        WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
                        drawableFindDrawableByLayerId.setLayoutDirection(getLayoutDirection());
                    }
                    if (drawableFindDrawableByLayerId != null) {
                        drawable = drawableFindDrawableByLayerId;
                    }
                    drawable.setLevel(i16);
                } else if (drawable instanceof StateListDrawable) {
                } else {
                    drawable.setLevel(i16);
                }
            } else {
                invalidate();
            }
            if (z13 && z12) {
                ObjectAnimator objectAnimator = this.f1063V2;
                if (objectAnimator != null && objectAnimator.isRunning()) {
                    this.f1063V2.cancel();
                }
                ObjectAnimator objectAnimator2 = this.f1063V2;
                if (objectAnimator2 == null) {
                    this.f1063V2 = ObjectAnimator.ofFloat(this, this.f1073c3, f12, f11);
                } else {
                    objectAnimator2.setFloatValues(f12, f11);
                }
                this.f1063V2.setAutoCancel(true);
                this.f1063V2.setDuration(80L);
                this.f1063V2.setInterpolator(f1036d3);
                this.f1063V2.start();
            } else {
                m685r(f11, i11);
            }
            if (z13 && z11) {
                mo680m(i12, f11, z9);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.view.View
    public CharSequence getAccessibilityClassName() {
        return ProgressBar.class.getName();
    }

    public Drawable getCurrentDrawable() {
        return this.f1047J2;
    }

    public Drawable getIndeterminateDrawable() {
        return this.f1045H2;
    }

    public ColorStateList getIndeterminateTintList() {
        C10502b3 c10502b3 = this.f1048K2;
        if (c10502b3 != null) {
            return c10502b3.f42005a;
        }
        return null;
    }

    public PorterDuff.Mode getIndeterminateTintMode() {
        C10502b3 c10502b3 = this.f1048K2;
        if (c10502b3 != null) {
            return c10502b3.f42006b;
        }
        return null;
    }

    public Interpolator getInterpolator() {
        return this.f1053N2;
    }

    @ViewDebug.ExportedProperty(category = "progress")
    public synchronized int getMax() {
        return this.f1095y2;
    }

    public int getMaxHeight() {
        return this.f1090t2;
    }

    public int getMaxWidth() {
        return this.f1087r2;
    }

    @ViewDebug.ExportedProperty(category = "progress")
    public synchronized int getMin() {
        return this.f1093w2;
    }

    public int getMinHeight() {
        return this.f1089s2;
    }

    public int getMinWidth() {
        return this.f1086q2;
    }

    public boolean getMirrorForRtl() {
        return this.f1064W2;
    }

    @Override // android.view.View
    public int getPaddingLeft() {
        Field fieldM21104c = AbstractC11804m6.m21104c("mPaddingLeft", View.class);
        if (fieldM21104c == null) {
            return 0;
        }
        Object objM21102a = AbstractC11804m6.m21102a(this, fieldM21104c);
        if (objM21102a instanceof Integer) {
            return ((Integer) objM21102a).intValue();
        }
        return 0;
    }

    @Override // android.view.View
    public int getPaddingRight() {
        Field fieldM21104c = AbstractC11804m6.m21104c("mPaddingRight", View.class);
        if (fieldM21104c == null) {
            return 0;
        }
        Object objM21102a = AbstractC11804m6.m21102a(this, fieldM21104c);
        if (objM21102a instanceof Integer) {
            return ((Integer) objM21102a).intValue();
        }
        return 0;
    }

    @ViewDebug.ExportedProperty(category = "progress")
    public synchronized int getProgress() {
        return this.f1039C2 ? 0 : this.f1091u2;
    }

    public ColorStateList getProgressBackgroundTintList() {
        C10502b3 c10502b3 = this.f1048K2;
        if (c10502b3 != null) {
            return c10502b3.f42013i;
        }
        return null;
    }

    public PorterDuff.Mode getProgressBackgroundTintMode() {
        C10502b3 c10502b3 = this.f1048K2;
        if (c10502b3 != null) {
            return c10502b3.f42014j;
        }
        return null;
    }

    public Drawable getProgressDrawable() {
        return this.f1046I2;
    }

    public ColorStateList getProgressTintList() {
        C10502b3 c10502b3 = this.f1048K2;
        if (c10502b3 != null) {
            return c10502b3.f42009e;
        }
        return null;
    }

    public PorterDuff.Mode getProgressTintMode() {
        C10502b3 c10502b3 = this.f1048K2;
        if (c10502b3 != null) {
            return c10502b3.f42010f;
        }
        return null;
    }

    @ViewDebug.ExportedProperty(category = "progress")
    public synchronized int getSecondaryProgress() {
        return this.f1039C2 ? 0 : this.f1092v2;
    }

    public ColorStateList getSecondaryProgressTintList() {
        C10502b3 c10502b3 = this.f1048K2;
        if (c10502b3 != null) {
            return c10502b3.f42017m;
        }
        return null;
    }

    public PorterDuff.Mode getSecondaryProgressTintMode() {
        C10502b3 c10502b3 = this.f1048K2;
        if (c10502b3 != null) {
            return c10502b3.f42018n;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: h */
    public void mo676h(Canvas canvas) {
        Drawable drawable = this.f1047J2;
        if (drawable != 0) {
            int iSave = canvas.save();
            if (this.f1072c != 3 && this.f1064W2 && getLayoutDirection() == 1) {
                canvas.translate(getWidth() - getPaddingRight(), getPaddingTop());
                canvas.scale(-1.0f, 1.0f);
            } else {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            long drawingTime = getDrawingTime();
            if (this.f1043G2) {
                this.f1042F2.getTransformation(drawingTime, this.f1041E2);
                float alpha = this.f1041E2.getAlpha();
                try {
                    this.f1058R2 = true;
                    drawable.setLevel((int) (alpha * 10000.0f));
                    this.f1058R2 = false;
                    WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
                    postInvalidateOnAnimation();
                } catch (Throwable th2) {
                    this.f1058R2 = false;
                    throw th2;
                }
            }
            drawable.draw(canvas);
            canvas.restoreToCount(iSave);
            if (this.f1057Q2 && (drawable instanceof Animatable)) {
                ((Animatable) drawable).start();
                this.f1057Q2 = false;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final Drawable m677i(int i11, boolean z9) {
        Drawable drawable = this.f1046I2;
        Drawable drawableFindDrawableByLayerId = null;
        if (drawable != null) {
            this.f1046I2 = drawable.mutate();
            drawableFindDrawableByLayerId = drawable instanceof LayerDrawable ? ((LayerDrawable) drawable).findDrawableByLayerId(i11) : null;
            if (z9 && drawableFindDrawableByLayerId == null) {
                return drawable;
            }
        }
        return drawableFindDrawableByLayerId;
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        if (this.f1058R2) {
            return;
        }
        if (!verifyDrawable(drawable)) {
            super.invalidateDrawable(drawable);
            return;
        }
        Rect bounds = drawable.getBounds();
        int paddingLeft = getPaddingLeft() + getScrollX();
        int paddingTop = getPaddingTop() + getScrollY();
        invalidate(bounds.left + paddingLeft, bounds.top + paddingTop, bounds.right + paddingLeft, bounds.bottom + paddingTop);
    }

    /* JADX INFO: renamed from: j */
    public final void m678j(int i11) {
        if (getResources().getDimensionPixelSize(com.samsung.android.app.smartcapture.R.dimen.sesl_progress_bar_size_small) == i11) {
            this.f1076f = getResources().getDimensionPixelSize(com.samsung.android.app.smartcapture.R.dimen.sesl_progress_circle_size_small_width);
            this.f1088s = getResources().getDimensionPixelOffset(com.samsung.android.app.smartcapture.R.dimen.sesl_progress_circle_size_small_padding);
            return;
        }
        if (getResources().getDimensionPixelSize(com.samsung.android.app.smartcapture.R.dimen.sesl_progress_bar_size_small_title) == i11) {
            this.f1076f = getResources().getDimensionPixelSize(com.samsung.android.app.smartcapture.R.dimen.sesl_progress_circle_size_small_title_width);
            this.f1088s = getResources().getDimensionPixelOffset(com.samsung.android.app.smartcapture.R.dimen.sesl_progress_circle_size_small_title_padding);
        } else if (getResources().getDimensionPixelSize(com.samsung.android.app.smartcapture.R.dimen.sesl_progress_bar_size_large) == i11) {
            this.f1076f = getResources().getDimensionPixelSize(com.samsung.android.app.smartcapture.R.dimen.sesl_progress_circle_size_large_width);
            this.f1088s = getResources().getDimensionPixelOffset(com.samsung.android.app.smartcapture.R.dimen.sesl_progress_circle_size_large_padding);
        } else if (getResources().getDimensionPixelSize(com.samsung.android.app.smartcapture.R.dimen.sesl_progress_bar_size_xlarge) == i11) {
            this.f1076f = getResources().getDimensionPixelSize(com.samsung.android.app.smartcapture.R.dimen.sesl_progress_circle_size_xlarge_width);
            this.f1088s = getResources().getDimensionPixelOffset(com.samsung.android.app.smartcapture.R.dimen.sesl_progress_circle_size_xlarge_padding);
        } else {
            this.f1076f = (getResources().getDimensionPixelSize(com.samsung.android.app.smartcapture.R.dimen.sesl_progress_circle_size_small_width) * i11) / getResources().getDimensionPixelSize(com.samsung.android.app.smartcapture.R.dimen.sesl_progress_bar_size_small);
            this.f1088s = (getResources().getDimensionPixelOffset(com.samsung.android.app.smartcapture.R.dimen.sesl_progress_circle_size_small_padding) * i11) / getResources().getDimensionPixelSize(com.samsung.android.app.smartcapture.R.dimen.sesl_progress_bar_size_small);
        }
    }

    @Override // android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f1046I2;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f1045H2;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m679k() {
        this.f1040D2 = false;
        setIndeterminate(false);
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{new C10619y2(this, true, new ColorStateList(new int[][]{new int[0]}, new int[]{getResources().getColor(this.f1068a ? com.samsung.android.app.smartcapture.R.color.sesl_progress_control_color_background_light : com.samsung.android.app.smartcapture.R.color.sesl_progress_control_color_background_dark)})), new C10619y2(this, false, new ColorStateList(new int[][]{new int[0]}, new int[]{getResources().getColor(com.samsung.android.app.smartcapture.R.color.sesl_progress_control_color_activated_light)}))});
        layerDrawable.setPaddingMode(1);
        layerDrawable.setId(0, R.id.background);
        layerDrawable.setId(1, R.id.progress);
        setProgressDrawable(layerDrawable);
    }

    /* JADX INFO: renamed from: m */
    public void mo680m(int i11, float f11, boolean z9) {
        if (((AccessibilityManager) getContext().getSystemService("accessibility")).isEnabled()) {
            RunnableC10609w2 runnableC10609w2 = this.f1067Z2;
            if (runnableC10609w2 == null) {
                this.f1067Z2 = new RunnableC10609w2(this, 0);
            } else {
                removeCallbacks(runnableC10609w2);
            }
            postDelayed(this.f1067Z2, 200L);
        }
        int i12 = this.f1092v2;
        if (i12 <= this.f1091u2 || z9) {
            return;
        }
        m682o(R.id.secondaryProgress, i12, false, false);
    }

    /* JADX INFO: renamed from: n */
    public void mo681n(float f11, int i11) {
    }

    /* JADX INFO: renamed from: o */
    public final synchronized void m682o(int i11, int i12, boolean z9, boolean z11) throws Throwable {
        SeslProgressBar seslProgressBar;
        try {
            try {
                if (this.f1055P2 == Thread.currentThread().getId()) {
                    seslProgressBar = this;
                    seslProgressBar.m675g(i11, i12, z9, true, z11);
                } else {
                    seslProgressBar = this;
                    if (seslProgressBar.f1054O2 == null) {
                        seslProgressBar.f1054O2 = new RunnableC10609w2(seslProgressBar, 1);
                    }
                    C10508c3 c10508c3 = (C10508c3) C10508c3.f42026e.mo252a();
                    if (c10508c3 == null) {
                        c10508c3 = new C10508c3();
                    }
                    c10508c3.f42027a = i11;
                    c10508c3.f42028b = i12;
                    c10508c3.f42029c = z9;
                    c10508c3.f42030d = z11;
                    seslProgressBar.f1066Y2.add(c10508c3);
                    if (seslProgressBar.f1059S2 && !seslProgressBar.f1060T2) {
                        seslProgressBar.post(seslProgressBar.f1054O2);
                        seslProgressBar.f1060T2 = true;
                    }
                }
                return;
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            throw th;
        }
        throw th;
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f1039C2) {
            m686s();
        }
        synchronized (this) {
            try {
                try {
                    int size = this.f1066Y2.size();
                    int i11 = 0;
                    while (i11 < size) {
                        C10508c3 c10508c3 = (C10508c3) this.f1066Y2.get(i11);
                        SeslProgressBar seslProgressBar = this;
                        seslProgressBar.m675g(c10508c3.f42027a, c10508c3.f42028b, c10508c3.f42029c, true, c10508c3.f42030d);
                        C10508c3.f42026e.mo254c(c10508c3);
                        i11++;
                        this = seslProgressBar;
                    }
                    SeslProgressBar seslProgressBar2 = this;
                    seslProgressBar2.f1066Y2.clear();
                    seslProgressBar2.f1059S2 = true;
                } catch (Throwable th2) {
                    th = th2;
                    Throwable th3 = th;
                    throw th3;
                }
            } catch (Throwable th4) {
                th = th4;
                SeslProgressBar seslProgressBar3 = this;
                Throwable th5 = th;
                throw th5;
            }
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        if (this.f1039C2) {
            m687t();
        } else {
            C10624z2 c10624z2 = this.f1084o2;
            if (c10624z2 != null) {
                c10624z2.f42432b.removeCallbacks(c10624z2.f42433c);
            }
            ValueAnimator valueAnimator = this.f1062V1;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.f1062V1.cancel();
            }
            ObjectAnimator objectAnimator = this.f1063V2;
            if (objectAnimator != null && objectAnimator.isRunning()) {
                this.f1063V2.cancel();
            }
        }
        RunnableC10609w2 runnableC10609w2 = this.f1054O2;
        if (runnableC10609w2 != null) {
            removeCallbacks(runnableC10609w2);
            this.f1060T2 = false;
        }
        RunnableC10609w2 runnableC10609w3 = this.f1067Z2;
        if (runnableC10609w3 != null) {
            removeCallbacks(runnableC10609w3);
        }
        super.onDetachedFromWindow();
        this.f1059S2 = false;
    }

    @Override // android.view.View
    public synchronized void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        mo676h(canvas);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setItemCount(this.f1095y2 - this.f1093w2);
        accessibilityEvent.setCurrentItemIndex(this.f1091u2);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z9;
        boolean z11;
        String string;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        synchronized (this) {
            z9 = this.f1039C2;
        }
        if (!z9) {
            accessibilityNodeInfo.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(0, getMin(), getMax(), getProgress()));
        }
        if (getStateDescription() == null) {
            synchronized (this) {
                z11 = this.f1039C2;
            }
            if (z11) {
                Context context = getContext();
                int identifier = context.getResources().getIdentifier("in_progress", TextConst.KEY_PARAM_STRING, "android");
                if (identifier > 0) {
                    try {
                        string = context.getResources().getString(identifier);
                    } catch (Resources.NotFoundException unused) {
                        string = "";
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        string = "";
                    }
                } else {
                    string = "";
                }
                accessibilityNodeInfo.setStateDescription(string);
                return;
            }
            int progress = getProgress();
            Locale locale = getResources().getConfiguration().locale;
            if (!locale.equals(this.f1071b3) || this.f1069a3 == null) {
                this.f1071b3 = locale;
                this.f1069a3 = NumberFormat.getPercentInstance(locale);
            }
            NumberFormat numberFormat = this.f1069a3;
            float max = getMax();
            float min = getMin();
            float f11 = max - min;
            accessibilityNodeInfo.setStateDescription(numberFormat.format(f11 > 0.0f ? AbstractC11660a6.m20946a((progress - min) / f11, 0.0f, 1.0f) : 0.0f));
        }
    }

    @Override // android.view.View
    public synchronized void onMeasure(int i11, int i12) {
        int iMax;
        int iMax2;
        try {
            Drawable drawable = this.f1047J2;
            if (drawable != null) {
                iMax2 = Math.max(this.f1086q2, Math.min(this.f1087r2, drawable.getIntrinsicWidth()));
                iMax = Math.max(this.f1089s2, Math.min(this.f1090t2, drawable.getIntrinsicHeight()));
            } else {
                iMax = 0;
                iMax2 = 0;
            }
            m691x();
            int paddingLeft = getPaddingLeft() + getPaddingRight() + iMax2;
            int paddingTop = getPaddingTop() + getPaddingBottom() + iMax;
            int iResolveSizeAndState = View.resolveSizeAndState(paddingLeft, i11, 0);
            int iResolveSizeAndState2 = View.resolveSizeAndState(paddingTop, i12, 0);
            if (!this.f1075e) {
                m678j((iResolveSizeAndState - getPaddingLeft()) - getPaddingRight());
            }
            if (this.f1077h2 && this.f1039C2) {
                m683p((iResolveSizeAndState - getPaddingLeft()) - getPaddingRight());
            }
            setMeasuredDimension(iResolveSizeAndState, iResolveSizeAndState2);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        C10514d3 c10514d3 = (C10514d3) parcelable;
        super.onRestoreInstanceState(c10514d3.getSuperState());
        setProgress(c10514d3.f42041a);
        setSecondaryProgress(c10514d3.f42042b);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        C10514d3 c10514d3 = new C10514d3(super.onSaveInstanceState());
        c10514d3.f42041a = this.f1091u2;
        c10514d3.f42042b = this.f1092v2;
        return c10514d3;
    }

    @Override // android.view.View
    public void onSizeChanged(int i11, int i12, int i13, int i14) {
        mo690w(i11, i12);
    }

    @Override // android.view.View
    public final void onVisibilityAggregated(boolean z9) {
        super.onVisibilityAggregated(z9);
        if (z9 != this.f1065X2) {
            this.f1065X2 = z9;
            if (!this.f1039C2) {
                boolean z11 = z9 && this.f1078i2;
                ValueAnimator valueAnimator = this.f1062V1;
                if (valueAnimator != null) {
                    if (!z11 || this.f1091u2 == 0) {
                        if (valueAnimator.isRunning()) {
                            this.f1062V1.cancel();
                        }
                    } else if (!valueAnimator.isRunning()) {
                        this.f1062V1.start();
                    }
                }
            } else if (z9) {
                m686s();
            } else {
                m687t();
            }
            Drawable drawable = this.f1047J2;
            if (drawable != null) {
                drawable.setVisible(z9, false);
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m683p(int i11) {
        if (getResources().getDimensionPixelSize(com.samsung.android.app.smartcapture.R.dimen.sesl_progress_bar_indeterminate_xsmall) >= i11) {
            setIndeterminateDrawable(this.f1079j2);
            return;
        }
        if (getResources().getDimensionPixelSize(com.samsung.android.app.smartcapture.R.dimen.sesl_progress_bar_indeterminate_small) >= i11) {
            setIndeterminateDrawable(this.f1080k2);
            return;
        }
        if (getResources().getDimensionPixelSize(com.samsung.android.app.smartcapture.R.dimen.sesl_progress_bar_indeterminate_medium) >= i11) {
            setIndeterminateDrawable(this.f1081l2);
        } else if (getResources().getDimensionPixelSize(com.samsung.android.app.smartcapture.R.dimen.sesl_progress_bar_indeterminate_large) >= i11) {
            setIndeterminateDrawable(this.f1082m2);
        } else {
            setIndeterminateDrawable(this.f1083n2);
        }
    }

    @Override // android.view.View
    public final void postInvalidate() {
        if (this.f1052M2) {
            return;
        }
        super.postInvalidate();
    }

    /* JADX INFO: renamed from: q */
    public synchronized boolean mo684q(int i11, boolean z9, boolean z11) {
        Drawable drawableFindDrawableByLayerId;
        Drawable drawableFindDrawableByLayerId2;
        try {
            if (this.f1039C2) {
                return false;
            }
            int iM20947b = AbstractC11660a6.m20947b(i11, this.f1093w2, this.f1095y2);
            int i12 = this.f1091u2;
            if (iM20947b == i12) {
                return false;
            }
            this.f1061U2 = i12;
            this.f1091u2 = iM20947b;
            ValueAnimator valueAnimator = this.f1062V1;
            if (valueAnimator != null) {
                if (valueAnimator.isRunning()) {
                    if (this.f1091u2 == 0) {
                        this.f1062V1.cancel();
                    }
                } else if (this.f1078i2 && isShown()) {
                    this.f1062V1.start();
                }
            }
            if (this.f1072c == 9 && (getProgressDrawable() instanceof LayerDrawable) && (drawableFindDrawableByLayerId2 = ((LayerDrawable) getProgressDrawable()).findDrawableByLayerId(R.id.progress)) != null && (drawableFindDrawableByLayerId2 instanceof C10496a3)) {
                C10496a3 c10496a3 = (C10496a3) drawableFindDrawableByLayerId2;
                if (z11) {
                    ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(c10496a3, c10496a3.f41994l, iM20947b);
                    objectAnimatorOfInt.setAutoCancel(true);
                    objectAnimatorOfInt.setDuration(80L);
                    objectAnimatorOfInt.setInterpolator(f1036d3);
                    objectAnimatorOfInt.start();
                } else {
                    c10496a3.f41984b = iM20947b;
                    c10496a3.invalidateSelf();
                }
                return true;
            }
            int i13 = this.f1072c;
            if ((i13 == 7 || i13 == 10) && (getProgressDrawable() instanceof LayerDrawable) && (drawableFindDrawableByLayerId = ((LayerDrawable) getProgressDrawable()).findDrawableByLayerId(R.id.progress)) != null && (drawableFindDrawableByLayerId instanceof C10619y2)) {
                C10619y2 c10619y2 = (C10619y2) drawableFindDrawableByLayerId;
                if (z11) {
                    ObjectAnimator objectAnimatorOfInt2 = ObjectAnimator.ofInt(c10619y2, c10619y2.f42421k, iM20947b);
                    objectAnimatorOfInt2.setAutoCancel(true);
                    objectAnimatorOfInt2.setDuration(80L);
                    objectAnimatorOfInt2.setInterpolator(f1036d3);
                    objectAnimatorOfInt2.start();
                } else {
                    c10619y2.f42415e = iM20947b;
                    c10619y2.f42422l.invalidate();
                }
            }
            m682o(R.id.progress, this.f1091u2, z9, z11);
            return true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m685r(float f11, int i11) {
        this.f1061U2 = f11;
        Drawable drawableFindDrawableByLayerId = this.f1047J2;
        if ((drawableFindDrawableByLayerId instanceof LayerDrawable) && (drawableFindDrawableByLayerId = ((LayerDrawable) drawableFindDrawableByLayerId).findDrawableByLayerId(i11)) == null) {
            drawableFindDrawableByLayerId = this.f1047J2;
        }
        if (drawableFindDrawableByLayerId != null) {
            drawableFindDrawableByLayerId.setLevel((int) (10000.0f * f11));
        } else {
            invalidate();
        }
        mo681n(f11, i11);
    }

    /* JADX INFO: renamed from: s */
    public final void m686s() {
        C10624z2 c10624z2;
        if (getVisibility() == 0) {
            Drawable drawable = this.f1045H2;
            if (drawable instanceof Animatable) {
                this.f1057Q2 = true;
                this.f1043G2 = false;
                if (!this.f1085p2 && (c10624z2 = this.f1084o2) != null && (drawable instanceof AnimatedVectorDrawable)) {
                    ((AnimatedVectorDrawable) drawable).registerAnimationCallback(c10624z2);
                    this.f1085p2 = true;
                }
            } else {
                this.f1043G2 = true;
                if (this.f1053N2 == null) {
                    this.f1053N2 = new LinearInterpolator();
                }
                Transformation transformation = this.f1041E2;
                if (transformation == null) {
                    this.f1041E2 = new Transformation();
                } else {
                    transformation.clear();
                }
                AlphaAnimation alphaAnimation = this.f1042F2;
                if (alphaAnimation == null) {
                    this.f1042F2 = new AlphaAnimation(0.0f, 1.0f);
                } else {
                    alphaAnimation.reset();
                }
                this.f1042F2.setRepeatMode(this.f1037A2);
                this.f1042F2.setRepeatCount(-1);
                this.f1042F2.setDuration(this.f1038B2);
                this.f1042F2.setInterpolator(this.f1053N2);
                this.f1042F2.setStartTime(-1L);
            }
            postInvalidate();
        }
    }

    public synchronized void setIndeterminate(boolean z9) {
        try {
            if (!this.f1040D2 || !this.f1039C2) {
                if (z9 != this.f1039C2) {
                    this.f1039C2 = z9;
                    if (z9) {
                        m688u(this.f1045H2);
                        m686s();
                    } else {
                        m688u(this.f1046I2);
                        m687t();
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public void setIndeterminateDrawable(Drawable drawable) {
        Drawable drawable2 = this.f1045H2;
        if (drawable2 != drawable) {
            boolean z9 = this.f1077h2;
            if (drawable2 != null) {
                if (z9) {
                    m687t();
                }
                C10624z2 c10624z2 = this.f1084o2;
                if (c10624z2 != null) {
                    Drawable drawable3 = this.f1045H2;
                    if (drawable3 instanceof AnimatedVectorDrawable) {
                        ((AnimatedVectorDrawable) drawable3).unregisterAnimationCallback(c10624z2);
                    }
                    c10624z2.f42432b.removeCallbacks(c10624z2.f42433c);
                }
                this.f1085p2 = false;
                this.f1045H2.setCallback(null);
                unscheduleDrawable(this.f1045H2);
            }
            this.f1045H2 = drawable;
            if (drawable != null) {
                drawable.setCallback(this);
                if (drawable instanceof AnimatedVectorDrawable) {
                    AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) drawable;
                    Method methodM21105d = AbstractC11804m6.m21105d(AnimatedVectorDrawable.class, "hidden_forceAnimationOnUI", new Class[0]);
                    if (methodM21105d == null) {
                        methodM21105d = AbstractC11804m6.m21105d(AnimatedVectorDrawable.class, "forceAnimationOnUI", new Class[0]);
                    }
                    if (methodM21105d != null) {
                        AbstractC11804m6.m21109h(animatedVectorDrawable, methodM21105d, new Object[0]);
                    }
                }
                WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
                drawable.setLayoutDirection(getLayoutDirection());
                if (drawable.isStateful()) {
                    drawable.setState(getDrawableState());
                }
                m671b();
            }
            if (this.f1039C2) {
                if (z9) {
                    m686s();
                }
                m688u(drawable);
                postInvalidate();
            }
        }
    }

    public void setIndeterminateDrawableTiled(Drawable drawable) {
        if (drawable != null && (drawable instanceof AnimationDrawable)) {
            AnimationDrawable animationDrawable = (AnimationDrawable) drawable;
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            AnimationDrawable animationDrawable2 = new AnimationDrawable();
            animationDrawable2.setOneShot(animationDrawable.isOneShot());
            for (int i11 = 0; i11 < numberOfFrames; i11++) {
                Drawable drawableM689v = m689v(animationDrawable.getFrame(i11), true);
                drawableM689v.setLevel(10000);
                animationDrawable2.addFrame(drawableM689v, animationDrawable.getDuration(i11));
            }
            animationDrawable2.setLevel(10000);
            drawable = animationDrawable2;
        }
        setIndeterminateDrawable(drawable);
    }

    public void setIndeterminateTintList(ColorStateList colorStateList) {
        if (this.f1048K2 == null) {
            this.f1048K2 = new C10502b3();
        }
        C10502b3 c10502b3 = this.f1048K2;
        c10502b3.f42005a = colorStateList;
        c10502b3.f42007c = true;
        m671b();
    }

    public void setIndeterminateTintMode(PorterDuff.Mode mode) {
        if (this.f1048K2 == null) {
            this.f1048K2 = new C10502b3();
        }
        C10502b3 c10502b3 = this.f1048K2;
        c10502b3.f42006b = mode;
        c10502b3.f42008d = true;
        m671b();
    }

    public void setInterpolator(Interpolator interpolator) {
        this.f1053N2 = interpolator;
    }

    public synchronized void setMax(int i11) {
        int i12;
        try {
            boolean z9 = this.f1094x2;
            if (z9 && i11 < (i12 = this.f1093w2)) {
                i11 = i12;
            }
            this.f1096z2 = true;
            if (!z9 || i11 == this.f1095y2) {
                this.f1095y2 = i11;
            } else {
                this.f1095y2 = i11;
                postInvalidate();
                if (this.f1091u2 > i11) {
                    this.f1091u2 = i11;
                }
                m682o(R.id.progress, this.f1091u2, false, false);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public void setMaxHeight(int i11) {
        this.f1090t2 = i11;
        requestLayout();
    }

    public void setMaxWidth(int i11) {
        this.f1087r2 = i11;
        requestLayout();
    }

    public synchronized void setMin(int i11) {
        int i12;
        try {
            boolean z9 = this.f1096z2;
            if (z9 && i11 > (i12 = this.f1095y2)) {
                i11 = i12;
            }
            this.f1094x2 = true;
            if (!z9 || i11 == this.f1093w2) {
                this.f1093w2 = i11;
            } else {
                this.f1093w2 = i11;
                postInvalidate();
                if (this.f1091u2 < i11) {
                    this.f1091u2 = i11;
                }
                m682o(R.id.progress, this.f1091u2, false, false);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public void setMinHeight(int i11) {
        this.f1089s2 = i11;
        requestLayout();
    }

    public void setMinWidth(int i11) {
        this.f1086q2 = i11;
        requestLayout();
    }

    public void setMode(int i11) {
        Drawable drawable;
        this.f1072c = i11;
        if (i11 == 3) {
            drawable = getContext().getDrawable(com.samsung.android.app.smartcapture.R.drawable.sesl_scrubber_progress_vertical);
        } else if (i11 != 4) {
            if (i11 == 7) {
                m679k();
            } else if (i11 == 9) {
                this.f1040D2 = false;
                setIndeterminate(false);
                C6556h c6556hM669f = m669f(new int[]{Color.argb(153, 59, 163, 195), Color.argb(153, 57, MOCRLang.BENGALI, 225), Color.argb(153, 56, 122, ScoverState.TYPE_NFC_SMART_COVER), Color.argb(229, 60, 185, 162), Color.argb(229, 61, 204, 135), Color.argb(229, 56, 122, ScoverState.TYPE_NFC_SMART_COVER), Color.argb(153, 59, 163, 195), Color.argb(153, 61, 204, 135), Color.argb(153, 60, 180, 165), Color.argb(153, 59, 163, 195)}, new float[]{0.0f, 0.03f, 0.07f, 0.2f, 0.38f, 0.58f, 0.85f, 0.96f, 0.98f, 1.0f});
                LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{new C10496a3(this, getResources().getColor(this.f1068a ? com.samsung.android.app.smartcapture.R.color.sesl_progress_control_color_background_light : com.samsung.android.app.smartcapture.R.color.sesl_progress_control_color_background_dark)), new C10496a3(this, c6556hM669f.f28698a, c6556hM669f.f28699b)});
                layerDrawable.setPaddingMode(1);
                layerDrawable.setId(0, R.id.background);
                layerDrawable.setId(1, R.id.progress);
                setProgressDrawable(layerDrawable);
            } else if (i11 == 10) {
                this.f1044H = true;
                if (this.f1049L == 0) {
                    this.f1051M = new int[]{Color.argb(153, 59, 163, 195), Color.argb(153, 57, MOCRLang.BENGALI, 225), Color.argb(153, 56, 122, ScoverState.TYPE_NFC_SMART_COVER), Color.argb(229, 60, 185, 162), Color.argb(229, 61, 204, 135), Color.argb(229, 56, 122, ScoverState.TYPE_NFC_SMART_COVER), Color.argb(153, 59, 163, 195), Color.argb(153, 61, 204, 135), Color.argb(153, 60, 180, 165), Color.argb(153, 59, 163, 195)};
                } else {
                    this.f1051M = new int[]{Color.argb(153, 252, 252, ScoverState.TYPE_NFC_SMART_COVER), Color.argb(153, 252, 252, ScoverState.TYPE_NFC_SMART_COVER), Color.argb(153, 252, 252, ScoverState.TYPE_NFC_SMART_COVER), Color.argb(204, 252, 252, ScoverState.TYPE_NFC_SMART_COVER), Color.argb(LlmServiceConst.Error.Code.DEVICE_INIT_ERROR, 252, 252, ScoverState.TYPE_NFC_SMART_COVER), Color.argb(204, 252, 252, ScoverState.TYPE_NFC_SMART_COVER), Color.argb(LlmServiceConst.Error.Code.DEVICE_INIT_ERROR, 252, 252, ScoverState.TYPE_NFC_SMART_COVER), Color.argb(153, 252, 252, ScoverState.TYPE_NFC_SMART_COVER), Color.argb(153, 252, 252, ScoverState.TYPE_NFC_SMART_COVER), Color.argb(153, 252, 252, ScoverState.TYPE_NFC_SMART_COVER)};
                }
                float[] fArr = {0.0f, 0.03f, 0.07f, 0.2f, 0.38f, 0.58f, 0.85f, 0.96f, 0.98f, 1.0f};
                this.f1056Q = fArr;
                C6556h c6556hM669f2 = m669f(this.f1051M, fArr);
                this.f1051M = c6556hM669f2.f28698a;
                this.f1056Q = c6556hM669f2.f28699b;
                m679k();
            }
            drawable = null;
        } else {
            drawable = getContext().getDrawable(com.samsung.android.app.smartcapture.R.drawable.sesl_split_seekbar_background_progress);
        }
        if (drawable != null) {
            setProgressDrawableTiled(drawable);
        }
    }

    public synchronized void setProgress(int i11) {
        mo684q(i11, false, false);
    }

    public void setProgressBackgroundTintList(ColorStateList colorStateList) {
        if (this.f1048K2 == null) {
            this.f1048K2 = new C10502b3();
        }
        C10502b3 c10502b3 = this.f1048K2;
        c10502b3.f42013i = colorStateList;
        c10502b3.f42015k = true;
        if (this.f1046I2 != null) {
            m673d();
        }
    }

    public void setProgressBackgroundTintMode(PorterDuff.Mode mode) {
        if (this.f1048K2 == null) {
            this.f1048K2 = new C10502b3();
        }
        C10502b3 c10502b3 = this.f1048K2;
        c10502b3.f42014j = mode;
        c10502b3.f42016l = true;
        if (this.f1046I2 != null) {
            m673d();
        }
    }

    public void setProgressDrawable(Drawable drawable) {
        Drawable drawable2 = this.f1046I2;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
                unscheduleDrawable(this.f1046I2);
            }
            this.f1046I2 = drawable;
            if (drawable != null) {
                drawable.setCallback(this);
                WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
                drawable.setLayoutDirection(getLayoutDirection());
                if (drawable.isStateful()) {
                    drawable.setState(getDrawableState());
                }
                if (this.f1072c == 3) {
                    int minimumWidth = drawable.getMinimumWidth();
                    if (this.f1087r2 < minimumWidth) {
                        this.f1087r2 = minimumWidth;
                        requestLayout();
                    }
                } else {
                    int minimumHeight = drawable.getMinimumHeight();
                    if (this.f1090t2 < minimumHeight) {
                        this.f1090t2 = minimumHeight;
                        requestLayout();
                    }
                }
                if (this.f1046I2 != null && this.f1048K2 != null) {
                    m672c();
                    m673d();
                    m674e();
                }
            }
            if (!this.f1039C2) {
                m688u(drawable);
                postInvalidate();
            }
            mo690w(getWidth(), getHeight());
            m691x();
            m675g(R.id.progress, this.f1091u2, false, false, false);
            m675g(R.id.secondaryProgress, this.f1092v2, false, false, false);
            if (getImportantForAccessibility() == 0) {
                setImportantForAccessibility(1);
            }
        }
    }

    public void setProgressDrawableTiled(Drawable drawable) {
        if (drawable != null) {
            drawable = m689v(drawable, false);
        }
        setProgressDrawable(drawable);
    }

    public void setProgressTintList(ColorStateList colorStateList) {
        if (this.f1048K2 == null) {
            this.f1048K2 = new C10502b3();
        }
        C10502b3 c10502b3 = this.f1048K2;
        c10502b3.f42009e = colorStateList;
        c10502b3.f42011g = true;
        if (this.f1046I2 != null) {
            m672c();
        }
    }

    public void setProgressTintMode(PorterDuff.Mode mode) {
        if (this.f1048K2 == null) {
            this.f1048K2 = new C10502b3();
        }
        C10502b3 c10502b3 = this.f1048K2;
        c10502b3.f42010f = mode;
        c10502b3.f42012h = true;
        if (this.f1046I2 != null) {
            m672c();
        }
    }

    public synchronized void setSecondaryProgress(int i11) {
        if (this.f1039C2) {
            return;
        }
        int i12 = this.f1093w2;
        if (i11 < i12) {
            i11 = i12;
        }
        int i13 = this.f1095y2;
        if (i11 > i13) {
            i11 = i13;
        }
        if (i11 != this.f1092v2) {
            this.f1092v2 = i11;
            m682o(R.id.secondaryProgress, i11, false, false);
        }
    }

    public void setSecondaryProgressTintList(ColorStateList colorStateList) {
        if (this.f1048K2 == null) {
            this.f1048K2 = new C10502b3();
        }
        C10502b3 c10502b3 = this.f1048K2;
        c10502b3.f42017m = colorStateList;
        c10502b3.f42019o = true;
        if (this.f1046I2 != null) {
            m674e();
        }
    }

    public void setSecondaryProgressTintMode(PorterDuff.Mode mode) {
        if (this.f1048K2 == null) {
            this.f1048K2 = new C10502b3();
        }
        C10502b3 c10502b3 = this.f1048K2;
        c10502b3.f42018n = mode;
        c10502b3.f42020p = true;
        if (this.f1046I2 != null) {
            m674e();
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m687t() {
        this.f1043G2 = false;
        Drawable drawable = this.f1045H2;
        if (drawable instanceof Animatable) {
            C10624z2 c10624z2 = this.f1084o2;
            if (c10624z2 != null) {
                if (drawable instanceof AnimatedVectorDrawable) {
                    ((AnimatedVectorDrawable) drawable).unregisterAnimationCallback(c10624z2);
                }
                c10624z2.f42432b.removeCallbacks(c10624z2.f42433c);
            }
            this.f1085p2 = false;
            ((Animatable) this.f1045H2).stop();
            if (c10624z2 != null) {
                c10624z2.f42432b.removeCallbacks(c10624z2.f42433c);
            }
            this.f1057Q2 = false;
        }
        postInvalidate();
    }

    /* JADX INFO: renamed from: u */
    public final void m688u(Drawable drawable) {
        Drawable drawable2 = this.f1047J2;
        this.f1047J2 = drawable;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setVisible(false, false);
            }
            Drawable drawable3 = this.f1047J2;
            if (drawable3 != null) {
                drawable3.setVisible(getWindowVisibility() == 0 && isShown(), false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r8v1, types: [android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r8v4, types: [android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable] */
    /* JADX INFO: renamed from: v */
    public final Drawable m689v(Drawable drawable, boolean z9) {
        if (!(drawable instanceof LayerDrawable)) {
            if (drawable instanceof StateListDrawable) {
                return new StateListDrawable();
            }
            if (drawable instanceof BitmapDrawable) {
                drawable = (BitmapDrawable) drawable.getConstantState().newDrawable(getResources());
                drawable.setTileModeXY(Shader.TileMode.REPEAT, Shader.TileMode.CLAMP);
                if (this.f1050L2 <= 0) {
                    this.f1050L2 = drawable.getIntrinsicWidth();
                }
                if (z9) {
                    return new ClipDrawable(drawable, 3, 1);
                }
            }
            return drawable;
        }
        LayerDrawable layerDrawable = (LayerDrawable) drawable;
        int numberOfLayers = layerDrawable.getNumberOfLayers();
        Drawable[] drawableArr = new Drawable[numberOfLayers];
        for (int i11 = 0; i11 < numberOfLayers; i11++) {
            int id2 = layerDrawable.getId(i11);
            drawableArr[i11] = m689v(layerDrawable.getDrawable(i11), id2 == 16908301 || id2 == 16908303);
        }
        LayerDrawable layerDrawable2 = new LayerDrawable(drawableArr);
        for (int i12 = 0; i12 < numberOfLayers; i12++) {
            layerDrawable2.setId(i12, layerDrawable.getId(i12));
            layerDrawable2.setLayerGravity(i12, layerDrawable.getLayerGravity(i12));
            layerDrawable2.setLayerWidth(i12, layerDrawable.getLayerWidth(i12));
            layerDrawable2.setLayerHeight(i12, layerDrawable.getLayerHeight(i12));
            layerDrawable2.setLayerInsetLeft(i12, layerDrawable.getLayerInsetLeft(i12));
            layerDrawable2.setLayerInsetRight(i12, layerDrawable.getLayerInsetRight(i12));
            layerDrawable2.setLayerInsetTop(i12, layerDrawable.getLayerInsetTop(i12));
            layerDrawable2.setLayerInsetBottom(i12, layerDrawable.getLayerInsetBottom(i12));
            layerDrawable2.setLayerInsetStart(i12, layerDrawable.getLayerInsetStart(i12));
            layerDrawable2.setLayerInsetEnd(i12, layerDrawable.getLayerInsetEnd(i12));
        }
        return layerDrawable2;
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return drawable == this.f1046I2 || drawable == this.f1045H2 || super.verifyDrawable(drawable);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0060  */
    /* JADX INFO: renamed from: w */
    public void mo690w(int i11, int i12) {
        int i13;
        int i14;
        int i15;
        int paddingLeft = i11 - (getPaddingLeft() + getPaddingRight());
        int paddingBottom = i12 - (getPaddingBottom() + getPaddingTop());
        Drawable drawable = this.f1045H2;
        if (drawable != null) {
            if (!this.f1040D2 || (drawable instanceof AnimationDrawable)) {
                i13 = paddingLeft;
                i14 = 0;
                i15 = 0;
            } else {
                float intrinsicWidth = drawable.getIntrinsicWidth() / this.f1045H2.getIntrinsicHeight();
                float f11 = paddingLeft;
                float f12 = paddingBottom;
                float f13 = f11 / f12;
                if (Math.abs(intrinsicWidth - f13) >= 1.0E-7d) {
                    i13 = paddingLeft;
                    i14 = 0;
                    i15 = 0;
                } else if (f13 > intrinsicWidth) {
                    int i16 = (int) (f12 * intrinsicWidth);
                    int i17 = (paddingLeft - i16) / 2;
                    i15 = i17;
                    i13 = i16 + i17;
                    i14 = 0;
                } else {
                    int i18 = (int) ((1.0f / intrinsicWidth) * f11);
                    int i19 = (paddingBottom - i18) / 2;
                    int i21 = i18 + i19;
                    i14 = i19;
                    paddingBottom = i21;
                    i13 = paddingLeft;
                    i15 = 0;
                }
            }
            if (this.f1064W2 && getLayoutDirection() == 1) {
                int i22 = paddingLeft - i13;
                paddingLeft -= i15;
                i15 = i22;
            } else {
                paddingLeft = i13;
            }
            this.f1045H2.setBounds(i15, i14, paddingLeft, paddingBottom);
        }
        Drawable drawable2 = this.f1046I2;
        if (drawable2 != null) {
            drawable2.setBounds(0, 0, paddingLeft, paddingBottom);
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m691x() {
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f1046I2;
        boolean state = (drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState);
        Drawable drawable2 = this.f1045H2;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        if (state) {
            invalidate();
        }
    }

    public SeslProgressBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.progressBarStyle);
    }

    public SeslProgressBar(Context context, AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, 0);
    }

    public SeslProgressBar(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        this.f1068a = AbstractC11782k8.m21089a(getContext());
        this.f1070b = new PathInterpolator(0.3f, 0.2f, 0.7f, 0.8f);
        this.f1072c = 0;
        this.f1075e = false;
        this.f1044H = false;
        this.f1049L = 0;
        this.f1077h2 = false;
        this.f1078i2 = true;
        this.f1050L2 = 0;
        this.f1064W2 = false;
        this.f1066Y2 = new ArrayList();
        this.f1073c3 = new C10604v2("visual_progress", 0);
        this.f1055P2 = Thread.currentThread().getId();
        this.f1093w2 = 0;
        this.f1095y2 = 100;
        this.f1091u2 = 0;
        this.f1092v2 = 0;
        this.f1039C2 = false;
        this.f1040D2 = false;
        this.f1038B2 = TextToSpeechConst.MAX_SPEECH_INPUT;
        this.f1037A2 = 1;
        this.f1086q2 = 24;
        this.f1087r2 = 48;
        this.f1089s2 = 24;
        this.f1090t2 = 48;
        int[] iArr = AbstractC5200a.f24276t;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i11, i12);
        try {
            saveAttributeDataForStyleable(context, iArr, attributeSet, typedArrayObtainStyledAttributes, i11, i12);
            this.f1052M2 = true;
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(8);
            if (drawable != null) {
                if (m670l(drawable)) {
                    setProgressDrawableTiled(drawable);
                } else {
                    setProgressDrawable(drawable);
                }
            }
            this.f1038B2 = typedArrayObtainStyledAttributes.getInt(9, this.f1038B2);
            this.f1049L = typedArrayObtainStyledAttributes.getInt(30, 0);
            this.f1086q2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(11, this.f1086q2);
            this.f1087r2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, this.f1087r2);
            this.f1089s2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, this.f1089s2);
            this.f1090t2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, this.f1090t2);
            this.f1037A2 = typedArrayObtainStyledAttributes.getInt(10, this.f1037A2);
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(13, R.anim.linear_interpolator);
            if (resourceId > 0) {
                setInterpolator(AnimationUtils.loadInterpolator(context, resourceId));
            }
            setMin(typedArrayObtainStyledAttributes.getInt(26, this.f1093w2));
            setMax(typedArrayObtainStyledAttributes.getInt(2, this.f1095y2));
            setProgress(typedArrayObtainStyledAttributes.getInt(3, this.f1091u2));
            setSecondaryProgress(typedArrayObtainStyledAttributes.getInt(4, this.f1092v2));
            Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(7);
            if (drawable2 != null) {
                if (m670l(drawable2)) {
                    setIndeterminateDrawableTiled(drawable2);
                } else {
                    setIndeterminateDrawable(drawable2);
                }
            }
            boolean z9 = typedArrayObtainStyledAttributes.getBoolean(6, this.f1040D2);
            this.f1040D2 = z9;
            this.f1052M2 = false;
            setIndeterminate(z9 || typedArrayObtainStyledAttributes.getBoolean(5, this.f1039C2));
            this.f1064W2 = typedArrayObtainStyledAttributes.getBoolean(15, false);
            if (typedArrayObtainStyledAttributes.hasValue(17)) {
                if (this.f1048K2 == null) {
                    this.f1048K2 = new C10502b3();
                }
                this.f1048K2.f42010f = AbstractC10518e1.m19806b(typedArrayObtainStyledAttributes.getInt(17, -1), null);
                this.f1048K2.f42012h = true;
            }
            if (typedArrayObtainStyledAttributes.hasValue(16)) {
                if (this.f1048K2 == null) {
                    this.f1048K2 = new C10502b3();
                }
                this.f1048K2.f42009e = typedArrayObtainStyledAttributes.getColorStateList(16);
                this.f1048K2.f42011g = true;
            }
            if (typedArrayObtainStyledAttributes.hasValue(19)) {
                if (this.f1048K2 == null) {
                    this.f1048K2 = new C10502b3();
                }
                this.f1048K2.f42014j = AbstractC10518e1.m19806b(typedArrayObtainStyledAttributes.getInt(19, -1), null);
                this.f1048K2.f42016l = true;
            }
            if (typedArrayObtainStyledAttributes.hasValue(18)) {
                if (this.f1048K2 == null) {
                    this.f1048K2 = new C10502b3();
                }
                this.f1048K2.f42013i = typedArrayObtainStyledAttributes.getColorStateList(18);
                this.f1048K2.f42015k = true;
            }
            if (typedArrayObtainStyledAttributes.hasValue(21)) {
                if (this.f1048K2 == null) {
                    this.f1048K2 = new C10502b3();
                }
                this.f1048K2.f42018n = AbstractC10518e1.m19806b(typedArrayObtainStyledAttributes.getInt(21, -1), null);
                this.f1048K2.f42020p = true;
            }
            if (typedArrayObtainStyledAttributes.hasValue(20)) {
                if (this.f1048K2 == null) {
                    this.f1048K2 = new C10502b3();
                }
                this.f1048K2.f42017m = typedArrayObtainStyledAttributes.getColorStateList(20);
                this.f1048K2.f42019o = true;
            }
            if (typedArrayObtainStyledAttributes.hasValue(23)) {
                if (this.f1048K2 == null) {
                    this.f1048K2 = new C10502b3();
                }
                this.f1048K2.f42006b = AbstractC10518e1.m19806b(typedArrayObtainStyledAttributes.getInt(23, -1), null);
                this.f1048K2.f42008d = true;
            }
            if (typedArrayObtainStyledAttributes.hasValue(22)) {
                if (this.f1048K2 == null) {
                    this.f1048K2 = new C10502b3();
                }
                this.f1048K2.f42005a = typedArrayObtainStyledAttributes.getColorStateList(22);
                this.f1048K2.f42007c = true;
            }
            boolean z11 = typedArrayObtainStyledAttributes.getBoolean(29, false);
            this.f1075e = z11;
            if (z11) {
                this.f1076f = typedArrayObtainStyledAttributes.getDimensionPixelSize(28, getResources().getDimensionPixelSize(com.samsung.android.app.smartcapture.R.dimen.sesl_progress_circle_size_small_width));
                this.f1088s = typedArrayObtainStyledAttributes.getDimensionPixelSize(27, getResources().getDimensionPixelOffset(com.samsung.android.app.smartcapture.R.dimen.sesl_progress_circle_size_small_padding));
            }
            this.f1077h2 = typedArrayObtainStyledAttributes.getBoolean(31, false);
            C9606d c9606d = new C9606d(context, com.samsung.android.app.smartcapture.R.style.Base_V7_Theme_AppCompat_Light);
            this.f1079j2 = getResources().getDrawable(com.samsung.android.app.smartcapture.R.drawable.sesl_progress_bar_indeterminate_xsmall_transition, c9606d.getTheme());
            this.f1080k2 = getResources().getDrawable(com.samsung.android.app.smartcapture.R.drawable.sesl_progress_bar_indeterminate_small_transition, c9606d.getTheme());
            this.f1081l2 = getResources().getDrawable(com.samsung.android.app.smartcapture.R.drawable.sesl_progress_bar_indeterminate_medium_transition, c9606d.getTheme());
            this.f1082m2 = getResources().getDrawable(com.samsung.android.app.smartcapture.R.drawable.sesl_progress_bar_indeterminate_large_transition, c9606d.getTheme());
            this.f1083n2 = getResources().getDrawable(com.samsung.android.app.smartcapture.R.drawable.sesl_progress_bar_indeterminate_xlarge_transition, c9606d.getTheme());
            typedArrayObtainStyledAttributes.recycle();
            if (this.f1046I2 != null && this.f1048K2 != null) {
                m672c();
                m673d();
                m674e();
            }
            m671b();
            WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
            if (getImportantForAccessibility() == 0) {
                setImportantForAccessibility(1);
            }
            this.f1074d = context.getResources().getDisplayMetrics().density;
            this.f1084o2 = new C10624z2(this);
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }
}
