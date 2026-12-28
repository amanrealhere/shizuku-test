package com.samsung.android.app.smartcapture.smartselect.preview;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.ActivityNotFoundException;
import android.content.BroadcastReceiver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Insets;
import android.graphics.Point;
import android.graphics.Rect;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.provider.MediaStore;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.samsung.android.app.C2115b;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.file.FileUtils;
import com.samsung.android.app.smartcapture.baseutil.image.C2paEmbedder;
import com.samsung.android.app.smartcapture.baseutil.image.C2paProvenance;
import com.samsung.android.app.smartcapture.baseutil.image.GifUtils;
import com.samsung.android.app.smartcapture.baseutil.image.ImageUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.notification.SmartSelectNotification;
import com.samsung.android.app.smartcapture.baseutil.reflections.MultiWindowManagerReflection;
import com.samsung.android.app.smartcapture.baseutil.setting.SmartCaptureConstants;
import com.samsung.android.app.smartcapture.baseutil.view.CaptureUtils;
import com.samsung.android.app.smartcapture.baseutil.view.DragDropControlUtils;
import com.samsung.android.app.smartcapture.baseutil.view.GifSupportedImageView;
import com.samsung.android.app.smartcapture.baseutil.view.ViewHelper;
import com.samsung.android.app.smartcapture.smartselect.SmartClipMainService;
import com.samsung.android.app.smartcapture.smartselect.env.SmartSelectEnv;
import com.samsung.android.app.smartcapture.smartselect.util.SmartClipUtils;
import com.samsung.android.app.smartcapture.smartselect.util.SmartSelectAnimator;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.globalpostprocmgr.parameter.IParameterKey;
import java.io.File;
import java.util.ArrayList;
import java.util.Objects;
import java.util.WeakHashMap;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p006a5.C0113c;
import p012ab.ViewOnTouchListenerC0203o;
import p015ak.RunnableC0266a;
import p083d4.AbstractC3880h0;
import p083d4.AbstractC3898n0;
import p083d4.C3896m1;
import p083d4.InterfaceC3894m;
import p120ef.C4262c;
import p220ij.RunnableC5679a;
import p228j.C5944j;
import p242jj.RunnableC6151c;
import p257k3.AbstractC6317a;
import p261kb.RunnableC6343c;
import p265kk.C6365a;
import p474u9.AbstractC10177l0;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
public class GifPreviewActivity extends PreviewActivity {

    /* JADX INFO: renamed from: C3 */
    public static final /* synthetic */ int f15862C3 = 0;

    /* JADX INFO: renamed from: e3 */
    public EdgeDotLineLayout f15865e3;

    /* JADX INFO: renamed from: f3 */
    public MoveAnimationSet f15866f3;

    /* JADX INFO: renamed from: h3 */
    public Bitmap f15868h3;

    /* JADX INFO: renamed from: i3 */
    public String f15869i3;

    /* JADX INFO: renamed from: k3 */
    public Bitmap f15871k3;

    /* JADX INFO: renamed from: n3 */
    public PreviewToolbarController f15874n3;

    /* JADX INFO: renamed from: o3 */
    public boolean f15875o3;

    /* JADX INFO: renamed from: p3 */
    public volatile String f15876p3;

    /* JADX INFO: renamed from: q3 */
    public boolean f15877q3;

    /* JADX INFO: renamed from: r3 */
    public int f15878r3;

    /* JADX INFO: renamed from: s3 */
    public LinearLayout f15879s3;

    /* JADX INFO: renamed from: t3 */
    public View f15880t3;

    /* JADX INFO: renamed from: u3 */
    public View f15881u3;

    /* JADX INFO: renamed from: v3 */
    public View f15882v3;

    /* JADX INFO: renamed from: w3 */
    public FrameLayout f15883w3;

    /* JADX INFO: renamed from: g3 */
    public EdgeDotLineLayout f15867g3 = null;

    /* JADX INFO: renamed from: j3 */
    public String f15870j3 = null;

    /* JADX INFO: renamed from: l3 */
    public PreviewActivity.PrepareShareAndPostExecute f15872l3 = null;

    /* JADX INFO: renamed from: m3 */
    public PreviewActivity.PrepareShareAndPostExecute f15873m3 = null;

    /* JADX INFO: renamed from: x3 */
    public int f15884x3 = 0;

    /* JADX INFO: renamed from: y3 */
    public boolean f15885y3 = false;

    /* JADX INFO: renamed from: z3 */
    public final Point f15886z3 = new Point();

    /* JADX INFO: renamed from: A3 */
    public final C5944j f15863A3 = new C5944j(3, this);

    /* JADX INFO: renamed from: B3 */
    public final Handler f15864B3 = new Handler(Looper.getMainLooper()) { // from class: com.samsung.android.app.smartcapture.smartselect.preview.GifPreviewActivity.6
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i11 = message.what;
            Log.m6504d("GifPreviewActivity", "handleMessage() Action = " + i11);
            GifPreviewActivity gifPreviewActivity = GifPreviewActivity.this;
            if (i11 == 0) {
                gifPreviewActivity.f15874n3.m7700a();
            } else if (i11 == 1) {
                gifPreviewActivity.f15914M.setVisibility(0);
            } else if (i11 == 2) {
                gifPreviewActivity.m7699z();
                if (!gifPreviewActivity.isDestroyed() && !gifPreviewActivity.isFinishing()) {
                    gifPreviewActivity.m7693l();
                }
            }
            super.handleMessage(message);
        }
    };

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.smartselect.preview.GifPreviewActivity$4 */
    class C25704 implements PreviewActivity.PostExecutor {
        public C25704() {
        }

        @Override // com.samsung.android.app.smartcapture.smartselect.preview.PreviewActivity.PostExecutor
        /* JADX INFO: renamed from: a */
        public final void mo5191a() {
            GifPreviewActivity gifPreviewActivity = GifPreviewActivity.this;
            C2paEmbedder.m6449e(gifPreviewActivity.f15934a, gifPreviewActivity.f15869i3, C2paProvenance.SMART_SELECT, new RunnableC2598c(0, this));
        }
    }

    /* JADX INFO: renamed from: C */
    public static Rect m7664C(Context context) {
        Rect rectM6320j = DeviceUtils.m6320j(context);
        ArrayList<Insets> arrayList = new ArrayList();
        arrayList.add(DeviceUtils.m6284I(context, WindowInsets.Type.navigationBars(), false));
        arrayList.add(DeviceUtils.m6284I(context, WindowInsets.Type.statusBars(), false));
        for (Insets insets : arrayList) {
            rectM6320j.set(rectM6320j.left + insets.left, rectM6320j.top + insets.top, rectM6320j.right - insets.right, rectM6320j.bottom - insets.bottom);
        }
        return new Rect(0, 0, rectM6320j.width(), rectM6320j.height());
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.preview.PreviewActivity
    /* JADX INFO: renamed from: A */
    public final void mo7665A(WindowInsets windowInsets) {
        super.mo7665A(windowInsets);
        if (this.f15885y3) {
            return;
        }
        m7668E(null);
        this.f15885y3 = true;
    }

    /* JADX INFO: renamed from: B */
    public final void m7666B(String str, boolean z9) {
        File cacheDir = this.f15934a.getCacheDir();
        if (cacheDir == null) {
            Log.m6502b("GifPreviewActivity", "copyFileToPinFolder: Cache directory is unavailable (getCacheDir returned null). Cannot create pin folder path.");
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(cacheDir.getAbsolutePath());
        this.f15876p3 = AbstractC10177l0.m19442h(AbstractC0073a.m167s(sb2, File.separator, "Pin"), "/", "SmartSelect_GIF_Pin_" + System.currentTimeMillis() + ".gif");
        File parentFile = new File(this.f15876p3).getParentFile();
        if (parentFile == null) {
            Log.m6502b("GifPreviewActivity", "copyFileToPinFolder : failed to create file");
            return;
        }
        if (parentFile.exists() || parentFile.mkdir()) {
            new Thread(new RunnableC0266a(this, z9, str, this.f15876p3, 1)).start();
            return;
        }
        Log.m6502b("GifPreviewActivity", "copyFileToPinFolder : make directory failed : " + parentFile.getAbsolutePath());
    }

    /* JADX INFO: renamed from: D */
    public final void m7667D(int i11) {
        float fM7749b;
        int iM7749b;
        float fM7749b2;
        float fM7749b3;
        PreviewToolbarController previewToolbarController = this.f15874n3;
        EdgeDotLineLayout edgeDotLineLayout = this.f15867g3;
        int i12 = this.f15884x3;
        float f11 = previewToolbarController.f15981Z;
        Context context = previewToolbarController.f15982a;
        Insets insetsM6284I = DeviceUtils.m6284I(context, WindowInsets.Type.navigationBars(), false);
        Rect rectM6320j = DeviceUtils.m6320j(context);
        ArrayList<Insets> arrayList = new ArrayList();
        arrayList.add(insetsM6284I);
        arrayList.add(DeviceUtils.m6284I(context, WindowInsets.Type.statusBars(), false));
        for (Insets insets : arrayList) {
            rectM6320j.set(rectM6320j.left + insets.left, rectM6320j.top + insets.top, rectM6320j.right - insets.right, rectM6320j.bottom - insets.bottom);
        }
        new MultiWindowManagerReflection();
        if (MultiWindowManagerReflection.m6580s()) {
            rectM6320j.top += i12;
        }
        Rect rect = new Rect((int) edgeDotLineLayout.getX(), (int) edgeDotLineLayout.getY(), edgeDotLineLayout.getMeasuredWidth() + ((int) edgeDotLineLayout.getX()), edgeDotLineLayout.getMeasuredHeight() + ((int) edgeDotLineLayout.getY()));
        rect.intersect(0, 0, rectM6320j.width(), rectM6320j.height());
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) previewToolbarController.f15986e.getLayoutParams();
        layoutParams.width = i11;
        if (rect.bottom + f11 + previewToolbarController.f15978V1 > rectM6320j.height()) {
            layoutParams.topMargin = 0;
            layoutParams.bottomMargin = ((int) f11) + insetsM6284I.bottom;
            layoutParams.gravity = 80;
        } else {
            layoutParams.topMargin = ((int) f11) + rect.bottom;
            layoutParams.bottomMargin = 0;
            layoutParams.gravity = 48;
        }
        previewToolbarController.f15986e.setLayoutParams(layoutParams);
        edgeDotLineLayout.getX();
        edgeDotLineLayout.getMeasuredWidth();
        if (previewToolbarController.f15986e.getVisibility() != 0) {
            previewToolbarController.f15986e.setVisibility(0);
            LinearLayout toolbarLayout = previewToolbarController.f15987f;
            SmartSelectAnimator smartSelectAnimator = SmartSelectAnimator.f16135a;
            AbstractC6405j.m14278f(toolbarLayout, "toolbarLayout");
            ArrayList arrayList2 = new ArrayList();
            Resources resources = context.getResources();
            boolean zM6311e0 = DeviceUtils.m6311e0(context);
            int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.gif_new_toolbar_layout_button_height_width);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.gif_new_toolbar_layout_icon_margin_end_capsule);
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, (((dimensionPixelSize2 * 2) + dimensionPixelSize) * 5) / 2);
            valueAnimatorOfInt.setDuration(400L);
            valueAnimatorOfInt.addUpdateListener(new C4262c(toolbarLayout, 1));
            valueAnimatorOfInt.setInterpolator(SmartSelectAnimator.f16137c);
            arrayList2.add(valueAnimatorOfInt);
            LinearLayout linearLayout = (LinearLayout) toolbarLayout.findViewById(R.id.capture_ai_edit_button);
            final LinearLayout linearLayout2 = linearLayout == null ? null : linearLayout;
            if (linearLayout2 != null) {
                if (zM6311e0) {
                    smartSelectAnimator.getClass();
                    fM7749b3 = (dimensionPixelSize * 4) + (SmartSelectAnimator.m7749b(5) * dimensionPixelSize2);
                } else {
                    smartSelectAnimator.getClass();
                    fM7749b3 = SmartSelectAnimator.m7749b(1) * dimensionPixelSize2;
                }
                smartSelectAnimator.getClass();
                arrayList2.add(SmartSelectAnimator.m7748a(linearLayout2, fM7749b3));
            }
            LinearLayout linearLayout3 = (LinearLayout) toolbarLayout.findViewById(R.id.capture_ai_pin_button);
            final LinearLayout linearLayout4 = linearLayout3 == null ? null : linearLayout3;
            if (linearLayout4 != null) {
                if (zM6311e0) {
                    smartSelectAnimator.getClass();
                    fM7749b2 = (dimensionPixelSize * 3) + (SmartSelectAnimator.m7749b(4) * dimensionPixelSize2);
                } else {
                    smartSelectAnimator.getClass();
                    fM7749b2 = (SmartSelectAnimator.m7749b(2) * dimensionPixelSize2) + dimensionPixelSize;
                }
                smartSelectAnimator.getClass();
                arrayList2.add(SmartSelectAnimator.m7748a(linearLayout4, fM7749b2));
            }
            LinearLayout linearLayout5 = (LinearLayout) toolbarLayout.findViewById(R.id.capture_ai_copy_button);
            final LinearLayout linearLayout6 = linearLayout5 == null ? null : linearLayout5;
            if (linearLayout6 != null) {
                smartSelectAnimator.getClass();
                arrayList2.add(SmartSelectAnimator.m7748a(linearLayout6, (dimensionPixelSize * 2) + (SmartSelectAnimator.m7749b(3) * dimensionPixelSize2)));
            }
            LinearLayout linearLayout7 = (LinearLayout) toolbarLayout.findViewById(R.id.capture_ai_share_button);
            final LinearLayout linearLayout8 = linearLayout7 == null ? null : linearLayout7;
            if (linearLayout8 != null) {
                if (zM6311e0) {
                    smartSelectAnimator.getClass();
                    iM7749b = (SmartSelectAnimator.m7749b(2) * dimensionPixelSize2) + dimensionPixelSize;
                } else {
                    smartSelectAnimator.getClass();
                    iM7749b = (dimensionPixelSize * 3) + (SmartSelectAnimator.m7749b(4) * dimensionPixelSize2);
                }
                float f12 = iM7749b;
                smartSelectAnimator.getClass();
                arrayList2.add(SmartSelectAnimator.m7748a(linearLayout8, f12));
            }
            LinearLayout linearLayout9 = (LinearLayout) toolbarLayout.findViewById(R.id.capture_ai_save_button);
            LinearLayout linearLayout10 = linearLayout9 != null ? linearLayout9 : null;
            if (linearLayout10 != null) {
                if (zM6311e0) {
                    smartSelectAnimator.getClass();
                    fM7749b = SmartSelectAnimator.m7749b(1) * dimensionPixelSize2;
                } else {
                    smartSelectAnimator.getClass();
                    fM7749b = (dimensionPixelSize * 4) + (SmartSelectAnimator.m7749b(5) * dimensionPixelSize2);
                }
                smartSelectAnimator.getClass();
                arrayList2.add(SmartSelectAnimator.m7748a(linearLayout10, fM7749b));
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(200L);
            final LinearLayout linearLayout11 = linearLayout10;
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: mk.a
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    SmartSelectAnimator smartSelectAnimator2 = SmartSelectAnimator.f16135a;
                    float fFloatValue = ((Float) AbstractC10177l0.m19437c(valueAnimator, "animation", "null cannot be cast to non-null type kotlin.Float")).floatValue();
                    LinearLayout linearLayout12 = linearLayout4;
                    if (linearLayout12 != null) {
                        linearLayout12.setAlpha(fFloatValue);
                    }
                    LinearLayout linearLayout13 = linearLayout6;
                    if (linearLayout13 != null) {
                        linearLayout13.setAlpha(fFloatValue);
                    }
                    LinearLayout linearLayout14 = linearLayout8;
                    if (linearLayout14 != null) {
                        linearLayout14.setAlpha(fFloatValue);
                    }
                    LinearLayout linearLayout15 = linearLayout2;
                    if (linearLayout15 != null) {
                        linearLayout15.setAlpha(fFloatValue);
                    }
                    LinearLayout linearLayout16 = linearLayout11;
                    if (linearLayout16 != null) {
                        linearLayout16.setAlpha(fFloatValue);
                    }
                }
            });
            valueAnimatorOfFloat.setInterpolator(SmartSelectAnimator.f16136b);
            arrayList2.add(valueAnimatorOfFloat);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(arrayList2);
            animatorSet.start();
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:22:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:24:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:25:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:28:0x0122  */
    /* JADX WARN: Code duplicated, block: B:29:0x0124  */
    /* JADX WARN: Code duplicated, block: B:32:0x0133  */
    /* JADX WARN: Code duplicated, block: B:34:0x0140  */
    /* JADX WARN: Code duplicated, block: B:35:0x0143  */
    /* JADX WARN: Code duplicated, block: B:40:0x0181  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: E */
    public final void m7668E(Rect rect) {
        Bitmap bitmapCreateBitmap;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        long j11;
        String str;
        this.f15867g3.setVisibility(4);
        this.f15865e3 = (EdgeDotLineLayout) findViewById(R.id.edge_dot_move_animation_container);
        ImageView imageView = new ImageView(this);
        Context context = this.f15934a;
        Rect rect2 = this.f15937c;
        int i16 = 0;
        Object[] objArr = 0;
        if (rect2 == null) {
            bitmapCreateBitmap = null;
        } else {
            Point pointM6332p = DeviceUtils.m6332p(context, null);
            try {
                bitmapCreateBitmap = Bitmap.createBitmap(CaptureUtils.m6719d(context, new Rect(0, 0, pointM6332p.x, pointM6332p.y)), rect2.left, rect2.top, rect2.width(), rect2.height());
            } catch (Exception e2) {
                Log.m6502b("SmartClipUtils", e2.toString());
                bitmapCreateBitmap = null;
            }
        }
        this.f15868h3 = bitmapCreateBitmap;
        imageView.setImageBitmap(bitmapCreateBitmap);
        Rect rect3 = (Rect) Objects.requireNonNullElseGet(rect, new C6365a(i16, this));
        this.f15865e3.m7661a(imageView, this.f15937c, new Rect(0, 0, rect3.right - this.f15878r3, rect3.bottom));
        Rect rect4 = this.f15937c;
        int edgeDotLineWidth = this.f15865e3.getEdgeDotLineWidth();
        int i17 = rect4.left - edgeDotLineWidth;
        if (!DeviceUtils.m6294S(this.f15934a)) {
            i17 -= this.f15878r3;
        }
        this.f15865e3.setX(i17);
        this.f15865e3.setY(rect4.top - edgeDotLineWidth);
        int strokeWidth = this.f15865e3.getStrokeWidth();
        View viewFindViewById = findViewById(R.id.blur_view);
        int i18 = strokeWidth * 2;
        int iWidth = this.f15937c.width() + i18;
        int iHeight = this.f15937c.height() + i18;
        Rect rectM6285J = DeviceUtils.m6285J(this, this.f15900A2);
        int iWidth2 = rectM6285J.width();
        int iHeight2 = rectM6285J.height();
        int i19 = iWidth2 - this.f15878r3;
        MoveAnimationSet moveAnimationSet = new MoveAnimationSet(this);
        moveAnimationSet.m6698b(this.f15865e3);
        int i21 = this.f15929X2;
        if (i21 != 0) {
            if (i21 == 2) {
                Rect rect5 = this.f15938d;
                i13 = rect5.right;
                i12 = rect5.left;
                i11 = 0;
            } else {
                i11 = 0;
                i12 = 0;
            }
            if (iWidth < i19) {
                i14 = ((((i19 - iWidth) + i11) - i13) / 2) + i12;
            } else {
                i14 = 0;
            }
            if (iHeight < iHeight2) {
                i15 = (iHeight2 - iHeight) / 2;
            } else {
                i15 = 0;
            }
            StringBuilder sbM8502s = AbstractC2834b.m8502s("width : ", " height ", " center pos X : ", iWidth, iHeight);
            sbM8502s.append(i14);
            sbM8502s.append(" Y :");
            sbM8502s.append(i15);
            Log.m6504d("GifPreviewActivity", sbM8502s.toString());
            moveAnimationSet.m6700d(this.f15865e3, i14, i15);
            if (this.f15900A2) {
                j11 = 330;
            } else {
                j11 = 0;
            }
            moveAnimationSet.m6699c(j11);
            this.f15866f3 = moveAnimationSet;
            if (!TextUtils.isEmpty(this.f15952s)) {
                if (new File(this.f15952s).exists()) {
                    str = this.f15952s;
                } else {
                    str = this.f15869i3;
                }
                GifSupportedImageView gifSupportedImageView = new GifSupportedImageView(this.f15934a, str);
                Rect rectM7664C = m7664C(this.f15934a);
                rectM7664C.right -= this.f15878r3;
                this.f15867g3.m7661a(gifSupportedImageView, this.f15937c, rectM7664C);
                this.f15867g3.m7663c(this.f15937c, rectM7664C);
                this.f15867g3.post(new RunnableC6151c(1, this, rectM7664C, objArr == true ? 1 : 0));
            }
            new Handler().postDelayed(new RunnableC2597b(this, rect3, 0), this.f15900A2 ? 330L : 50L);
            Resources resources = getResources();
            ViewHelper.m6759f(findViewById(R.id.content_view), resources.getDimensionPixelSize(R.dimen.activity_corner_blur_radius), 0, isInMultiWindowMode());
            ViewHelper.m6759f(viewFindViewById, resources.getDimensionPixelSize(R.dimen.activity_corner_blur_radius), resources.getColor(R.color.smart_select_blur_background_gif_dim_color, null), isInMultiWindowMode());
            viewFindViewById.setAlpha(0.0f);
            final ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewFindViewById, "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat.setDuration(200L);
            objectAnimatorOfFloat.setStartDelay(100L);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(((SmartClipMainService) PreviewActivity.f15898c3).m7619l().getDecorView(), "alpha", 1.0f, 0.0f);
            objectAnimatorOfFloat2.setDuration(100L);
            objectAnimatorOfFloat2.addListener(new AnimatorListenerAdapter() { // from class: com.samsung.android.app.smartcapture.smartselect.preview.GifPreviewActivity.2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    ((SmartClipMainService) PreviewActivity.f15898c3).m7619l().getDecorView().setVisibility(8);
                    ((SmartClipMainService) PreviewActivity.f15898c3).m7619l().getDecorView().setAlpha(1.0f);
                    objectAnimatorOfFloat.start();
                }
            });
            objectAnimatorOfFloat2.start();
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.f15934a, R.anim.bottom_toolbar_move_up);
            this.f15944k2.setVisibility(0);
            this.f15944k2.startAnimation(animationLoadAnimation);
        }
        i11 = this.f15938d.left;
        i12 = 0;
        i13 = i12;
        if (iWidth < i19) {
            i14 = ((((i19 - iWidth) + i11) - i13) / 2) + i12;
        } else {
            i14 = 0;
        }
        if (iHeight < iHeight2) {
            i15 = (iHeight2 - iHeight) / 2;
        } else {
            i15 = 0;
        }
        StringBuilder sbM8502s2 = AbstractC2834b.m8502s("width : ", " height ", " center pos X : ", iWidth, iHeight);
        sbM8502s2.append(i14);
        sbM8502s2.append(" Y :");
        sbM8502s2.append(i15);
        Log.m6504d("GifPreviewActivity", sbM8502s2.toString());
        moveAnimationSet.m6700d(this.f15865e3, i14, i15);
        if (this.f15900A2) {
            j11 = 330;
        } else {
            j11 = 0;
        }
        moveAnimationSet.m6699c(j11);
        this.f15866f3 = moveAnimationSet;
        if (!TextUtils.isEmpty(this.f15952s)) {
            if (new File(this.f15952s).exists()) {
                str = this.f15952s;
            } else {
                str = this.f15869i3;
            }
            GifSupportedImageView gifSupportedImageView2 = new GifSupportedImageView(this.f15934a, str);
            Rect rectM7664C2 = m7664C(this.f15934a);
            rectM7664C2.right -= this.f15878r3;
            this.f15867g3.m7661a(gifSupportedImageView2, this.f15937c, rectM7664C2);
            this.f15867g3.m7663c(this.f15937c, rectM7664C2);
            this.f15867g3.post(new RunnableC6151c(1, this, rectM7664C2, objArr == true ? 1 : 0));
        }
        new Handler().postDelayed(new RunnableC2597b(this, rect3, 0), this.f15900A2 ? 330L : 50L);
        Resources resources2 = getResources();
        ViewHelper.m6759f(findViewById(R.id.content_view), resources2.getDimensionPixelSize(R.dimen.activity_corner_blur_radius), 0, isInMultiWindowMode());
        ViewHelper.m6759f(viewFindViewById, resources2.getDimensionPixelSize(R.dimen.activity_corner_blur_radius), resources2.getColor(R.color.smart_select_blur_background_gif_dim_color, null), isInMultiWindowMode());
        viewFindViewById.setAlpha(0.0f);
        final ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(viewFindViewById, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat3.setDuration(200L);
        objectAnimatorOfFloat3.setStartDelay(100L);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(((SmartClipMainService) PreviewActivity.f15898c3).m7619l().getDecorView(), "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat4.setDuration(100L);
        objectAnimatorOfFloat4.addListener(new AnimatorListenerAdapter() { // from class: com.samsung.android.app.smartcapture.smartselect.preview.GifPreviewActivity.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                ((SmartClipMainService) PreviewActivity.f15898c3).m7619l().getDecorView().setVisibility(8);
                ((SmartClipMainService) PreviewActivity.f15898c3).m7619l().getDecorView().setAlpha(1.0f);
                objectAnimatorOfFloat3.start();
            }
        });
        objectAnimatorOfFloat4.start();
        Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(this.f15934a, R.anim.bottom_toolbar_move_up);
        this.f15944k2.setVisibility(0);
        this.f15944k2.startAnimation(animationLoadAnimation2);
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.preview.PreviewActivity
    /* JADX INFO: renamed from: b */
    public final void mo7669b() {
        Bitmap bitmap = this.f15871k3;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        bitmap.recycle();
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.preview.PreviewActivity
    /* JADX INFO: renamed from: d */
    public final void mo7670d() {
        Log.m6501a("GifPreviewActivity", "drawOnSmartClipData()");
        Intent intent = new Intent();
        intent.setClassName(this.f15934a.getPackageName(), "com.samsung.android.app.smartcapture.screenwriter.ScreenWriterActivity");
        intent.setFlags(67108864);
        intent.putExtra("savepath", this.f15952s);
        intent.putExtra("from", "smartclipsvc");
        intent.putExtra("tooltype", this.f15954t2 ? "spen" : "edge");
        intent.putExtra("smartselect_type", "gif");
        intent.putExtra("startFromEdge", ((SmartClipMainService) PreviewActivity.f15898c3).f15725m2 == SmartClipUtils.SmartSelectLaunchMode.MODE_EDGE);
        Log.m6501a("GifPreviewActivity", "start ScreenWriterActivity() mSavedFilePath = " + this.f15952s);
        try {
            startActivityForResult(intent, 2);
            ((SmartClipMainService) PreviewActivity.f15898c3).m7630w(true);
        } catch (ActivityNotFoundException e2) {
            Log.m6501a("GifPreviewActivity", " ScreenWriterActivity ActivityNotFoundException" + e2);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 6) {
            int rawX = (int) motionEvent.getRawX();
            Point point = this.f15886z3;
            point.x = rawX;
            point.y = (int) motionEvent.getRawY();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.preview.PreviewActivity
    /* JADX INFO: renamed from: f */
    public final void mo7671f() {
        SmartSelectEnv smartSelectEnv;
        Bitmap bitmap;
        SmartCaptureSamsungAnalyticsUtils.m6195a("307", "3076");
        this.f15910J2 = true;
        PreviewActivity.PrepareShareAndPostExecute prepareShareAndPostExecute = this.f15872l3;
        if (prepareShareAndPostExecute != null && prepareShareAndPostExecute.getStatus() == AsyncTask.Status.RUNNING) {
            this.f15872l3.cancel(true);
        }
        PreviewActivity.PrepareShareAndPostExecute prepareShareAndPostExecute2 = this.f15873m3;
        if (prepareShareAndPostExecute2 != null && prepareShareAndPostExecute2.getStatus() == AsyncTask.Status.RUNNING) {
            this.f15873m3.cancel(true);
        }
        if ((!DeviceUtils.m6341t0() ? false : this.f15904E2) || ((smartSelectEnv = PreviewActivity.f15898c3) != null && ((SmartClipMainService) smartSelectEnv).f15727o2)) {
            EdgeDotLineLayout edgeDotLineLayout = this.f15867g3;
            edgeDotLineLayout.f15856b = null;
            edgeDotLineLayout.f15857c = null;
            SmartSelectEnv smartSelectEnv2 = PreviewActivity.f15898c3;
            if (smartSelectEnv2 != null) {
                ((SmartClipMainService) smartSelectEnv2).m7616i();
                ((SmartClipMainService) PreviewActivity.f15898c3).m7619l().getDecorView().setVisibility(0);
                m7691g(true);
            }
            this.f15904E2 = false;
            SmartSelectEnv smartSelectEnv3 = PreviewActivity.f15898c3;
            if (smartSelectEnv3 != null) {
                ((SmartClipMainService) smartSelectEnv3).f15727o2 = false;
                return;
            }
            return;
        }
        this.f15944k2.setVisibility(8);
        this.f15874n3.m7702c();
        if (!this.f15900A2 || ((bitmap = this.f15871k3) != null && bitmap.getWidth() != DeviceUtils.m6332p(this.f15934a, null).x)) {
            SmartSelectEnv smartSelectEnv4 = PreviewActivity.f15898c3;
            if (smartSelectEnv4 != null) {
                ((SmartClipMainService) smartSelectEnv4).m7616i();
                ((SmartClipMainService) PreviewActivity.f15898c3).m7619l().getDecorView().setVisibility(0);
                SmartCaptureSamsungAnalyticsUtils.m6200f("306");
            }
            overridePendingTransition(0, 0);
            finish();
            return;
        }
        Rect rect = this.f15937c;
        int strokeWidth = this.f15865e3.getStrokeWidth();
        EdgeDotLineLayout edgeDotLineLayout2 = this.f15867g3;
        Context context = this.f15934a;
        int i11 = rect.left - strokeWidth;
        int i12 = rect.top - strokeWidth;
        edgeDotLineLayout2.getClass();
        MoveAnimationSet moveAnimationSet = new MoveAnimationSet(context);
        moveAnimationSet.m6698b(edgeDotLineLayout2);
        moveAnimationSet.m6700d(edgeDotLineLayout2, i11, i12);
        moveAnimationSet.m6699c(330L);
        moveAnimationSet.m6701e(new Animator.AnimatorListener() { // from class: com.samsung.android.app.smartcapture.smartselect.preview.GifPreviewActivity.5
            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                GifPreviewActivity gifPreviewActivity = GifPreviewActivity.this;
                EdgeDotLineLayout edgeDotLineLayout3 = gifPreviewActivity.f15867g3;
                edgeDotLineLayout3.f15856b = null;
                edgeDotLineLayout3.f15857c = null;
                SmartSelectEnv smartSelectEnv5 = PreviewActivity.f15898c3;
                if (smartSelectEnv5 != null) {
                    ((SmartClipMainService) smartSelectEnv5).m7616i();
                    ((SmartClipMainService) PreviewActivity.f15898c3).m7619l().getDecorView().setVisibility(0);
                    SmartCaptureSamsungAnalyticsUtils.m6200f("306");
                }
                gifPreviewActivity.overridePendingTransition(0, 0);
                gifPreviewActivity.finish();
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }
        });
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.preview.PreviewActivity
    /* JADX INFO: renamed from: h */
    public final float mo7672h() {
        int[] iArr = new int[2];
        this.f15867g3.getLocationOnScreen(iArr);
        return iArr[0];
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.preview.PreviewActivity
    /* JADX INFO: renamed from: i */
    public final float mo7673i() {
        int[] iArr = new int[2];
        this.f15867g3.getLocationOnScreen(iArr);
        return iArr[1];
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.preview.PreviewActivity
    /* JADX INFO: renamed from: k */
    public final void mo7674k(int i11, int i12) {
        String string;
        if (i11 < i12) {
            if (this.f15875o3) {
                m7693l();
            } else {
                m7666B(this.f15952s, true);
            }
            this.f15874n3.m7702c();
            return;
        }
        if (Rune.f13098y0) {
            string = getString(R.string.dual_pin_remove_pinned_image_and_try_again);
            Log.m6501a("GifPreviewActivity", "onClick : The Pin service is already running, and capacity is full!");
        } else {
            string = getString(R.string.remove_pinned_image_and_try_again);
            Log.m6501a("GifPreviewActivity", "onClick : The Pin service is already running!");
        }
        Toast.makeText(new ContextThemeWrapper(this.f15934a, android.R.style.Theme.DeviceDefault.Light), string, 0).show();
        SmartCaptureSamsungAnalyticsUtils.m6195a("327", "3275");
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.preview.PreviewActivity
    /* JADX INFO: renamed from: m */
    public final boolean mo7675m() {
        float fM7747b;
        if (isInMultiWindowMode()) {
            Log.m6501a("GifPreviewActivity", "pinToTop() : Preview is running as MultiWindowMode");
            fM7747b = this.f15867g3.getHeight() / this.f15937c.height();
        } else {
            fM7747b = SmartClipUtils.m7747b(this.f15934a, this.f15937c);
        }
        this.f15877q3 = true;
        m7698y(this.f15876p3, fM7747b, true);
        this.f15874n3.f15983b.setVisibility(8);
        this.f15867g3.setVisibility(8);
        return true;
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.preview.PreviewActivity
    /* JADX INFO: renamed from: n */
    public final void mo7676n(C2115b c2115b) {
        PreviewActivity.PrepareShareAndPostExecute prepareShareAndPostExecute = this.f15873m3;
        if (prepareShareAndPostExecute == null || prepareShareAndPostExecute.getStatus() != AsyncTask.Status.RUNNING) {
            PreviewActivity.PrepareShareAndPostExecute prepareShareAndPostExecute2 = new PreviewActivity.PrepareShareAndPostExecute(new C2115b(5, this, c2115b));
            this.f15873m3 = prepareShareAndPostExecute2;
            prepareShareAndPostExecute2.execute(new Void[0]);
        }
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.preview.PreviewActivity
    /* JADX INFO: renamed from: o */
    public final void mo7677o() {
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.preview.PreviewActivity, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.preview.PreviewActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        Log.m6501a("GifPreviewActivity", "onConfigurationChanged()");
        super.onConfigurationChanged(configuration);
        EdgeDotLineLayout edgeDotLineLayout = this.f15865e3;
        if (edgeDotLineLayout != null) {
            edgeDotLineLayout.clearAnimation();
            this.f15865e3.setVisibility(8);
        }
        LinearLayout linearLayout = this.f15879s3;
        if (linearLayout != null) {
            linearLayout.clearAnimation();
        }
        EdgeDotLineLayout edgeDotLineLayout2 = this.f15867g3;
        if (edgeDotLineLayout2 != null) {
            edgeDotLineLayout2.setVisibility(8);
            Rect rectM7664C = m7664C(this.f15934a);
            int i11 = (this.f15900A2 && DeviceUtils.m6287L(this)) ? Settings.System.getInt(getContentResolver(), "pinned_edge_width", 0) : 0;
            this.f15878r3 = i11;
            rectM7664C.right -= i11;
            this.f15867g3.m7663c(this.f15937c, rectM7664C);
            this.f15867g3.post(new RunnableC6151c(1, this, rectM7664C, true));
            m7668E(rectM7664C);
            this.f15867g3.setVisibility(0);
        }
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.preview.PreviewActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Log.m6501a("GifPreviewActivity", "onCreate()");
        super.onCreate(bundle);
        SmartSelectEnv smartSelectEnv = PreviewActivity.f15898c3;
        if (smartSelectEnv == null ? false : ((SmartClipMainService) smartSelectEnv).m7623p()) {
            m7689a();
        }
        getOnBackInvokedDispatcher().registerOnBackInvokedCallback(0, this.f15863A3);
        if (isFinishing()) {
            Log.m6501a("GifPreviewActivity", "finish called from PreviewActivity");
            return;
        }
        if (getIntent() != null && getIntent().getExtras() != null) {
            this.f15870j3 = getIntent().getExtras().getString("previewImageFilePath", null);
        }
        String str = this.f15870j3;
        if (str == null) {
            str = null;
        } else if (!FileUtils.m6415q(new File(getFilesDir(), Environment.DIRECTORY_PICTURES), str) && !FileUtils.m6415q(new File(getCacheDir(), Environment.DIRECTORY_PICTURES), str)) {
            Log.m6502b("GifPreviewActivity", "previewImageFilePath is unintended dirs, ignore");
            str = null;
        }
        this.f15871k3 = ImageUtils.m6472i(str);
        this.f15874n3 = new PreviewToolbarController(findViewById(R.id.smart_select_preview_pin_toolbar), findViewById(R.id.meta_text_layout), ((SmartClipMainService) PreviewActivity.f15898c3).f15735v2);
        this.f15948o2.setVisibility(8);
        PreviewToolbarController previewToolbarController = this.f15874n3;
        previewToolbarController.getClass();
        Log.m6504d("ShapePreviewToolbarController", "disablePinToTopBtn()");
        TextView textView = previewToolbarController.f15984c;
        textView.setSelected(false);
        textView.setEnabled(false);
        previewToolbarController.f15985d.setEnabled(false);
        this.f15919Q.setVisibility(4);
        this.f15883w3 = (FrameLayout) findViewById(R.id.capture_ai_bottom_action);
        this.f15879s3 = (LinearLayout) findViewById(R.id.capture_gif_toolbar_container);
        PreviewToolbarController previewToolbarController2 = this.f15874n3;
        FrameLayout frameLayout = this.f15883w3;
        previewToolbarController2.f15986e = frameLayout;
        LinearLayout linearLayout = (LinearLayout) frameLayout.findViewById(R.id.capture_gif_toolbar_container);
        previewToolbarController2.f15987f = linearLayout;
        linearLayout.findViewById(R.id.capture_ai_pin_button).setOnClickListener(previewToolbarController2);
        previewToolbarController2.f15987f.findViewById(R.id.capture_ai_copy_button).setOnClickListener(previewToolbarController2);
        View viewFindViewById = this.f15879s3.findViewById(R.id.capture_ai_edit_button);
        this.f15880t3 = viewFindViewById;
        ViewHelper.m6754a(viewFindViewById);
        ViewHelper.m6754a(this.f15879s3.findViewById(R.id.capture_ai_pin_button));
        ViewHelper.m6754a(this.f15879s3.findViewById(R.id.capture_ai_copy_button));
        View viewFindViewById2 = this.f15879s3.findViewById(R.id.capture_ai_share_button);
        this.f15881u3 = viewFindViewById2;
        ViewHelper.m6754a(viewFindViewById2);
        View viewFindViewById3 = this.f15879s3.findViewById(R.id.capture_ai_save_button);
        this.f15882v3 = viewFindViewById3;
        ViewHelper.m6754a(viewFindViewById3);
        Log.m6501a("GifPreviewActivity", "initValues()");
        File cacheDir = this.f15934a.getCacheDir();
        if (cacheDir == null) {
            Log.m6502b("GifPreviewActivity", "Cache directory is unavailable (getCacheDir returned null).");
        } else {
            String strM19441g = AbstractC10177l0.m19441g(cacheDir.getAbsolutePath() + File.separator + Environment.DIRECTORY_PICTURES, "/copy_gif_file_temp.gif");
            this.f15869i3 = strM19441g;
            new Thread(new RunnableC6343c(1, this.f15952s, strM19441g)).start();
            SmartSelectEnv smartSelectEnv2 = PreviewActivity.f15898c3;
            if (smartSelectEnv2 == null ? false : ((SmartClipMainService) smartSelectEnv2).m7623p()) {
                Log.m6501a("GifPreviewActivity", "The Pin service is running! Copy passed.");
                this.f15874n3.m7700a();
            } else {
                m7666B(this.f15952s, false);
            }
        }
        Log.m6501a("GifPreviewActivity", "initView()");
        LinearLayout linearLayout2 = this.f15945l2;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(8);
        }
        ((ViewGroup) findViewById(R.id.preview_container)).addView(LayoutInflater.from(this.f15934a).inflate(R.layout.gif_preview_layout, (ViewGroup) null, false), 0);
        findViewById(R.id.smart_select_bottom_menu).bringToFront();
        EdgeDotLineLayout edgeDotLineLayout = (EdgeDotLineLayout) findViewById(R.id.edge_dot_result_container);
        this.f15867g3 = edgeDotLineLayout;
        edgeDotLineLayout.setOnTouchListener(new ViewOnTouchListenerC0203o(7, this));
        View decorView = getWindow().getDecorView();
        InterfaceC3894m interfaceC3894m = new InterfaceC3894m() { // from class: com.samsung.android.app.smartcapture.smartselect.preview.GifPreviewActivity.3
            @Override // p083d4.InterfaceC3894m
            /* JADX INFO: renamed from: s */
            public final C3896m1 mo49s(View view, C3896m1 c3896m1) {
                int i11 = c3896m1.f20458a.mo11294f(4).f30401b;
                GifPreviewActivity gifPreviewActivity = GifPreviewActivity.this;
                gifPreviewActivity.f15884x3 = i11;
                Log.m6501a("GifPreviewActivity", "caption inset height = " + gifPreviewActivity.f15884x3);
                return c3896m1;
            }
        };
        WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
        AbstractC3880h0.m11279i(decorView, interfaceC3894m);
        this.f15874n3.f15980Y = new PreviewToolbarController.OnPreviewToolbarButtonClickListener() { // from class: com.samsung.android.app.smartcapture.smartselect.preview.a
            @Override // com.samsung.android.app.smartcapture.smartselect.preview.PreviewToolbarController.OnPreviewToolbarButtonClickListener
            /* JADX INFO: renamed from: a */
            public final boolean mo7706a(int i11) {
                int i12 = GifPreviewActivity.f15862C3;
                GifPreviewActivity gifPreviewActivity = this.f16098a;
                if (!gifPreviewActivity.m7692j()) {
                    return false;
                }
                if (i11 == R.id.smart_select_preview_pin_confirm_button || i11 == R.id.capture_ai_pin_button) {
                    String str2 = gifPreviewActivity.f15909I2;
                    if ("303".equals(str2)) {
                        SmartCaptureSamsungAnalyticsUtils.m6195a(str2, "3033");
                    } else if ("307".equals(str2)) {
                        SmartCaptureSamsungAnalyticsUtils.m6195a(str2, "3072");
                    }
                    SmartSelectEnv smartSelectEnv3 = PreviewActivity.f15898c3;
                    if (smartSelectEnv3 != null ? ((SmartClipMainService) smartSelectEnv3).m7623p() : false) {
                        Message messageObtain = Message.obtain((Handler) null, 3);
                        messageObtain.replyTo = new Messenger(new PreviewActivity.IncomingHandler(gifPreviewActivity));
                        try {
                            gifPreviewActivity.f15956v2.send(messageObtain);
                        } catch (RemoteException e2) {
                            Log.m6502b("PreviewActivity", e2.toString());
                        }
                    } else {
                        gifPreviewActivity.m7689a();
                        if (gifPreviewActivity.f15875o3) {
                            gifPreviewActivity.m7693l();
                        } else {
                            gifPreviewActivity.m7666B(gifPreviewActivity.f15952s, true);
                        }
                        gifPreviewActivity.f15874n3.m7702c();
                    }
                } else if (i11 == R.id.copy_screen_container || i11 == R.id.capture_ai_copy_button) {
                    SmartCaptureSamsungAnalyticsUtils.m6195a("307", "3073");
                    CaptureUtils.m6722g(gifPreviewActivity.getBaseContext(), gifPreviewActivity.f15952s, false);
                }
                return true;
            }
        };
        this.f15878r3 = 0;
        if (this.f15900A2 && DeviceUtils.m6287L(this)) {
            this.f15878r3 = Settings.System.getInt(getContentResolver(), "pinned_edge_width", 0);
        }
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.preview.PreviewActivity, android.app.Activity
    public final void onDestroy() {
        Log.m6504d("GifPreviewActivity", "onDestroy()");
        getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.f15863A3);
        BroadcastReceiver broadcastReceiver = this.f15931Y2;
        if (broadcastReceiver != null) {
            try {
                unregisterReceiver(broadcastReceiver);
            } catch (IllegalArgumentException e2) {
                Log.m6502b("GifPreviewActivity", e2.toString());
            }
        }
        if (this.f15933Z2 != null) {
            try {
                C0113c.m332a(this).m333b(this.f15933Z2);
            } catch (IllegalArgumentException e11) {
                Log.m6502b("GifPreviewActivity", e11.toString());
            }
        }
        if (!isChangingConfigurations()) {
            FileUtils.m6404f(this.f15952s);
            if (!this.f15877q3) {
                FileUtils.m6404f(this.f15876p3);
            }
        } else if (!this.f15877q3) {
            FileUtils.m6404f(this.f15876p3);
        }
        super.onDestroy();
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.preview.PreviewActivity, android.app.Activity
    public final void onResume() {
        Log.m6501a("GifPreviewActivity", "onResume()");
        mo7680t();
        SmartSelectEnv smartSelectEnv = PreviewActivity.f15898c3;
        if (smartSelectEnv != null) {
            ((SmartClipMainService) smartSelectEnv).m7631x(false);
        }
        super.onResume();
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.preview.PreviewActivity
    /* JADX INFO: renamed from: r */
    public final void mo7678r(Boolean bool) {
        Log.m6501a("GifPreviewActivity", "saveFileToScreenShotFolder()");
        File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getAbsolutePath(), "GIF");
        if (file.exists() || file.mkdirs()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Long lValueOf = Long.valueOf(jCurrentTimeMillis);
            String strM6412n = FileUtils.m6412n(jCurrentTimeMillis, SmartCaptureConstants.f13410b, FileUtils.m6417s(this.f15952s));
            StringBuilder sb2 = new StringBuilder();
            sb2.append(file.getPath());
            String strM14170n = AbstractC6317a.m14170n(sb2, File.separator, strM6412n, ".gif");
            String strM19441g = AbstractC10177l0.m19441g(strM6412n, ".gif");
            StringBuilder sbM17555p = AbstractC8471a.m17555p("imageFileName : ", strM6412n, ", imageFilePath : ", strM14170n, ", mSavedFilePath : ");
            sbM17555p.append(this.f15952s);
            Log.m6501a("GifPreviewActivity", sbM17555p.toString());
            File file2 = new File(this.f15952s);
            File file3 = new File(this.f15869i3);
            if (!file2.exists() && file3.exists()) {
                this.f15952s = this.f15869i3;
            }
            Point pointM6462a = GifUtils.m6462a(this.f15952s);
            try {
                FileUtils.m6400b(this.f15952s, strM14170n);
                ContentValues contentValues = new ContentValues();
                contentValues.put("_data", strM14170n);
                contentValues.put("title", strM6412n);
                contentValues.put("_display_name", strM19441g);
                contentValues.put(IParameterKey.DATE_TAKEN, lValueOf);
                contentValues.put(IParameterKey.MIME_TYPE, "image/gif");
                contentValues.put(IParameterKey.SRC_WIDTH, Integer.valueOf(pointM6462a.x));
                contentValues.put(IParameterKey.SRC_HEIGHT, Integer.valueOf(pointM6462a.y));
                Uri uriInsert = this.f15934a.getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
                ImageUtils.m6466c(this.f15934a, strM14170n);
                C2paEmbedder.m6449e(this.f15934a, strM14170n, C2paProvenance.SMART_SELECT, new RunnableC5679a(this.f15934a.getApplicationContext(), strM14170n, 1));
                if (uriInsert == null) {
                    Log.m6504d("GifPreviewActivity", "imageUri is null");
                }
            } catch (Exception e2) {
                Log.m6502b("GifPreviewActivity", e2.toString());
            }
            Toast.makeText(new ContextThemeWrapper(getBaseContext(), android.R.style.Theme.DeviceDefault.Light), getString(R.string.gif_saved), 0).show();
            new SmartSelectNotification(this.f15934a).m6554d(this.f15868h3, "image/gif", strM14170n);
            ((SmartClipMainService) PreviewActivity.f15898c3).m7628u();
            m7691g(true);
        }
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.preview.PreviewActivity
    /* JADX INFO: renamed from: s */
    public final void mo7679s(PreviewActivity previewActivity) {
        this.f15880t3.setOnClickListener(previewActivity);
        this.f15881u3.setOnClickListener(previewActivity);
        this.f15882v3.setOnClickListener(previewActivity);
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.preview.PreviewActivity
    /* JADX INFO: renamed from: t */
    public final void mo7680t() {
        this.f15909I2 = "307";
        SmartCaptureSamsungAnalyticsUtils.m6200f("307");
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.preview.PreviewActivity
    /* JADX INFO: renamed from: v */
    public final void mo7681v() {
        Log.m6501a("GifPreviewActivity", "shareSmartClipData()");
        PreviewActivity.PrepareShareAndPostExecute prepareShareAndPostExecute = this.f15872l3;
        if (prepareShareAndPostExecute == null || prepareShareAndPostExecute.getStatus() != AsyncTask.Status.RUNNING) {
            PreviewActivity.PrepareShareAndPostExecute prepareShareAndPostExecute2 = new PreviewActivity.PrepareShareAndPostExecute(new C25704());
            this.f15872l3 = prepareShareAndPostExecute2;
            prepareShareAndPostExecute2.execute(new Void[0]);
        }
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.preview.PreviewActivity
    /* JADX INFO: renamed from: x */
    public final void mo7682x() {
        this.f15915M2 = new DragDropControlUtils(this.f15934a, this.f15867g3, new File(this.f15952s).exists() ? this.f15952s : this.f15869i3);
        this.f15865e3.setOnDragListener(this.f15924U2);
        this.f15915M2.m6729a("GifPreviewImage", "image/gif");
    }
}
