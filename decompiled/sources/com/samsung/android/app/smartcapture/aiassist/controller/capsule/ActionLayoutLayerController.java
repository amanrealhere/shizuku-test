package com.samsung.android.app.smartcapture.aiassist.controller.capsule;

import android.view.View;
import android.widget.LinearLayout;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.controller.textextraction.TextExtractionViewModel;
import com.samsung.android.app.smartcapture.aiassist.translate.TranslateLayoutManager;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6866o;
import p522w9.AbstractC11248pe;
import p552xg.C12028e;
import q00.AbstractC8471a;
import th.C9795c;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/ActionLayoutLayerController;", "", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ActionLayoutLayerController {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ int f10709f = 0;

    /* JADX INFO: renamed from: a */
    public final LoggerBase f10710a;

    /* JADX INFO: renamed from: b */
    public int f10711b;

    /* JADX INFO: renamed from: c */
    public C12028e f10712c;

    /* JADX INFO: renamed from: d */
    public final LinearLayout f10713d;

    /* JADX INFO: renamed from: e */
    public final C6866o f10714e;

    @Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/ActionLayoutLayerController$Companion;", "", "<init>", "()V", "ACTION_LAYER_DEFAULT", "", "ACTION_LAYER_TRANSLATE", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
    }

    public ActionLayoutLayerController(View rootView, TextExtractionViewModel textExtractionViewModel) {
        AbstractC6405j.m14278f(rootView, "rootView");
        AbstractC6405j.m14278f(textExtractionViewModel, "textExtractionViewModel");
        Logger.f13199a.getClass();
        this.f10710a = Logger.Companion.m6513b("ActionLayoutLayerController");
        this.f10713d = (LinearLayout) rootView.findViewById(R.id.basic_capsule_container);
        this.f10714e = AbstractC11248pe.m20529b(new C9795c(textExtractionViewModel, 1));
    }

    /* JADX INFO: renamed from: a */
    public final void m5658a(int i11) {
        this.f10710a.mo6511c(AbstractC8471a.m17545f(i11, "requestedLayer = "), new Object[0]);
        this.f10711b = i11;
        m5659b();
        C12028e c12028e = this.f10712c;
        if (c12028e != null) {
            c12028e.invoke();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m5659b() {
        int i11 = this.f10711b;
        C6866o c6866o = this.f10714e;
        LinearLayout linearLayout = this.f10713d;
        if (i11 == 1) {
            Rune.f13043a.getClass();
            if (Rune.f13008I0) {
                linearLayout.setVisibility(8);
                TranslateLayoutManager translateLayoutManager = (TranslateLayoutManager) c6866o.getValue();
                if (translateLayoutManager != null) {
                    translateLayoutManager.m6052d(true);
                    return;
                }
                return;
            }
        }
        linearLayout.setVisibility(0);
        TranslateLayoutManager translateLayoutManager2 = (TranslateLayoutManager) c6866o.getValue();
        if (translateLayoutManager2 != null) {
            translateLayoutManager2.m6052d(false);
        }
    }
}
