package dk;

import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.aliveshot.customview.HeroRectangleView;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.screenwriter.ScreenWriterActivity;
import com.samsung.android.app.smartcapture.screenwriter.herorect.HeroRectManager;
import com.samsung.android.app.smartcapture.screenwriter.utils.ScreenWriterUtils;
import com.samsung.android.spen.pen.engine.writingview.SpenWritingView;
import com.samsung.android.view.animation.SineInOut60;
import com.samsung.android.view.animation.SineInOut80;
import java.util.List;

/* JADX INFO: renamed from: dk.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC4002a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20772a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ HeroRectManager f20773b;

    public /* synthetic */ RunnableC4002a(HeroRectManager heroRectManager, int i11) {
        this.f20772a = i11;
        this.f20773b = heroRectManager;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [android.view.LayoutInflater] */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v21 */
    /* JADX WARN: Type inference failed for: r14v23 */
    /* JADX WARN: Type inference failed for: r14v25 */
    /* JADX WARN: Type inference failed for: r14v26 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9, types: [android.graphics.Rect] */
    /* JADX WARN: Type inference failed for: r15v0, types: [android.graphics.Rect] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v11 */
    @Override // java.lang.Runnable
    public final void run() {
        ?? r14;
        PointF delta;
        int i11;
        int i12;
        ?? r15;
        int i13 = this.f20772a;
        int i14 = R.id.smart_crop_icon_root_layout;
        ?? r5 = 0;
        HeroRectManager heroRectManager = this.f20773b;
        switch (i13) {
            case 0:
                heroRectManager.m7518a();
                break;
            case 1:
                List list = heroRectManager.f15509r;
                int i15 = heroRectManager.f15513v;
                ScreenWriterActivity screenWriterActivity = heroRectManager.f15492a;
                int dimensionPixelSize = screenWriterActivity.getResources().getDimensionPixelSize(R.dimen.smart_crop_icon_background_radius);
                int dimensionPixelSize2 = screenWriterActivity.getResources().getDimensionPixelSize(R.dimen.smart_crop_icon_right_top_margin);
                Animation animationLoadAnimation = AnimationUtils.loadAnimation(screenWriterActivity, R.anim.hero_block_entry_animation);
                animationLoadAnimation.setInterpolator(new SineInOut60());
                Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(screenWriterActivity, R.anim.hero_icon_entry_animation);
                animationLoadAnimation2.setInterpolator(new SineInOut60());
                ViewGroup viewGroup = heroRectManager.f15510s;
                viewGroup.removeAllViews();
                viewGroup.setVisibility(0);
                int i16 = 1;
                heroRectManager.f15498g = true;
                int i17 = 0;
                while (i17 < i15) {
                    View viewInflate = heroRectManager.f15512u.inflate(R.layout.flash_annotate_hero_layout, viewGroup, r5);
                    viewGroup.addView(viewInflate);
                    if (i15 == i16) {
                        r14 = heroRectManager.f15503l;
                    } else if (DeviceUtils.m6299X(screenWriterActivity)) {
                        ?? rect = new Rect((Rect) list.get(i17));
                        rect.offset(r5, -heroRectManager.f15508q);
                        r14 = rect;
                    } else {
                        r14 = (Rect) list.get(i17);
                    }
                    if (r14 == 0) {
                        Log.m6504d("HeroRectManager", "initHeroBlock, hero rect is null");
                        list = list;
                        r15 = r5;
                        i12 = i16;
                        i11 = i17;
                    } else {
                        boolean zM6311e0 = DeviceUtils.m6311e0(screenWriterActivity);
                        View viewFindViewById = viewInflate.findViewById(i14);
                        View viewFindViewById2 = viewInflate.findViewById(R.id.heroBlock_layout);
                        RectF rectF = new RectF((Rect) r14);
                        ScreenWriterActivity screenWriterActivity2 = heroRectManager.f15505n;
                        SpenWritingView spenWritingView = screenWriterActivity2.f15282H;
                        if (spenWritingView == null) {
                            Log.m6501a("ScreenWriterActivity", "getImageDelta, SpenView is null or not created");
                            delta = new PointF();
                        } else {
                            delta = spenWritingView.getDelta();
                        }
                        RectF rectFM7590e = ScreenWriterUtils.m7590e(rectF, delta, screenWriterActivity2.m7493o());
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) rectFM7590e.width(), (int) rectFM7590e.height());
                        i11 = i17;
                        layoutParams.setMargins(zM6311e0 ? 0 : (int) rectFM7590e.left, (int) rectFM7590e.top, zM6311e0 ? heroRectManager.m7520c((int) rectFM7590e.left) : 0, 0);
                        viewFindViewById2.setLayoutParams(layoutParams);
                        viewFindViewById2.setVisibility(0);
                        HeroRectangleView heroRectangleView = (HeroRectangleView) viewFindViewById2;
                        i12 = 1;
                        if (i15 == 1) {
                            heroRectangleView.f12840f = 0;
                        }
                        float f11 = dimensionPixelSize2;
                        int viewInset = (int) (((rectFM7590e.right - dimensionPixelSize) - f11) - heroRectangleView.getViewInset());
                        int viewInset2 = (int) (rectFM7590e.top + f11 + heroRectangleView.getViewInset());
                        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize);
                        r15 = 0;
                        layoutParams2.setMargins(zM6311e0 ? 0 : viewInset, viewInset2, zM6311e0 ? heroRectManager.m7520c(viewInset) : 0, 0);
                        viewFindViewById.setLayoutParams(layoutParams2);
                        viewFindViewById.setVisibility(0);
                        viewFindViewById.setTag(Integer.valueOf(i11));
                        viewFindViewById.setTooltipText(screenWriterActivity.getText(R.string.hero_rect_crop_icon));
                        viewFindViewById.setOnClickListener(heroRectManager.f15514w);
                        viewFindViewById2.startAnimation(animationLoadAnimation);
                        viewFindViewById.startAnimation(animationLoadAnimation2);
                    }
                    i17 = i11 + 1;
                    i16 = i12;
                    r5 = r15;
                    list = list;
                    viewGroup = viewGroup;
                    i14 = R.id.smart_crop_icon_root_layout;
                }
                break;
            default:
                Animation animationLoadAnimation3 = AnimationUtils.loadAnimation(heroRectManager.f15492a, R.anim.hero_icon_scaledown_animation);
                animationLoadAnimation3.setInterpolator(new SineInOut80());
                ViewGroup viewGroup2 = heroRectManager.f15510s;
                int childCount = viewGroup2.getChildCount();
                for (int i18 = 0; i18 < childCount; i18++) {
                    View viewFindViewById3 = viewGroup2.getChildAt(i18).findViewById(R.id.smart_crop_icon_root_layout);
                    viewFindViewById3.clearAnimation();
                    viewFindViewById3.startAnimation(animationLoadAnimation3);
                }
                heroRectManager.m7521d();
                break;
        }
    }
}
