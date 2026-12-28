package com.samsung.android.app.smartcapture.screenshot.fragment;

import com.samsung.android.app.smartcapture.screenshot.ScreenshotUiService;
import com.samsung.android.app.smartcapture.screenshot.ScrollCaptureBaseServiceFragment;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class ServiceFragmentManager {

    /* JADX INFO: renamed from: a */
    public final ArrayList f14909a = new ArrayList();

    /* JADX INFO: renamed from: b */
    public ScreenshotUiService f14910b;

    public static class FragmentItem {

        /* JADX INFO: renamed from: a */
        public final ScrollCaptureBaseServiceFragment f14911a;

        public FragmentItem(ScrollCaptureBaseServiceFragment scrollCaptureBaseServiceFragment) {
            this.f14911a = scrollCaptureBaseServiceFragment;
        }
    }

    /* JADX INFO: renamed from: a */
    public final ArrayList m7373a(Class cls) {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f14909a.iterator();
        while (it.hasNext()) {
            ScrollCaptureBaseServiceFragment scrollCaptureBaseServiceFragment = ((FragmentItem) it.next()).f14911a;
            if (scrollCaptureBaseServiceFragment.getClass().getName().equals(cls.getName())) {
                arrayList.add(scrollCaptureBaseServiceFragment);
            }
        }
        return arrayList;
    }
}
