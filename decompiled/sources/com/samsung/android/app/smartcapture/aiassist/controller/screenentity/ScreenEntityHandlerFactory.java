package com.samsung.android.app.smartcapture.aiassist.controller.screenentity;

import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7315c0;
import mu.AbstractC7333p;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/screenentity/ScreenEntityHandlerFactory;", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ScreenEntityHandlerFactory {

    /* JADX INFO: renamed from: a */
    public final BarcodeEntityHandler f11556a;

    /* JADX INFO: renamed from: b */
    public final TextEntityHandler f11557b;

    /* JADX INFO: renamed from: c */
    public final NamedTextEntityHandler f11558c;

    /* JADX INFO: renamed from: d */
    public final ObjectEntityHandler f11559d;

    /* JADX INFO: renamed from: e */
    public final MultimodalEntityHandler f11560e;

    /* JADX INFO: renamed from: f */
    public final HeroEntityHandler f11561f;

    /* JADX INFO: renamed from: g */
    public final LinkedHashMap f11562g;

    public ScreenEntityHandlerFactory(BarcodeEntityHandler barcodeEntityHandler, BoundaryEntityHandler boundaryEntityHandler, TextEntityHandler textEntityHandler, NamedTextEntityHandler namedTextEntityHandler, ObjectEntityHandler objectEntityHandler, MultimodalEntityHandler multimodalEntityHandler, HeroEntityHandler heroEntityHandler, TableEntityHandler tableEntityHandler, IconEntityHandler iconEntityHandler) {
        AbstractC6405j.m14278f(barcodeEntityHandler, "barcodeEntityHandler");
        AbstractC6405j.m14278f(boundaryEntityHandler, "boundaryEntityHandler");
        AbstractC6405j.m14278f(textEntityHandler, "textEntityHandler");
        AbstractC6405j.m14278f(namedTextEntityHandler, "namedTextEntityHandler");
        AbstractC6405j.m14278f(objectEntityHandler, "objectEntityHandler");
        AbstractC6405j.m14278f(multimodalEntityHandler, "multimodalEntityHandler");
        AbstractC6405j.m14278f(heroEntityHandler, "heroEntityHandler");
        AbstractC6405j.m14278f(tableEntityHandler, "tableEntityHandler");
        AbstractC6405j.m14278f(iconEntityHandler, "iconEntityHandler");
        this.f11556a = barcodeEntityHandler;
        this.f11557b = textEntityHandler;
        this.f11558c = namedTextEntityHandler;
        this.f11559d = objectEntityHandler;
        this.f11560e = multimodalEntityHandler;
        this.f11561f = heroEntityHandler;
        List listM15780j = AbstractC7333p.m15780j(barcodeEntityHandler, boundaryEntityHandler, textEntityHandler, namedTextEntityHandler, objectEntityHandler, multimodalEntityHandler, heroEntityHandler, tableEntityHandler, iconEntityHandler);
        int iM15647a = AbstractC7315c0.m15647a(AbstractC7333p.m15774d(listM15780j, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iM15647a < 16 ? 16 : iM15647a);
        for (Object obj : listM15780j) {
            linkedHashMap.put(((ScreenEntityProcessable) obj).getF11550b(), obj);
        }
        this.f11562g = linkedHashMap;
    }
}
