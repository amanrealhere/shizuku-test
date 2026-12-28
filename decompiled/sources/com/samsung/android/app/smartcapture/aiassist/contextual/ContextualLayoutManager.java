package com.samsung.android.app.smartcapture.aiassist.contextual;

import android.app.Activity;
import android.content.Context;
import android.widget.LinearLayout;
import androidx.appcompat.widget.SeslProgressBar;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/contextual/ContextualLayoutManager;", "", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ContextualLayoutManager {

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ int f10255e = 0;

    /* JADX INFO: renamed from: a */
    public final LinearLayout f10256a;

    /* JADX INFO: renamed from: b */
    public final LoggerBase f10257b;

    /* JADX INFO: renamed from: c */
    public final LinkedHashMap f10258c;

    /* JADX INFO: renamed from: d */
    public final ArrayList f10259d;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/contextual/ContextualLayoutManager$Companion;", "", "<init>", "()V", "MAX_CONTEXTUAL_CAPSULES", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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

    public ContextualLayoutManager(LinearLayout linearLayout) {
        this.f10256a = linearLayout;
        Logger.f13199a.getClass();
        this.f10257b = Logger.Companion.m6513b("ContextualLayoutManager");
        this.f10258c = new LinkedHashMap();
        this.f10259d = new ArrayList();
    }

    /* JADX INFO: renamed from: a */
    public final void m5561a() {
        LinearLayout linearLayout = this.f10256a;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
        }
        this.f10258c.clear();
        ArrayList arrayList = this.f10259d;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Context context = ((ContextualCapsuleAdaptor) it.next()).f10241l.getContext();
            AbstractC6405j.m14276d(context, "null cannot be cast to non-null type android.app.Activity");
            SeslProgressBar seslProgressBar = (SeslProgressBar) ((Activity) context).findViewById(R.id.progress_default);
            if (seslProgressBar != null) {
                seslProgressBar.setVisibility(8);
            }
        }
        arrayList.clear();
    }
}
