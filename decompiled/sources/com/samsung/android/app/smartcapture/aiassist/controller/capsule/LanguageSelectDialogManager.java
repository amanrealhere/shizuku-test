package com.samsung.android.app.smartcapture.aiassist.controller.capsule;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.baseutil.textextraction.ImageOverlayHelperWrapper;
import com.samsung.android.app.smartcapture.baseutil.textextraction.LanguageUtil;
import com.samsung.android.app.smartcapture.baseutil.view.ViewHelper;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;
import p527wj.RunnableC11458c;
import p552xg.ViewOnClickListenerC12030g;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/LanguageSelectDialogManager;", "", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class LanguageSelectDialogManager {

    /* JADX INFO: renamed from: n */
    public static final /* synthetic */ int f10831n = 0;

    /* JADX INFO: renamed from: a */
    public final Context f10832a;

    /* JADX INFO: renamed from: b */
    public final ImageOverlayHelperWrapper f10833b;

    /* JADX INFO: renamed from: c */
    public final boolean f10834c;

    /* JADX INFO: renamed from: d */
    public final TranslateRecentlyUsedLanguageManager f10835d;

    /* JADX INFO: renamed from: e */
    public final int f10836e;

    /* JADX INFO: renamed from: f */
    public final Function1 f10837f;

    /* JADX INFO: renamed from: g */
    public final LoggerBase f10838g;

    /* JADX INFO: renamed from: h */
    public String f10839h;

    /* JADX INFO: renamed from: i */
    public List f10840i;

    /* JADX INFO: renamed from: j */
    public final LinkedHashMap f10841j;

    /* JADX INFO: renamed from: k */
    public final LinearLayout f10842k;

    /* JADX INFO: renamed from: l */
    public final LinearLayout f10843l;

    /* JADX INFO: renamed from: m */
    public final LinearLayout f10844m;

    @Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/LanguageSelectDialogManager$Companion;", "", "<init>", "()V", "RECENTLY_USED_LANGUAGE_MAX_COUNT", "", "LANGUAGE_PACK_SETTINGS_ACTION", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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

    public LanguageSelectDialogManager(Context context, FrameLayout frameLayout, ImageOverlayHelperWrapper imageOverlayHelperWrapper, boolean z9, TranslateRecentlyUsedLanguageManager translateRecentlyUsedLanguageManager, int i11, Function1 function1) {
        this.f10832a = context;
        this.f10833b = imageOverlayHelperWrapper;
        this.f10834c = z9;
        this.f10835d = translateRecentlyUsedLanguageManager;
        this.f10836e = i11;
        this.f10837f = function1;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f10841j = linkedHashMap;
        this.f10842k = (LinearLayout) frameLayout.findViewById(R.id.lang_select_current_or_recently_used_language_group);
        this.f10843l = (LinearLayout) frameLayout.findViewById(R.id.lang_select_available_language_group);
        View viewFindViewById = frameLayout.findViewById(R.id.lang_select_add_languages_button);
        AbstractC6405j.m14277e(viewFindViewById, "findViewById(...)");
        LinearLayout linearLayout = (LinearLayout) viewFindViewById;
        this.f10844m = linearLayout;
        String str = z9 ? "Source" : "Target";
        Logger.Companion companion = Logger.f13199a;
        String strConcat = "LanguageSelectDialogManager".concat(str);
        companion.getClass();
        this.f10838g = Logger.Companion.m6513b(strConcat);
        String strM6703a = "Auto";
        if (z9) {
            LanguageItemView languageItemView = new LanguageItemView(context);
            ViewHelper.m6754a(languageItemView);
            LanguageUtil languageUtil = LanguageUtil.f13438a;
            Context context2 = languageItemView.getContext();
            AbstractC6405j.m14277e(context2, "getContext(...)");
            languageUtil.getClass();
            languageItemView.setLanguageLabel(LanguageUtil.m6705b(context2, "Auto"));
            languageItemView.setOnClickListener(new ViewOnClickListenerC12030g(this, 1));
            linkedHashMap.put("Auto", languageItemView);
        }
        linearLayout.setOnClickListener(new ViewOnClickListenerC12030g(this, 2));
        ViewHelper.m6754a(linearLayout);
        if (!z9) {
            strM6703a = imageOverlayHelperWrapper.m6703a();
            AbstractC6405j.m14275c(strM6703a);
        }
        this.f10839h = strM6703a;
        m5702c();
    }

    /* JADX INFO: renamed from: a */
    public final String m5700a() {
        String str = this.f10839h;
        if (str != null) {
            return str;
        }
        AbstractC6405j.m14283k("curLangCode");
        throw null;
    }

    /* JADX INFO: renamed from: b */
    public final void m5701b(LanguageItemView languageItemView) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : this.f10841j.entrySet()) {
            if (AbstractC6405j.m14274b((LanguageItemView) entry.getValue(), languageItemView)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        String str = (String) AbstractC7332o.m15721I(linkedHashMap.keySet());
        this.f10838g.m6514d(AbstractC2834b.m8492i("onLanguageItemClicked: ", str), new Object[0]);
        if (str == null) {
            return;
        }
        this.f10839h = str;
        this.f10837f.invoke(str);
    }

    /* JADX INFO: renamed from: c */
    public final void m5702c() {
        C6237f c6237f = AbstractC0899k0.f3948a;
        AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(ExecutorC6236e.f27668c), null, null, new LanguageSelectDialogManager$updateDialog$1(this, null), 3);
    }

    /* JADX INFO: renamed from: d */
    public final void m5703d() {
        LinkedHashMap linkedHashMap;
        List list = this.f10840i;
        if (list == null) {
            AbstractC6405j.m14283k("availableLanguages");
            throw null;
        }
        ArrayList<String> arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            linkedHashMap = this.f10841j;
            if (!zHasNext) {
                break;
            }
            Object next = it.next();
            if (!linkedHashMap.containsKey((String) next)) {
                arrayList.add(next);
            }
        }
        for (String str : arrayList) {
            LanguageItemView languageItemView = new LanguageItemView(this.f10832a);
            ViewHelper.m6754a(languageItemView);
            LanguageUtil languageUtil = LanguageUtil.f13438a;
            Context context = languageItemView.getContext();
            AbstractC6405j.m14277e(context, "getContext(...)");
            languageUtil.getClass();
            languageItemView.setLanguageLabel(LanguageUtil.m6705b(context, str));
            linkedHashMap.put(str, languageItemView);
            languageItemView.setOnClickListener(new ViewOnClickListenerC12030g(this, 0));
        }
        Set setKeySet = linkedHashMap.keySet();
        ArrayList<String> arrayList2 = new ArrayList();
        for (Object obj : setKeySet) {
            String str2 = (String) obj;
            List list2 = this.f10840i;
            if (list2 == null) {
                AbstractC6405j.m14283k("availableLanguages");
                throw null;
            }
            if (!list2.contains(str2)) {
                arrayList2.add(obj);
            }
        }
        for (String str3 : arrayList2) {
            LanguageUtil.f13438a.getClass();
            if (!LanguageUtil.m6706c(str3)) {
                LanguageItemView languageItemView2 = (LanguageItemView) linkedHashMap.get(str3);
                if (languageItemView2 != null) {
                    new Handler(Looper.getMainLooper()).post(new RunnableC11458c(5, this, languageItemView2));
                }
                linkedHashMap.remove(str3);
            }
        }
    }
}
