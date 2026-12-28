package p005a4;

import android.content.ContentProviderClient;
import android.content.ContentUris;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.RemoteException;
import android.os.Trace;
import android.util.Log;
import com.samsung.android.sesl.token.SeslTokenTypography;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import p276l3.AbstractC6550b;
import p301m3.AbstractC7144g;
import p367p5.C8164u0;
import p522w9.AbstractC11001cd;

/* JADX INFO: renamed from: a4.e */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0093e {

    /* JADX INFO: renamed from: a */
    public static final C8164u0 f244a = new C8164u0(2);

    /* JADX INFO: renamed from: b */
    public static final C0091c f245b = new C0091c(0);

    /* JADX INFO: renamed from: a */
    public static C0099k m300a(Context context, List list) {
        Trace.beginSection(AbstractC11001cd.m20352a("FontProvider.getFontFamilyResult"));
        try {
            ArrayList arrayList = new ArrayList();
            for (int i11 = 0; i11 < list.size(); i11++) {
                C0094f c0094f = (C0094f) list.get(i11);
                String str = c0094f.f250e;
                Typeface typefaceM15486e = AbstractC7144g.m15486e(str);
                if (typefaceM15486e == null || AbstractC7144g.m15487f(typefaceM15486e) == null) {
                    ProviderInfo providerInfoM301b = m301b(context.getPackageManager(), c0094f, context.getResources());
                    if (providerInfoM301b == null) {
                        return new C0099k(0);
                    }
                    arrayList.add(m302c(context, c0094f, providerInfoM301b.authority));
                } else {
                    arrayList.add(new C0100l[]{new C0100l(str, c0094f.f251f)});
                }
            }
            return new C0099k(0, arrayList);
        } finally {
            Trace.endSection();
        }
    }

    /* JADX INFO: renamed from: b */
    public static ProviderInfo m301b(PackageManager packageManager, C0094f c0094f, Resources resources) {
        C0091c c0091c = f245b;
        C8164u0 c8164u0 = f244a;
        Trace.beginSection(AbstractC11001cd.m20352a("FontProvider.getProvider"));
        try {
            List listM14606k = c0094f.f249d;
            String str = c0094f.f246a;
            String str2 = c0094f.f247b;
            if (listM14606k == null) {
                listM14606k = AbstractC6550b.m14606k(resources, 0);
            }
            C0092d c0092d = new C0092d();
            c0092d.f241a = str;
            c0092d.f242b = str2;
            c0092d.f243c = listM14606k;
            ProviderInfo providerInfo = (ProviderInfo) c8164u0.m17290h(c0092d);
            if (providerInfo != null) {
                Trace.endSection();
                return providerInfo;
            }
            ProviderInfo providerInfoResolveContentProvider = packageManager.resolveContentProvider(str, 0);
            if (providerInfoResolveContentProvider == null) {
                throw new PackageManager.NameNotFoundException("No package found for authority: " + str);
            }
            if (!providerInfoResolveContentProvider.packageName.equals(str2)) {
                throw new PackageManager.NameNotFoundException("Found content provider " + str + ", but package was not " + str2);
            }
            Signature[] signatureArr = packageManager.getPackageInfo(providerInfoResolveContentProvider.packageName, 64).signatures;
            ArrayList arrayList = new ArrayList();
            for (Signature signature : signatureArr) {
                arrayList.add(signature.toByteArray());
            }
            Collections.sort(arrayList, c0091c);
            for (int i11 = 0; i11 < listM14606k.size(); i11++) {
                ArrayList arrayList2 = new ArrayList((Collection) listM14606k.get(i11));
                Collections.sort(arrayList2, c0091c);
                if (arrayList.size() == arrayList2.size()) {
                    int i12 = 0;
                    while (true) {
                        if (i12 >= arrayList.size()) {
                            c8164u0.m17294l(c0092d, providerInfoResolveContentProvider);
                            Trace.endSection();
                            return providerInfoResolveContentProvider;
                        }
                        if (!Arrays.equals((byte[]) arrayList.get(i12), (byte[]) arrayList2.get(i12))) {
                            break;
                        }
                        i12++;
                    }
                }
            }
            Trace.endSection();
            return null;
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: c */
    public static C0100l[] m302c(Context context, C0094f c0094f, String str) {
        Trace.beginSection(AbstractC11001cd.m20352a("FontProvider.query"));
        try {
            ArrayList arrayList = new ArrayList();
            Uri uriBuild = new Uri.Builder().scheme("content").authority(str).build();
            Uri uriBuild2 = new Uri.Builder().scheme("content").authority(str).appendPath("file").build();
            ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(uriBuild);
            Cursor cursorQuery = null;
            try {
                String[] strArr = {"_id", "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"};
                Trace.beginSection(AbstractC11001cd.m20352a("ContentQueryWrapper.query"));
                try {
                    String[] strArr2 = {c0094f.f248c};
                    if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                        try {
                            cursorQuery = contentProviderClientAcquireUnstableContentProviderClient.query(uriBuild, strArr, "query = ?", strArr2, null, null);
                        } catch (RemoteException e2) {
                            Log.w("FontsProvider", "Unable to query the content provider", e2);
                        }
                    }
                    Trace.endSection();
                    if (cursorQuery != null && cursorQuery.getCount() > 0) {
                        int columnIndex = cursorQuery.getColumnIndex("result_code");
                        ArrayList arrayList2 = new ArrayList();
                        int columnIndex2 = cursorQuery.getColumnIndex("_id");
                        int columnIndex3 = cursorQuery.getColumnIndex("file_id");
                        int columnIndex4 = cursorQuery.getColumnIndex("font_ttc_index");
                        int columnIndex5 = cursorQuery.getColumnIndex("font_weight");
                        int columnIndex6 = cursorQuery.getColumnIndex("font_italic");
                        while (cursorQuery.moveToNext()) {
                            int i11 = columnIndex != -1 ? cursorQuery.getInt(columnIndex) : 0;
                            arrayList2.add(new C0100l(columnIndex3 == -1 ? ContentUris.withAppendedId(uriBuild, cursorQuery.getLong(columnIndex2)) : ContentUris.withAppendedId(uriBuild2, cursorQuery.getLong(columnIndex3)), columnIndex4 != -1 ? cursorQuery.getInt(columnIndex4) : 0, columnIndex5 != -1 ? cursorQuery.getInt(columnIndex5) : SeslTokenTypography.FontWeight.basic_token_sys_font_weight_400_regular, columnIndex6 != -1 && cursorQuery.getInt(columnIndex6) == 1, i11));
                        }
                        arrayList = arrayList2;
                    }
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                        contentProviderClientAcquireUnstableContentProviderClient.close();
                    }
                    C0100l[] c0100lArr = (C0100l[]) arrayList.toArray(new C0100l[0]);
                    Trace.endSection();
                    return c0100lArr;
                } catch (Throwable th2) {
                    Trace.endSection();
                    throw th2;
                }
            } catch (Throwable th3) {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                    contentProviderClientAcquireUnstableContentProviderClient.close();
                }
                throw th3;
            }
        } catch (Throwable th4) {
            Trace.endSection();
            throw th4;
        }
    }
}
