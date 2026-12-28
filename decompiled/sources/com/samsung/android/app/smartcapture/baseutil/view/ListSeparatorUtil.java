package com.samsung.android.app.smartcapture.baseutil.view;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/view/ListSeparatorUtil;", "", "<init>", "()V", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ListSeparatorUtil {

    /* JADX INFO: renamed from: a */
    public static final ListSeparatorUtil f13462a = new ListSeparatorUtil();

    /* JADX INFO: renamed from: b */
    public static final List f13463b = AbstractC7333p.m15780j("ar", "fa", "ur", "ckb");

    private ListSeparatorUtil() {
    }

    /* JADX INFO: renamed from: a */
    public static String m6734a(ListSeparatorUtil listSeparatorUtil) {
        Locale locale = Locale.getDefault();
        AbstractC6405j.m14277e(locale, "getDefault(...)");
        listSeparatorUtil.getClass();
        String language = locale.getLanguage();
        if (AbstractC6405j.m14274b(language, Locale.JAPANESE.getLanguage())) {
            return "、";
        }
        if (AbstractC6405j.m14274b(language, Locale.CHINESE.getLanguage())) {
            return "，";
        }
        if (f13463b.contains(language)) {
            return "، ";
        }
        if (AbstractC6405j.m14274b(language, "am")) {
            return "፣ ";
        }
        return AbstractC6405j.m14274b(language, "my") ? "၊ " : ArcCommonLog.TAG_COMMA;
    }
}
