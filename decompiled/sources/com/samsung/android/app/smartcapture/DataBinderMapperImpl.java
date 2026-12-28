package com.samsung.android.app.smartcapture;

import android.util.SparseIntArray;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import p210i4.AbstractC5629c;
import p210i4.AbstractC5638l;
import p210i4.InterfaceC5630d;

/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends AbstractC5629c {

    /* JADX INFO: renamed from: a */
    public static final SparseIntArray f10118a = new SparseIntArray(0);

    @Override // p210i4.AbstractC5629c
    public final List collectDependencies() {
        ArrayList arrayList = new ArrayList(8);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.samsung.android.aidrawing.DataBinderMapperImpl());
        arrayList.add(new com.samsung.android.app.smartcapture.aiassist.DataBinderMapperImpl());
        arrayList.add(new com.samsung.android.app.smartcapture.screenrecorder.DataBinderMapperImpl());
        arrayList.add(new com.samsung.android.app.smartcapture.screenshot.DataBinderMapperImpl());
        arrayList.add(new com.samsung.android.app.smartcapture.screenwriter.DataBinderMapperImpl());
        arrayList.add(new com.samsung.android.app.smartcapture.smartselect.DataBinderMapperImpl());
        arrayList.add(new com.samsung.android.sdk.scs.p071ai.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // p210i4.AbstractC5629c
    public final AbstractC5638l getDataBinder(InterfaceC5630d interfaceC5630d, View view, int i11) {
        if (f10118a.get(i11) <= 0 || view.getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }

    @Override // p210i4.AbstractC5629c
    public final AbstractC5638l getDataBinder(InterfaceC5630d interfaceC5630d, View[] viewArr, int i11) {
        if (viewArr.length != 0 && f10118a.get(i11) > 0 && viewArr[0].getTag() == null) {
            throw new RuntimeException("view must have a tag");
        }
        return null;
    }
}
