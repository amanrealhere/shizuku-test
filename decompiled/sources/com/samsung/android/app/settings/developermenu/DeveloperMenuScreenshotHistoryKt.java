package com.samsung.android.app.settings.developermenu;

import ai.C0260c;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.net.Uri;
import android.provider.Settings;
import androidx.compose.foundation.layout.AbstractC0290c;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import com.samsung.android.app.settings.developermenu.ComposableSingletons$DeveloperMenuScreenshotHistoryKt;
import com.samsung.android.app.settings.developermenu.DeveloperMenuScreenshotHistoryKt;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p003a2.C0034i;
import p004a3.AbstractC0073a;
import p024b1.AbstractC0977g;
import p024b1.C0972b;
import p042c2.C1432h;
import p042c2.C1435i;
import p042c2.C1438j;
import p042c2.InterfaceC1441k;
import p081d2.AbstractC3787q0;
import p135f1.AbstractC4520m;
import p135f1.C4508a;
import p135f1.C4511d;
import p135f1.InterfaceC4519l;
import p163g0.AbstractC4961i;
import p163g0.AbstractC4978q0;
import p163g0.C4982s0;
import p299m1.C7047f;
import p299m1.C7064p;
import p302m4.C7152d;
import p382q0.AbstractC8454v2;
import p382q0.AbstractC8468z0;
import p383q1.C8490a;
import p395qg.C8575d;
import p395qg.C8581j;
import p450t0.C9629d;
import p450t0.C9641g1;
import p450t0.C9654l;
import p450t0.C9663o;
import p450t0.C9664o0;
import p450t0.InterfaceC9631d1;
import p450t0.InterfaceC9679t0;
import p474u9.AbstractC10117f6;
import p545x9.AbstractC11726g0;
import p566xx.AbstractC12165o;
import p578y9.AbstractC12396fa;
import p578y9.AbstractC12417gd;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002¨\u0006\u0002²\u0006\u0010\u0010\u0001\u001a\u0004\u0018\u00010\u00008\n@\nX\u008a\u008e\u0002"}, m14256d2 = {"Landroid/graphics/Bitmap;", "bitmap", "SmartCapture-6.3.51.8_aiRelease"}, m14257k = 2, m14258mv = {2, 2, 0}, m14260xi = 48)
public abstract class DeveloperMenuScreenshotHistoryKt {
    /* JADX INFO: renamed from: a */
    public static final void m5533a(long j11, InterfaceC4519l interfaceC4519l, C9663o c9663o, final int i11) {
        Object developerMenuScreenshotHistoryKt$AsyncImage$1$1;
        InterfaceC9679t0 interfaceC9679t0;
        final InterfaceC4519l interfaceC4519l2;
        final long j12 = j11;
        c9663o.m18844R(1737860822);
        int i12 = (c9663o.m18860e(j12) ? 4 : 2) | i11 | (c9663o.m18861f(interfaceC4519l) ? 32 : 16);
        if ((i12 & 19) == 18 && c9663o.m18879x()) {
            c9663o.m18838L();
            j12 = j12;
            interfaceC4519l2 = interfaceC4519l;
        } else {
            Context context = (Context) c9663o.m18866k(AbstractC3787q0.f20152b);
            int i13 = i12 & 14;
            boolean z9 = i13 == 4;
            Object objM18834G = c9663o.m18834G();
            Object obj = C9654l.f39858a;
            if (z9 || objM18834G == obj) {
                objM18834G = C9629d.m18748F(null, C9664o0.f39924f);
                c9663o.m18852Z(objM18834G);
            }
            InterfaceC9679t0 interfaceC9679t1 = (InterfaceC9679t0) objM18834G;
            Long lValueOf = Long.valueOf(j12);
            boolean zM18861f = c9663o.m18861f(interfaceC9679t1) | (i13 == 4) | c9663o.m18863h(context);
            Object objM18834G2 = c9663o.m18834G();
            if (zM18861f || objM18834G2 == obj) {
                interfaceC9679t0 = interfaceC9679t1;
                developerMenuScreenshotHistoryKt$AsyncImage$1$1 = new DeveloperMenuScreenshotHistoryKt$AsyncImage$1$1(j12, interfaceC9679t0, context, null);
                c9663o.m18852Z(developerMenuScreenshotHistoryKt$AsyncImage$1$1);
            } else {
                developerMenuScreenshotHistoryKt$AsyncImage$1$1 = objM18834G2;
                interfaceC9679t0 = interfaceC9679t1;
            }
            C9629d.m18763d(lValueOf, (Function2) developerMenuScreenshotHistoryKt$AsyncImage$1$1, c9663o);
            Bitmap bitmapCreateBitmap = (Bitmap) interfaceC9679t0.getValue();
            if (bitmapCreateBitmap == null) {
                bitmapCreateBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
                AbstractC6405j.m14277e(bitmapCreateBitmap, "createBitmap(...)");
            }
            C7047f c7047f = new C7047f(bitmapCreateBitmap);
            int i14 = ((i12 << 3) & 896) | 24624;
            C4511d c4511d = C4508a.f22155e;
            boolean zM18861f2 = c9663o.m18861f(c7047f);
            Object objM18834G3 = c9663o.m18834G();
            if (zM18861f2 || objM18834G3 == obj) {
                C8490a c8490a = new C8490a(c7047f, AbstractC12396fa.m21909a(bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight()));
                c8490a.f36000g = 1;
                c9663o.m18852Z(c8490a);
                objM18834G3 = c8490a;
            }
            interfaceC4519l2 = interfaceC4519l;
            AbstractC10117f6.m19357a((C8490a) objM18834G3, interfaceC4519l2, c4511d, C0034i.f84a, c9663o, i14 & 4194288);
        }
        C9641g1 c9641g1M18873r = c9663o.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new Function2(j12, interfaceC4519l2, i11) { // from class: qg.t

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ long f36254a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ InterfaceC4519l f36255b;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iM18758P = C9629d.m18758P(1);
                    DeveloperMenuScreenshotHistoryKt.m5533a(this.f36254a, this.f36255b, (C9663o) obj2, iM18758P);
                    return Unit.f28134a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m5534b(final Function0 hideDialog, C9663o c9663o, int i11) {
        Object next;
        List list;
        AbstractC6405j.m14278f(hideDialog, "hideDialog");
        c9663o.m18844R(-1285048822);
        if ((i11 & 3) == 2 && c9663o.m18879x()) {
            c9663o.m18838L();
        } else {
            Context context = (Context) c9663o.m18866k(AbstractC3787q0.f20152b);
            Object objM18834G = c9663o.m18834G();
            Object obj = C9654l.f39858a;
            if (objM18834G == obj) {
                ArrayList arrayList = new ArrayList();
                Uri uri = Uri.parse("content://secmedia/media/");
                String[] strArr = {"_id", "media_id", "title"};
                String string = Settings.System.getString(context.getContentResolver(), "screenshot_current_save_dir");
                if (string == null) {
                    string = "external_primary:DCIM/Screenshots/";
                }
                Cursor cursorQuery = context.getContentResolver().query(uri, strArr, "(relative_path LIKE ? OR relative_path LIKE ? OR sef_file_types LIKE ?)", new String[]{AbstractC2834b.m8493j("%%", AbstractC12165o.m21655J(string, "external_primary:"), "%%"), AbstractC2834b.m8493j("%%", AbstractC12165o.m21655J("external_primary:DCIM/Screenshots/", "external_primary:"), "%%"), "%%3153%%"}, "media_id DESC");
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.getCount() != 0) {
                            int columnIndex = cursorQuery.getColumnIndex("_id");
                            int columnIndex2 = cursorQuery.getColumnIndex("media_id");
                            int columnIndex3 = cursorQuery.getColumnIndex("title");
                            while (cursorQuery.moveToNext()) {
                                long j11 = cursorQuery.getLong(columnIndex);
                                long j12 = cursorQuery.getLong(columnIndex2);
                                String string2 = cursorQuery.getString(columnIndex3);
                                AbstractC6405j.m14275c(string2);
                                arrayList.add(new ScreenshotItem(j11, j12, string2));
                            }
                        }
                        cursorQuery.close();
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            AbstractC12417gd.m21935a(cursorQuery, th2);
                            throw th3;
                        }
                    }
                }
                Cursor cursorQuery2 = context.getContentResolver().query(Uri.parse("content://secmedia/cmh/scene"), new String[]{"scene_type", "sec_media_id", "scene_name"}, "(scene_type == ?)", new String[]{String.valueOf(4)}, null);
                if (cursorQuery2 != null) {
                    try {
                        if (cursorQuery2.getCount() != 0) {
                            int columnIndex4 = cursorQuery2.getColumnIndex("sec_media_id");
                            int columnIndex5 = cursorQuery2.getColumnIndex("scene_name");
                            while (cursorQuery2.moveToNext()) {
                                long j13 = cursorQuery2.getLong(columnIndex4);
                                String string3 = cursorQuery2.getString(columnIndex5);
                                Iterator it = arrayList.iterator();
                                do {
                                    if (!it.hasNext()) {
                                        next = null;
                                        break;
                                    }
                                    next = it.next();
                                } while (((ScreenshotItem) next).f10092a != j13);
                                ScreenshotItem screenshotItem = (ScreenshotItem) next;
                                if (screenshotItem != null && (list = screenshotItem.f10095d) != null) {
                                    AbstractC6405j.m14275c(string3);
                                    list.add(string3);
                                }
                            }
                        }
                        cursorQuery2.close();
                    } catch (Throwable th4) {
                        try {
                            throw th4;
                        } catch (Throwable th5) {
                            AbstractC12417gd.m21935a(cursorQuery2, th4);
                            throw th5;
                        }
                    }
                }
                objM18834G = AbstractC7332o.m15754p0(arrayList, new Comparator() { // from class: com.samsung.android.app.settings.developermenu.DeveloperMenuScreenshotHistoryKt$ScreenshotHistoryDialog$lambda$0$$inlined$sortedByDescending$1
                    @Override // java.util.Comparator
                    public final int compare(Object obj2, Object obj3) {
                        return AbstractC11726g0.m21021b(Long.valueOf(((ScreenshotItem) obj3).f10092a), Long.valueOf(((ScreenshotItem) obj2).f10092a));
                    }
                });
                c9663o.m18852Z(objM18834G);
            }
            List list2 = (List) objM18834G;
            final int size = list2.size();
            final int i12 = 0;
            if (!list2.isEmpty()) {
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    if (((ScreenshotItem) it2.next()).f10095d.isEmpty() && (i12 = i12 + 1) < 0) {
                        AbstractC7333p.m15784n();
                        throw null;
                    }
                }
            }
            final int i13 = size - i12;
            boolean zM18863h = c9663o.m18863h(context);
            Object objM18834G2 = c9663o.m18834G();
            if (zM18863h || objM18834G2 == obj) {
                objM18834G2 = new C8581j(context, 1);
                c9663o.m18852Z(objM18834G2);
            }
            Function1 function1 = (Function1) objM18834G2;
            Object objM18834G3 = c9663o.m18834G();
            if (objM18834G3 == obj) {
                objM18834G3 = new C7152d(4, hideDialog);
                c9663o.m18852Z(objM18834G3);
            }
            C0972b c0972bM2520b = AbstractC0977g.m2520b(-161153454, new Function2() { // from class: qg.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) throws Throwable {
                    C9663o c9663o2 = (C9663o) obj2;
                    if ((((Integer) obj3).intValue() & 3) == 2 && c9663o2.m18879x()) {
                        c9663o2.m18838L();
                    } else {
                        FillElement fillElement = AbstractC0290c.f1289a;
                        C4982s0 c4982s0M12409a = AbstractC4978q0.m12409a(AbstractC4961i.f23486a, c9663o2, 48);
                        int i14 = c9663o2.f39893P;
                        InterfaceC9631d1 interfaceC9631d1M18868m = c9663o2.m18868m();
                        InterfaceC4519l interfaceC4519lM11936c = AbstractC4520m.m11936c(fillElement, c9663o2);
                        InterfaceC1441k.f5830g.getClass();
                        C1435i c1435i = C1438j.f5799b;
                        c9663o2.m18846T();
                        if (c9663o2.f39892O) {
                            c9663o2.m18867l(c1435i);
                        } else {
                            c9663o2.m18858c0();
                        }
                        C9629d.m18755M(c4982s0M12409a, C1438j.f5803f, c9663o2);
                        C9629d.m18755M(interfaceC9631d1M18868m, C1438j.f5802e, c9663o2);
                        C1432h c1432h = C1438j.f5804g;
                        if (c9663o2.f39892O || !AbstractC6405j.m14274b(c9663o2.m18834G(), Integer.valueOf(i14))) {
                            AbstractC0073a.m173y(i14, c9663o2, i14, c1432h);
                        }
                        C9629d.m18755M(interfaceC4519lM11936c, C1438j.f5801d, c9663o2);
                        String str = "Total: " + size + ", Analyzed: " + i13 + ", Unknown: " + i12;
                        if (1.0f <= 0.0d) {
                            throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero");
                        }
                        AbstractC8454v2.m17528b(str, new LayoutWeightElement(1.0f, true), C7064p.f30206c, 0L, 0L, 0L, 0, false, 0, 0, null, c9663o2, 384, 131064);
                        Function0 function0 = hideDialog;
                        boolean zM18861f = c9663o2.m18861f(function0);
                        Object objM18834G4 = c9663o2.m18834G();
                        if (zM18861f || objM18834G4 == C9654l.f39858a) {
                            objM18834G4 = new C7152d(5, function0);
                            c9663o2.m18852Z(objM18834G4);
                        }
                        ComposableSingletons$DeveloperMenuScreenshotHistoryKt.f10061a.getClass();
                        AbstractC8468z0.m17535f((Function0) objM18834G4, null, false, null, null, null, ComposableSingletons$DeveloperMenuScreenshotHistoryKt.f10062b, c9663o2, 805306368);
                        c9663o2.m18871p(true);
                    }
                    return Unit.f28134a;
                }
            }, c9663o);
            ComposableSingletons$DeveloperMenuScreenshotHistoryKt.f10061a.getClass();
            AbstractC8468z0.m17530a((Function0) objM18834G3, c0972bM2520b, null, null, ComposableSingletons$DeveloperMenuScreenshotHistoryKt.f10063c, AbstractC0977g.m2520b(-839668585, new C0260c(5, list2, function1), c9663o), null, 0L, 0L, 0L, 0L, 0.0f, null, c9663o, 1769520, 16284);
        }
        C9641g1 c9641g1M18873r = c9663o.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C8575d(hideDialog, i11, 13);
        }
    }
}
