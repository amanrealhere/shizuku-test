package com.samsung.android.app.smartcapture.screenwriter.herorect;

import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.aliveshot.collector.ExtractResultListener;
import com.samsung.android.app.smartcapture.baseutil.aliveshot.utils.AliveShotImageUtils;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.device.HapticFeedbackUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.view.NavigationBarUtils;
import com.samsung.android.app.smartcapture.baseutil.view.StatusBarUtils;
import com.samsung.android.app.smartcapture.screenwriter.ScreenWriterActivity;
import com.samsung.android.app.smartcapture.screenwriter.imagecropper.CropLayerView;
import com.samsung.android.app.smartcapture.screenwriter.utils.ScreenWriterUtils;
import com.samsung.android.spen.pen.engine.writingview.SpenWritingView;
import com.samsung.android.view.animation.SineInOut80;
import dk.RunnableC4002a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class HeroRectManager {

    /* JADX INFO: renamed from: a */
    public final ScreenWriterActivity f15492a;

    /* JADX INFO: renamed from: b */
    public float f15493b;

    /* JADX INFO: renamed from: c */
    public RunnableC4002a f15494c;

    /* JADX INFO: renamed from: d */
    public RunnableC4002a f15495d;

    /* JADX INFO: renamed from: e */
    public Handler f15496e;

    /* JADX INFO: renamed from: f */
    public ArrayList f15497f;

    /* JADX INFO: renamed from: g */
    public boolean f15498g;

    /* JADX INFO: renamed from: j */
    public RectF f15501j;

    /* JADX INFO: renamed from: l */
    public Rect f15503l;

    /* JADX INFO: renamed from: m */
    public final Rect f15504m;

    /* JADX INFO: renamed from: n */
    public final ScreenWriterActivity f15505n;

    /* JADX INFO: renamed from: o */
    public int f15506o;

    /* JADX INFO: renamed from: p */
    public int f15507p;

    /* JADX INFO: renamed from: q */
    public final int f15508q;

    /* JADX INFO: renamed from: r */
    public final List f15509r;

    /* JADX INFO: renamed from: s */
    public final ViewGroup f15510s;

    /* JADX INFO: renamed from: u */
    public final LayoutInflater f15512u;

    /* JADX INFO: renamed from: v */
    public final int f15513v;

    /* JADX INFO: renamed from: h */
    public boolean f15499h = false;

    /* JADX INFO: renamed from: i */
    public boolean f15500i = false;

    /* JADX INFO: renamed from: k */
    public RectF f15502k = new RectF();

    /* JADX INFO: renamed from: t */
    public final ArrayList f15511t = new ArrayList();

    /* JADX INFO: renamed from: w */
    public final View.OnClickListener f15514w = new View.OnClickListener() { // from class: com.samsung.android.app.smartcapture.screenwriter.herorect.HeroRectManager.1
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PointF delta;
            HeroRectManager heroRectManager = HeroRectManager.this;
            ScreenWriterActivity screenWriterActivity = heroRectManager.f15505n;
            int iIntValue = ((Integer) view.getTag()).intValue();
            int i11 = heroRectManager.f15513v;
            Rect rect = i11 == 1 ? heroRectManager.f15503l : (Rect) heroRectManager.f15509r.get(iIntValue);
            if (i11 <= 1 || !DeviceUtils.m6299X(heroRectManager.f15492a)) {
                heroRectManager.f15503l = rect;
            } else {
                Rect rect2 = new Rect(rect);
                rect2.offset(0, -heroRectManager.f15508q);
                heroRectManager.f15503l = rect2;
            }
            RectF rectF = new RectF(heroRectManager.f15503l);
            SpenWritingView spenWritingView = screenWriterActivity.f15282H;
            if (spenWritingView == null) {
                Log.m6501a("ScreenWriterActivity", "getImageDelta, SpenView is null or not created");
                delta = new PointF();
            } else {
                delta = spenWritingView.getDelta();
            }
            RectF rectFM7590e = ScreenWriterUtils.m7590e(rectF, delta, screenWriterActivity.m7493o());
            CropLayerView cropLayerView = screenWriterActivity.f15304U2;
            cropLayerView.getClass();
            cropLayerView.f15559t2 = new RectF(cropLayerView.f15540a);
            cropLayerView.f15560u2 = cropLayerView.f15556r2.m7493o();
            cropLayerView.f15561v2 = cropLayerView.f15556r2.f15282H.getDelta();
            screenWriterActivity.f15304U2.m7539p(rectFM7590e.left, rectFM7590e.top, rectFM7590e.right, rectFM7590e.bottom, -1);
            screenWriterActivity.f15304U2.m7538o(5);
            CropLayerView cropLayerView2 = screenWriterActivity.f15304U2;
            cropLayerView2.m7540q(cropLayerView2.f15556r2.m7493o());
            heroRectManager.f15499h = true;
            heroRectManager.f15496e.removeCallbacks(heroRectManager.f15495d);
            heroRectManager.m7521d();
            heroRectManager.m7522e();
        }
    };

    /* JADX INFO: renamed from: x */
    public final Handler f15515x = new Handler() { // from class: com.samsung.android.app.smartcapture.screenwriter.herorect.HeroRectManager.2
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            HeroRectManager heroRectManager = HeroRectManager.this;
            int i11 = heroRectManager.f15513v;
            if (message.what == 1) {
                Rect rect = (Rect) message.obj;
                if (rect == null || i11 != 1) {
                    if (i11 > 1) {
                        heroRectManager.m7518a();
                        return;
                    }
                    return;
                }
                heroRectManager.f15503l = rect;
                Point pointM6192c = AliveShotImageUtils.m6192c(heroRectManager.f15492a);
                int iHeight = rect.height() * rect.width();
                int i12 = pointM6192c.x * pointM6192c.y;
                Log.m6504d("HeroRectManager", "AliveShot threshold check  areaRatio:" + (iHeight / i12));
                if (iHeight > ((double) i12) * 0.699999988079071d) {
                    heroRectManager.f15503l = null;
                } else {
                    heroRectManager.f15503l = rect;
                }
                if (heroRectManager.f15503l != null) {
                    Log.m6504d("HeroRectManager", "AliveShot init hero block : " + heroRectManager.f15503l);
                    heroRectManager.m7518a();
                }
            }
        }
    };

    /* JADX INFO: renamed from: y */
    public final ExtractResultListener f15516y = new C25363();

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.screenwriter.herorect.HeroRectManager$3 */
    public class C25363 implements ExtractResultListener {
        public C25363() {
        }
    }

    public HeroRectManager(ScreenWriterActivity screenWriterActivity, ViewGroup viewGroup, ArrayList arrayList, ScreenWriterActivity screenWriterActivity2) {
        this.f15492a = screenWriterActivity;
        this.f15510s = viewGroup;
        this.f15505n = screenWriterActivity2;
        this.f15509r = arrayList;
        this.f15508q = StatusBarUtils.m6748a(screenWriterActivity);
        this.f15512u = screenWriterActivity.getLayoutInflater();
        int iMax = Math.max(arrayList.size(), 1);
        this.f15513v = iMax;
        Log.m6504d("HeroRectManager", "mTotalViewSize : " + iMax);
        this.f15504m = screenWriterActivity.getIntent().getBooleanExtra("isInMultiWindow", false) ? (Rect) screenWriterActivity.getIntent().getParcelableExtra("windowSize", Rect.class) : null;
    }

    /* JADX INFO: renamed from: a */
    public final void m7518a() {
        Handler handler = new Handler();
        this.f15496e = handler;
        RunnableC4002a runnableC4002a = new RunnableC4002a(this, 1);
        this.f15494c = runnableC4002a;
        this.f15495d = new RunnableC4002a(this, 2);
        handler.postDelayed(runnableC4002a, 500L);
        this.f15496e.postDelayed(this.f15495d, 3000L);
    }

    /* JADX INFO: renamed from: b */
    public final void m7519b(Rect rect) {
        Message message = new Message();
        message.what = 1;
        message.obj = rect;
        this.f15515x.sendMessage(message);
    }

    /* JADX INFO: renamed from: c */
    public final int m7520c(int i11) {
        Rect rect;
        ScreenWriterActivity screenWriterActivity = this.f15492a;
        int rotation = screenWriterActivity.getDisplay().getRotation();
        if (rotation != 1 && rotation != 3) {
            return i11;
        }
        Rect rectM6314g = DeviceUtils.m6314g(screenWriterActivity);
        int iM6735a = (NavigationBarUtils.m6738d(screenWriterActivity) || ((rect = this.f15504m) != null && rect.top == 0)) ? NavigationBarUtils.m6735a(screenWriterActivity) : 0;
        int iHeight = rectM6314g != null ? rectM6314g.height() : 0;
        if (rotation == 1) {
            return (i11 + iHeight) - iM6735a;
        }
        return rotation == 3 ? (i11 - iHeight) + iM6735a : i11;
    }

    /* JADX INFO: renamed from: d */
    public final void m7521d() {
        if (this.f15498g) {
            this.f15498g = false;
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.f15492a, R.anim.hero_exit_animation);
            ViewGroup viewGroup = this.f15510s;
            int childCount = viewGroup.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                final View viewFindViewById = viewGroup.getChildAt(i11).findViewById(R.id.heroBlock_layout);
                animationLoadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.samsung.android.app.smartcapture.screenwriter.herorect.HeroRectManager.5
                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationEnd(Animation animation) {
                        viewFindViewById.setVisibility(8);
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationRepeat(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationStart(Animation animation) {
                    }
                });
                animationLoadAnimation.setInterpolator(new SineInOut80());
                viewFindViewById.clearAnimation();
                viewFindViewById.startAnimation(animationLoadAnimation);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m7522e() {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.f15492a, R.anim.hero_exit_animation);
        animationLoadAnimation.setInterpolator(new SineInOut80());
        ViewGroup viewGroup = this.f15510s;
        int childCount = viewGroup.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            final View viewFindViewById = viewGroup.getChildAt(i11).findViewById(R.id.smart_crop_icon_root_layout);
            if (viewFindViewById != null && viewFindViewById.getVisibility() == 0) {
                animationLoadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.samsung.android.app.smartcapture.screenwriter.herorect.HeroRectManager.4
                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationEnd(Animation animation) {
                        View view = viewFindViewById;
                        view.setVisibility(8);
                        view.setOnClickListener(null);
                        view.setClickable(false);
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationRepeat(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationStart(Animation animation) {
                    }
                });
                viewFindViewById.clearAnimation();
                viewFindViewById.startAnimation(animationLoadAnimation);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m7523f(RectF rectF) {
        int i11;
        int i12;
        int i13;
        PointF delta;
        int i14;
        int i15;
        int i16;
        ScreenWriterActivity screenWriterActivity;
        boolean z9 = this.f15500i;
        ScreenWriterActivity screenWriterActivity2 = this.f15505n;
        if (!z9) {
            screenWriterActivity2.f15304U2.m7539p(rectF.left, rectF.top, rectF.right, rectF.bottom, 0);
            return;
        }
        RectF rectFM7549g = screenWriterActivity2.f15291L.m7549g(rectF, screenWriterActivity2.f15304U2.getCropBoundary());
        float f11 = this.f15493b;
        ScreenWriterActivity screenWriterActivity3 = this.f15492a;
        if (f11 == 0.0f) {
            this.f15493b = screenWriterActivity3.getResources().getDimension(R.dimen.snap_margin) * screenWriterActivity3.getResources().getDisplayMetrics().density;
        }
        float f12 = this.f15493b;
        float f13 = rectFM7549g.left;
        float f14 = rectFM7549g.top;
        float f15 = rectFM7549g.right;
        float f16 = rectFM7549g.bottom;
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f15497f.iterator();
        float f17 = f12;
        float f18 = f17;
        float f19 = f18;
        float f21 = f19;
        while (true) {
            float f22 = f12;
            i11 = 4;
            i12 = 3;
            i13 = 2;
            if (!it.hasNext()) {
                break;
            }
            RectF rectF2 = (RectF) it.next();
            if (RectF.intersects(rectFM7549g, rectF2)) {
                int iAbs = (int) Math.abs(rectFM7549g.left - rectF2.left);
                screenWriterActivity = screenWriterActivity3;
                float f23 = iAbs;
                if (f23 <= f22 && f23 <= f17) {
                    f13 = rectF2.left;
                    if (iAbs > 1) {
                        arrayList.add(1);
                    }
                    f17 = f23;
                }
                int iAbs2 = (int) Math.abs(rectFM7549g.top - rectF2.top);
                float f24 = iAbs2;
                if (f24 <= f22 && f24 <= f18) {
                    f14 = rectF2.top;
                    if (iAbs2 > 1) {
                        arrayList.add(2);
                    }
                    f18 = f24;
                }
                int iAbs3 = (int) Math.abs(rectFM7549g.right - rectF2.right);
                float f25 = iAbs3;
                if (f25 <= f22 && f25 <= f19) {
                    f15 = rectF2.right;
                    if (iAbs3 > 1) {
                        arrayList.add(3);
                    }
                    f19 = f25;
                }
                int iAbs4 = (int) Math.abs(rectFM7549g.bottom - rectF2.bottom);
                float f26 = iAbs4;
                if (f26 <= f22 && f26 <= f21) {
                    f16 = rectF2.bottom;
                    if (iAbs4 > 1) {
                        arrayList.add(4);
                    }
                    f21 = f26;
                }
            } else {
                screenWriterActivity = screenWriterActivity3;
            }
            f12 = f22;
            screenWriterActivity3 = screenWriterActivity;
        }
        ScreenWriterActivity screenWriterActivity4 = screenWriterActivity3;
        RectF rectF3 = new RectF(f13, f14, f15, f16);
        SpenWritingView spenWritingView = screenWriterActivity2.f15282H;
        if (spenWritingView == null) {
            Log.m6501a("ScreenWriterActivity", "getImageDelta, SpenView is null or not created");
            delta = new PointF();
        } else {
            delta = spenWritingView.getDelta();
        }
        RectF rectFM7590e = ScreenWriterUtils.m7590e(rectF3, delta, screenWriterActivity2.m7493o());
        this.f15501j = rectFM7590e;
        screenWriterActivity2.f15304U2.m7539p(rectFM7590e.left, rectFM7590e.top, rectFM7590e.right, rectFM7590e.bottom, 0);
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            int iIntValue = ((Integer) it2.next()).intValue();
            if (iIntValue != 1) {
                i16 = i13;
                if (iIntValue != i16) {
                    i15 = i12;
                    if (iIntValue != i15) {
                        i14 = i11;
                        if (iIntValue == i14 && Float.compare(this.f15502k.bottom, this.f15501j.bottom) != 0) {
                            HapticFeedbackUtils.m6371b(screenWriterActivity4);
                            break;
                        } else {
                            i13 = i16;
                            i12 = i15;
                            i11 = i14;
                        }
                    } else {
                        i14 = i11;
                        if (Float.compare(this.f15502k.right, this.f15501j.right) != 0) {
                            HapticFeedbackUtils.m6371b(screenWriterActivity4);
                            break;
                        } else {
                            i13 = i16;
                            i12 = i15;
                            i11 = i14;
                        }
                    }
                } else {
                    i14 = i11;
                    i15 = i12;
                    if (Float.compare(this.f15502k.top, this.f15501j.top) != 0) {
                        HapticFeedbackUtils.m6371b(screenWriterActivity4);
                        break;
                    } else {
                        i13 = i16;
                        i12 = i15;
                        i11 = i14;
                    }
                }
            } else {
                i14 = i11;
                i15 = i12;
                i16 = i13;
                if (Float.compare(this.f15502k.left, this.f15501j.left) != 0) {
                    HapticFeedbackUtils.m6371b(screenWriterActivity4);
                    break;
                } else {
                    i13 = i16;
                    i12 = i15;
                    i11 = i14;
                }
            }
        }
        this.f15502k = new RectF(this.f15501j);
    }
}
