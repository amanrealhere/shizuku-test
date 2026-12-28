package com.samsung.android.app.smartcapture.aiassist.controller.capsule.layout;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import ch.ViewOnLayoutChangeListenerC1703b;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleResourceManager;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.TextButtonManager;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.AbstractCapsuleAdaptor;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.BasicCapsuleView;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.layout.CapsuleLayoutManager;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.util.OutGlowCapsuleHelper;
import com.samsung.android.app.smartcapture.aiassist.p061vi.util.DimensionUtilsKt;
import com.samsung.android.app.smartcapture.aiassist.view.capsule.ExternalSearchButtonLayout;
import com.samsung.android.app.smartcapture.aiassist.view.capsule.MoreButtonLayout;
import com.samsung.android.app.smartcapture.aiassist.view.capsule.TextButtonLayout;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.baseutil.memory.MemoryCache;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import p021ay.C0901l;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/layout/CapsuleLayoutManager;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/layout/AbstractLayoutManager;", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class CapsuleLayoutManager extends AbstractLayoutManager {

    /* JADX INFO: renamed from: n */
    public static final Companion f11063n = new Companion(0);

    /* JADX INFO: renamed from: o */
    public static final float f11064o = DimensionUtilsKt.m6136a(8.0f);

    /* JADX INFO: renamed from: a */
    public int f11065a;

    /* JADX INFO: renamed from: b */
    public final LoggerBase f11066b;

    /* JADX INFO: renamed from: c */
    public final FrameLayout f11067c;

    /* JADX INFO: renamed from: d */
    public boolean f11068d;

    /* JADX INFO: renamed from: e */
    public TextButtonManager f11069e;

    /* JADX INFO: renamed from: f */
    public boolean f11070f;

    /* JADX INFO: renamed from: g */
    public final LinearLayout f11071g;

    /* JADX INFO: renamed from: h */
    public final LinearLayout f11072h;

    /* JADX INFO: renamed from: i */
    public final MoreButtonLayout f11073i;

    /* JADX INFO: renamed from: j */
    public final TextButtonLayout f11074j;

    /* JADX INFO: renamed from: k */
    public final ExternalSearchButtonLayout f11075k;

    /* JADX INFO: renamed from: l */
    public final ViewOnLayoutChangeListenerC1703b f11076l;

    /* JADX INFO: renamed from: m */
    public final CapsuleResourceManager f11077m;

    @Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0006¨\u0006\n"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/layout/CapsuleLayoutManager$Companion;", "", "<init>", "()V", "", "CAPSULE_OUTSIDE_TOP", "I", "CAPSULE_OUTSIDE_BOTTOM", "CAPSULE_OUTSIDE_TOP_WITH_TOOLBAR", "CAPSULE_INSIDE", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: Type inference failed for: r0v20, types: [ch.b] */
    public CapsuleLayoutManager(View rootView, final C0901l c0901l) {
        AbstractC6405j.m14278f(rootView, "rootView");
        this.f11065a = 1;
        Logger.f13199a.getClass();
        this.f11066b = Logger.Companion.m6513b("CapsuleLayoutManager");
        View viewFindViewById = rootView.findViewById(R.id.capsule_layout_container);
        AbstractC6405j.m14277e(viewFindViewById, "findViewById(...)");
        this.f11071g = (LinearLayout) viewFindViewById;
        View viewFindViewById2 = rootView.findViewById(R.id.basic_capsule_container);
        AbstractC6405j.m14277e(viewFindViewById2, "findViewById(...)");
        this.f11072h = (LinearLayout) viewFindViewById2;
        View viewFindViewById3 = rootView.findViewById(R.id.more_root_layout);
        AbstractC6405j.m14277e(viewFindViewById3, "findViewById(...)");
        this.f11073i = (MoreButtonLayout) viewFindViewById3;
        View viewFindViewById4 = rootView.findViewById(R.id.text_button_layout);
        AbstractC6405j.m14277e(viewFindViewById4, "findViewById(...)");
        this.f11074j = (TextButtonLayout) viewFindViewById4;
        View viewFindViewById5 = rootView.findViewById(R.id.external_search_button_layout);
        AbstractC6405j.m14277e(viewFindViewById5, "findViewById(...)");
        this.f11075k = (ExternalSearchButtonLayout) viewFindViewById5;
        this.f11076l = new View.OnLayoutChangeListener() { // from class: ch.b
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
                LinearLayout linearLayout = this.f6732a.f11071g;
                if (view == null) {
                    CapsuleLayoutManager.Companion companion = CapsuleLayoutManager.f11063n;
                    return;
                }
                c0901l.invoke(Integer.valueOf((linearLayout.getWidth() / 2) + i11), Integer.valueOf(i12), Integer.valueOf(linearLayout.getHeight()));
            }
        };
        CapsuleResourceManager.f10810b.getClass();
        CapsuleResourceManager capsuleResourceManager = CapsuleResourceManager.f10811c;
        if (capsuleResourceManager == null) {
            capsuleResourceManager = new CapsuleResourceManager();
            CapsuleResourceManager.f10811c = capsuleResourceManager;
        }
        this.f11077m = capsuleResourceManager;
        View viewFindViewById6 = rootView.findViewById(R.id.capsule_root_layout);
        ((FrameLayout) viewFindViewById6).addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.samsung.android.app.smartcapture.aiassist.controller.capsule.layout.CapsuleLayoutManager$1$1
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v5) {
                AbstractC6405j.m14278f(v5, "v");
                this.f11078a.f11066b.m6514d("onViewAttachedToWindow", new Object[0]);
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v5) {
                AbstractC6405j.m14278f(v5, "v");
                CapsuleLayoutManager capsuleLayoutManager = this.f11078a;
                capsuleLayoutManager.f11066b.m6514d("onViewDetachedFromWindow", new Object[0]);
                OutGlowCapsuleHelper.f11277a.m5811c();
                MemoryCache memoryCache = capsuleLayoutManager.f11077m.f10812a;
                Iterator it = AbstractC7332o.m15762v0(memoryCache.f13241b.snapshot().values()).iterator();
                while (it.hasNext()) {
                    ((Bitmap) it.next()).recycle();
                }
                memoryCache.f13241b.evictAll();
            }
        });
        AbstractC6405j.m14277e(viewFindViewById6, "apply(...)");
        this.f11067c = (FrameLayout) viewFindViewById6;
    }

    /* JADX INFO: renamed from: b */
    public static int m5774b(CapsuleLayoutManager capsuleLayoutManager, List capsuleAdaptorList) {
        capsuleLayoutManager.getClass();
        AbstractC6405j.m14278f(capsuleAdaptorList, "capsuleAdaptorList");
        Iterator it = capsuleAdaptorList.iterator();
        int iM5717r = 0;
        while (it.hasNext()) {
            AbstractCapsuleAdaptor abstractCapsuleAdaptor = (AbstractCapsuleAdaptor) it.next();
            BasicCapsuleView basicCapsuleView = abstractCapsuleAdaptor.f10868i;
            AbstractC6405j.m14275c(basicCapsuleView);
            iM5717r += (int) abstractCapsuleAdaptor.m5717r(basicCapsuleView);
        }
        return capsuleLayoutManager.m5775c() + iM5717r;
    }

    /* JADX INFO: renamed from: c */
    public final int m5775c() {
        return this.f11073i.getMoreButtonWidth() + this.f11075k.getSearchButtonLayoutWidth() + this.f11074j.getTextButtonLayoutWidth();
    }

    /* JADX INFO: renamed from: d */
    public final int m5776d() {
        Resources resources = this.f11072h.getContext().getResources();
        if (!this.f11075k.isDisplayed && !this.f11074j.isDisplayed) {
            return resources.getDimensionPixelSize(R.dimen.ai_select_toolbar_capsule_start_end_margin) - resources.getDimensionPixelSize(R.dimen.ai_select_toolbar_layout_start_end_margin);
        }
        return resources.getDimensionPixelSize(R.dimen.ai_select_capsule_margin_offset_by_text_and_more_button) + resources.getDimensionPixelSize(R.dimen.ai_select_toolbar_capsule_start_end_margin);
    }
}
