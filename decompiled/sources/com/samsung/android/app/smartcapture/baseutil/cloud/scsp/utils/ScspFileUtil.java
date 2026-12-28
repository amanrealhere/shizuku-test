package com.samsung.android.app.smartcapture.baseutil.cloud.scsp.utils;

import kotlin.Metadata;
import mu.AbstractC7332o;
import p534wx.AbstractC11564l;
import p566xx.C12161k;
import p566xx.C12163m;
import p566xx.InterfaceC12160j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/cloud/scsp/utils/ScspFileUtil;", "", "<init>", "()V", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ScspFileUtil {

    /* JADX INFO: renamed from: a */
    public static final ScspFileUtil f12923a = new ScspFileUtil();

    private ScspFileUtil() {
    }

    /* JADX INFO: renamed from: a */
    public static String m6256a(String str) {
        InterfaceC12160j interfaceC12160j = (InterfaceC12160j) AbstractC7332o.m15730R(AbstractC11564l.m20819l(C12163m.m21639c(new C12163m("\\d+(?:\\.\\d+)+"), str)));
        return interfaceC12160j != null ? ((C12161k) interfaceC12160j).m21637c() : "";
    }
}
