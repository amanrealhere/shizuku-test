package com.samsung.android.app.smartcapture.baseutil.magnifier;

import android.app.ActivityManager;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.os.Handler;
import android.provider.Settings;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.PathInterpolator;
import android.view.animation.ScaleAnimation;
import android.widget.ImageView;
import com.google.protobuf.EnumC1814f0;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.image.BitmapCropper;
import com.samsung.android.app.smartcapture.baseutil.magnifier.data.MagnifierPointerInfo;
import com.samsung.android.app.smartcapture.baseutil.magnifier.state.MagnifierFactory;
import com.samsung.android.app.smartcapture.baseutil.view.CaptureUtils;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import p014aj.C0265c;
import p491v.RunnableC10523f1;

/* JADX INFO: loaded from: classes.dex */
public class MagnifierViewController {

    /* JADX INFO: renamed from: c */
    public Bitmap f13218c;

    /* JADX INFO: renamed from: d */
    public final Context f13219d;

    /* JADX INFO: renamed from: f */
    public final float f13221f;

    /* JADX INFO: renamed from: m */
    public final MagnifierPointerInfo f13228m;

    /* JADX INFO: renamed from: a */
    public View f13216a = null;

    /* JADX INFO: renamed from: b */
    public ImageView f13217b = null;

    /* JADX INFO: renamed from: e */
    public int f13220e = 0;

    /* JADX INFO: renamed from: g */
    public Point f13222g = new Point(EnumC1814f0.EDITION_MAX_VALUE, EnumC1814f0.EDITION_MAX_VALUE);

    /* JADX INFO: renamed from: h */
    public final Handler f13223h = new Handler();

    /* JADX INFO: renamed from: i */
    public boolean f13224i = false;

    /* JADX INFO: renamed from: j */
    public boolean f13225j = false;

    /* JADX INFO: renamed from: k */
    public final Point f13226k = new Point(-1, -1);

    /* JADX INFO: renamed from: l */
    public MagnifierFactory f13227l = null;

    /* JADX INFO: renamed from: n */
    public final Runnable f13229n = new Runnable() { // from class: com.samsung.android.app.smartcapture.baseutil.magnifier.MagnifierViewController.1
        @Override // java.lang.Runnable
        public final void run() {
            Bitmap bitmapCreateBitmap;
            MagnifierViewController magnifierViewController = MagnifierViewController.this;
            magnifierViewController.f13220e = 2;
            Context context = magnifierViewController.f13219d;
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.magnify_view_magnified_size);
            MagnifierPointerInfo magnifierPointerInfo = magnifierViewController.f13228m;
            Point point = magnifierPointerInfo.f13232a;
            int i11 = point.x;
            int i12 = dimensionPixelSize / 2;
            int i13 = point.y;
            Rect rect = new Rect(i11 - i12, i13 - i12, i11 + i12, i13 + i12);
            if (DeviceUtils.m6323k0(context)) {
                rect = CaptureUtils.m6721f(context, rect);
            }
            Bitmap bitmap = magnifierViewController.f13218c;
            if (bitmap != null) {
                bitmap.recycle();
            }
            Bitmap bitmapMo6520a = magnifierViewController.mo6520a(rect);
            Resources resources = context.getResources();
            if (bitmapMo6520a != null) {
                int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.magnify_view_magnified_size);
                if (DeviceUtils.m6323k0(context)) {
                    dimensionPixelSize2 = Math.round(dimensionPixelSize2 * DeviceUtils.m6338s(context)[2]);
                }
                int i14 = BitmapCropper.f13109a;
                int i15 = dimensionPixelSize2 / 2;
                bitmapCreateBitmap = Bitmap.createBitmap(dimensionPixelSize2, dimensionPixelSize2, Bitmap.Config.ARGB_8888);
                AbstractC6405j.m14277e(bitmapCreateBitmap, "createBitmap(...)");
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                Paint paint = new Paint();
                paint.setAntiAlias(true);
                canvas.drawARGB(0, 0, 0, 0);
                paint.setColor(-1);
                float f11 = i15;
                canvas.drawCircle(f11, f11, f11, paint);
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
                canvas.drawBitmap(bitmapMo6520a, 0.0f, 0.0f, paint);
            } else {
                bitmapCreateBitmap = null;
            }
            magnifierViewController.f13218c = bitmapCreateBitmap;
            if (magnifierViewController.f13216a != null) {
                magnifierViewController.f13217b.setImageBitmap(bitmapCreateBitmap);
            }
            if (magnifierViewController.f13216a != null) {
                magnifierViewController.f13222g = magnifierViewController.f13227l.mo6535b(context, magnifierViewController.f13226k);
                if (magnifierViewController.f13227l.f13236c && magnifierViewController.f13224i) {
                    magnifierViewController.f13225j = true;
                    magnifierViewController.f13216a.animate().alpha(0.0f).setDuration(100L).withEndAction(new RunnableC10523f1(5, magnifierViewController)).start();
                }
                if (!magnifierViewController.f13224i && magnifierViewController.f13218c != null) {
                    magnifierViewController.m6525f();
                }
                if (!magnifierViewController.f13225j) {
                    magnifierViewController.f13216a.setX(magnifierViewController.f13222g.x);
                    magnifierViewController.f13216a.setY(magnifierViewController.f13222g.y);
                }
            }
            Point point2 = magnifierPointerInfo.f13232a;
            Point point3 = magnifierPointerInfo.f13233b;
            point2.x = point3.x;
            point2.y = point3.y;
            magnifierViewController.f13223h.postDelayed(this, 0L);
        }
    };

    public MagnifierViewController(Context context) {
        this.f13219d = context;
        this.f13221f = context.getResources().getDimensionPixelSize(R.dimen.magnify_view_magnified_touch_slop);
        MagnifierPointerInfo magnifierPointerInfo = new MagnifierPointerInfo();
        magnifierPointerInfo.f13232a = new Point(-1, -1);
        magnifierPointerInfo.f13233b = new Point(-1, -1);
        this.f13228m = magnifierPointerInfo;
    }

    /* JADX INFO: renamed from: a */
    public Bitmap mo6520a(Rect rect) {
        return CaptureUtils.m6717b(this.f13219d, rect, 2440);
    }

    /* JADX INFO: renamed from: b */
    public final void m6521b() {
        View viewInflate = LayoutInflater.from(this.f13219d).inflate(R.layout.magnify_view, (ViewGroup) null, false);
        this.f13216a = viewInflate;
        View viewFindViewById = viewInflate.findViewById(R.id.point_image);
        this.f13216a = viewFindViewById;
        this.f13217b = (ImageView) viewFindViewById.findViewById(R.id.image_center);
        this.f13227l = MagnifierFactory.m6533e(0, this.f13228m);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m6522c() {
        MagnifierPointerInfo magnifierPointerInfo = this.f13228m;
        float fAbs = Math.abs(magnifierPointerInfo.f13232a.x - magnifierPointerInfo.f13233b.x);
        float f11 = this.f13221f;
        return fAbs < f11 && ((float) Math.abs(magnifierPointerInfo.f13232a.y - magnifierPointerInfo.f13233b.y)) < f11;
    }

    /* JADX INFO: renamed from: d */
    public void mo6523d(int i11) {
        this.f13227l = MagnifierFactory.m6533e(i11, this.f13228m);
    }

    /* JADX INFO: renamed from: e */
    public void mo6524e() {
        View view = this.f13216a;
        if (view != null) {
            view.setVisibility(4);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m6525f() {
        Context context = this.f13219d;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.magnify_view_size);
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.magnify_view_margin);
        Point point = this.f13222g;
        int i11 = dimensionPixelSize / 2;
        ScaleAnimation scaleAnimation = new ScaleAnimation(0.0f, 1.0f, 0.0f, 1.0f, point.x + i11, dimensionPixelSize2 + i11 + point.y);
        scaleAnimation.setDuration(350L);
        scaleAnimation.setInterpolator(new PathInterpolator(0.17f, 0.89f, 0.32f, 1.05f));
        scaleAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.samsung.android.app.smartcapture.baseutil.magnifier.MagnifierViewController.2
            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation) {
                StringBuilder sb2 = new StringBuilder("Current Magnifier status = ");
                MagnifierViewController magnifierViewController = MagnifierViewController.this;
                sb2.append(magnifierViewController.f13227l.mo6532c());
                Log.d("MagnifierViewController", sb2.toString());
                if (magnifierViewController.f13227l.mo6532c() != 0) {
                    magnifierViewController.f13216a.setVisibility(0);
                    magnifierViewController.f13216a.setAlpha(1.0f);
                }
            }
        });
        this.f13224i = true;
        this.f13216a.startAnimation(scaleAnimation);
    }

    /* JADX INFO: renamed from: g */
    public void mo6526g(float f11, float f12) {
        mo6527h((int) f11, (int) f12);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0076  */
    /* JADX INFO: renamed from: h */
    public void mo6527h(int i11, int i12) {
        StringBuilder sb2 = new StringBuilder("start magnifier, log = ");
        Context context = this.f13219d;
        sb2.append(DeviceUtils.m6280E(context));
        Log.d("MagnifierViewController", sb2.toString());
        this.f13216a.setVisibility(8);
        boolean zAnyMatch = false;
        if (Settings.Secure.getInt(context.getContentResolver(), "accessibility_display_magnification_enabled", 0) == 1 || Settings.Secure.getInt(context.getContentResolver(), "accessibility_display_magnification_navbar_enabled", 0) == 1 || Settings.Secure.getInt(context.getContentResolver(), "accessibility_magnification_shortcut", 0) != 0) {
            this.f13220e = -1;
        } else {
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses();
            if (runningAppProcesses == null || runningAppProcesses.isEmpty()) {
                com.samsung.android.app.smartcapture.baseutil.log.Log.m6501a("DeviceUtils", "app process list is null or empty");
            } else {
                zAnyMatch = runningAppProcesses.stream().anyMatch(new C0265c(7));
            }
            if (zAnyMatch) {
                this.f13220e = -1;
            }
        }
        Point point = this.f13226k;
        point.x = i11;
        point.y = i12;
        Point point2 = this.f13228m.f13232a;
        point2.x = i11;
        point2.y = i12;
    }

    /* JADX INFO: renamed from: i */
    public void mo6528i() {
        Log.d("MagnifierViewController", "stop magnifier");
        this.f13223h.removeCallbacks(this.f13229n);
        this.f13224i = false;
        mo6523d(0);
        this.f13216a.animate().alpha(0.0f).setDuration(100L).start();
        this.f13220e = 0;
        Point point = this.f13228m.f13232a;
        point.x = -1;
        point.y = -1;
    }

    /* JADX INFO: renamed from: j */
    public final void m6529j(float f11, float f12) {
        mo6530k((int) f11, (int) f12);
    }

    /* JADX INFO: renamed from: k */
    public void mo6530k(int i11, int i12) {
        int i13;
        MagnifierPointerInfo magnifierPointerInfo = this.f13228m;
        Point point = magnifierPointerInfo.f13232a;
        Point point2 = magnifierPointerInfo.f13233b;
        if (point.x == -1 || point.y == -1 || (i13 = this.f13220e) == -1) {
            return;
        }
        point2.x = i11;
        point2.y = i12;
        if (i13 == 2) {
            return;
        }
        Runnable runnable = this.f13229n;
        Handler handler = this.f13223h;
        if (i13 == 0 && m6522c()) {
            handler.postDelayed(runnable, this.f13227l.mo6534a());
            this.f13220e = 1;
        } else if (this.f13220e == 1 && !m6522c()) {
            handler.removeCallbacks(runnable);
            this.f13220e = 0;
            Log.d("MagnifierViewController", "set magnifier as idle");
        }
        Point point3 = magnifierPointerInfo.f13232a;
        point3.x = point2.x;
        point3.y = point2.y;
    }
}
