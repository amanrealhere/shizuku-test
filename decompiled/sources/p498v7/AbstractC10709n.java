package p498v7;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.util.Base64;
import com.samsung.android.ocr.MOCRLang;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.GZIPInputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import p009a8.C0169d;
import p009a8.C0173h;
import p142f8.AbstractC4661u;
import p171g8.AbstractC5092b;
import p171g8.C5093c;
import p188h8.AbstractC5359b;
import p188h8.AbstractC5364g;
import p227iz.AbstractC5901b;
import p227iz.C5905f;
import p227iz.C5916q;
import p227iz.C5918s;
import p491v.RunnableC10523f1;

/* JADX INFO: renamed from: v7.n */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10709n {

    /* JADX INFO: renamed from: a */
    public static final HashMap f42725a = new HashMap();

    /* JADX INFO: renamed from: b */
    public static final HashSet f42726b = new HashSet();

    /* JADX INFO: renamed from: c */
    public static final byte[] f42727c = {80, 75, 3, 4};

    /* JADX INFO: renamed from: d */
    public static final byte[] f42728d = {31, -117, 8};

    /* JADX INFO: renamed from: a */
    public static C10692c0 m20030a(final String str, Callable callable, RunnableC10523f1 runnableC10523f1) throws Throwable {
        C10703i c10703iM407a = str == null ? null : C0173h.f499b.m407a(str);
        C10692c0 c10692c0 = c10703iM407a != null ? new C10692c0(c10703iM407a) : null;
        HashMap map = f42725a;
        if (str != null && map.containsKey(str)) {
            c10692c0 = (C10692c0) map.get(str);
        }
        if (c10692c0 != null) {
            if (runnableC10523f1 != null) {
                runnableC10523f1.run();
            }
            return c10692c0;
        }
        C10692c0 c10692c1 = new C10692c0(callable, false);
        if (str != null) {
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            final int i11 = 0;
            c10692c1.m20023b(new InterfaceC10720y() { // from class: v7.l
                @Override // p498v7.InterfaceC10720y
                public final void onResult(Object obj) {
                    switch (i11) {
                        case 0:
                            HashMap map2 = AbstractC10709n.f42725a;
                            map2.remove(str);
                            atomicBoolean.set(true);
                            if (map2.size() == 0) {
                                AbstractC10709n.m20038i();
                            }
                            break;
                        default:
                            HashMap map3 = AbstractC10709n.f42725a;
                            map3.remove(str);
                            atomicBoolean.set(true);
                            if (map3.size() == 0) {
                                AbstractC10709n.m20038i();
                            }
                            break;
                    }
                }
            });
            final int i12 = 1;
            c10692c1.m20022a(new InterfaceC10720y() { // from class: v7.l
                @Override // p498v7.InterfaceC10720y
                public final void onResult(Object obj) {
                    switch (i12) {
                        case 0:
                            HashMap map2 = AbstractC10709n.f42725a;
                            map2.remove(str);
                            atomicBoolean.set(true);
                            if (map2.size() == 0) {
                                AbstractC10709n.m20038i();
                            }
                            break;
                        default:
                            HashMap map3 = AbstractC10709n.f42725a;
                            map3.remove(str);
                            atomicBoolean.set(true);
                            if (map3.size() == 0) {
                                AbstractC10709n.m20038i();
                            }
                            break;
                    }
                }
            });
            if (!atomicBoolean.get()) {
                map.put(str, c10692c1);
                if (map.size() == 1) {
                    m20038i();
                }
            }
        }
        return c10692c1;
    }

    /* JADX INFO: renamed from: b */
    public static C10688a0 m20031b(Context context, String str, String str2) {
        C10703i c10703iM407a = str2 == null ? null : C0173h.f499b.m407a(str2);
        if (c10703iM407a != null) {
            return new C10688a0(c10703iM407a);
        }
        try {
            C5918s c5918s = new C5918s(AbstractC5901b.m13498h(context.getAssets().open(str)));
            if (m20037h(c5918s, f42727c).booleanValue()) {
                return m20035f(context, new ZipInputStream(new C5905f(c5918s, 1)), str2);
            }
            return m20037h(c5918s, f42728d).booleanValue() ? m20032c(new GZIPInputStream(new C5905f(c5918s, 1)), str2) : m20032c(new C5905f(c5918s, 1), str2);
        } catch (IOException e2) {
            return new C10688a0(e2);
        }
    }

    /* JADX INFO: renamed from: c */
    public static C10688a0 m20032c(InputStream inputStream, String str) {
        C5918s c5918s = new C5918s(AbstractC5901b.m13498h(inputStream));
        String[] strArr = AbstractC5092b.f23936e;
        return m20033d(new C5093c(c5918s), str, true);
    }

    /* JADX INFO: renamed from: d */
    public static C10688a0 m20033d(C5093c c5093c, String str, boolean z9) {
        try {
            C10703i c10703iM407a = str == null ? null : C0173h.f499b.m407a(str);
            if (c10703iM407a != null) {
                return new C10688a0(c10703iM407a);
            }
            C10703i c10703iM12109a = AbstractC4661u.m12109a(c5093c);
            if (str != null) {
                C0173h.f499b.f500a.m17294l(str, c10703iM12109a);
            }
            return new C10688a0(c10703iM12109a);
        } catch (Exception e2) {
            return new C10688a0(e2);
        } finally {
            if (z9) {
                AbstractC5364g.m12855b(c5093c);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static C10688a0 m20034e(Context context, int i11, String str) {
        C10703i c10703iM407a = str == null ? null : C0173h.f499b.m407a(str);
        if (c10703iM407a != null) {
            return new C10688a0(c10703iM407a);
        }
        try {
            C5918s c5918s = new C5918s(AbstractC5901b.m13498h(context.getResources().openRawResource(i11)));
            if (m20037h(c5918s, f42727c).booleanValue()) {
                return m20035f(context, new ZipInputStream(new C5905f(c5918s, 1)), str);
            }
            if (!m20037h(c5918s, f42728d).booleanValue()) {
                return m20032c(new C5905f(c5918s, 1), str);
            }
            try {
                return m20032c(new GZIPInputStream(new C5905f(c5918s, 1)), str);
            } catch (IOException e2) {
                return new C10688a0(e2);
            }
        } catch (Resources.NotFoundException e11) {
            return new C10688a0(e11);
        }
    }

    /* JADX INFO: renamed from: f */
    public static C10688a0 m20035f(Context context, ZipInputStream zipInputStream, String str) {
        try {
            return m20036g(context, zipInputStream, str);
        } finally {
            AbstractC5364g.m12855b(zipInputStream);
        }
    }

    /* JADX INFO: renamed from: g */
    public static C10688a0 m20036g(Context context, ZipInputStream zipInputStream, String str) {
        C10703i c10703iM407a;
        C10719x c10719x;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        if (str == null) {
            c10703iM407a = null;
        } else {
            try {
                c10703iM407a = C0173h.f499b.m407a(str);
            } catch (IOException e2) {
                return new C10688a0(e2);
            }
        }
        if (c10703iM407a != null) {
            return new C10688a0(c10703iM407a);
        }
        ZipEntry nextEntry = zipInputStream.getNextEntry();
        C10703i c10703i = null;
        while (nextEntry != null) {
            String name = nextEntry.getName();
            if (name.contains("__MACOSX")) {
                zipInputStream.closeEntry();
            } else if (nextEntry.getName().equalsIgnoreCase("manifest.json")) {
                zipInputStream.closeEntry();
            } else if (nextEntry.getName().contains(".json")) {
                C5918s c5918s = new C5918s(AbstractC5901b.m13498h(zipInputStream));
                String[] strArr = AbstractC5092b.f23936e;
                c10703i = m20033d(new C5093c(c5918s), null, false).f42672a;
            } else if (name.contains(".png") || name.contains(".webp") || name.contains(".jpg") || name.contains(".jpeg")) {
                String[] strArrSplit = name.split("/");
                map.put(strArrSplit[strArrSplit.length - 1], BitmapFactory.decodeStream(zipInputStream));
            } else if (name.contains(".ttf") || name.contains(".otf")) {
                String[] strArrSplit2 = name.split("/");
                String str2 = strArrSplit2[strArrSplit2.length - 1];
                String str3 = str2.split("\\.")[0];
                File file = new File(context.getCacheDir(), str2);
                new FileOutputStream(file);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        byte[] bArr = new byte[SpenSettingSelectionInfo.FIND_TYPE_WEB];
                        while (true) {
                            int i11 = zipInputStream.read(bArr);
                            if (i11 == -1) {
                                break;
                            }
                            fileOutputStream.write(bArr, 0, i11);
                        }
                        fileOutputStream.flush();
                        fileOutputStream.close();
                    } catch (Throwable th2) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                        throw th2;
                    }
                } catch (Throwable th4) {
                    AbstractC5359b.m12838c("Unable to save font " + str3 + " to the temporary file: " + str2 + ". ", th4);
                }
                Typeface typefaceCreateFromFile = Typeface.createFromFile(file);
                if (!file.delete()) {
                    AbstractC5359b.m12837b("Failed to delete temp font file " + file.getAbsolutePath() + ".");
                }
                map2.put(str3, typefaceCreateFromFile);
            } else {
                zipInputStream.closeEntry();
            }
            nextEntry = zipInputStream.getNextEntry();
        }
        if (c10703i == null) {
            return new C10688a0(new IllegalArgumentException("Unable to parse composition"));
        }
        for (Map.Entry entry : map.entrySet()) {
            String str4 = (String) entry.getKey();
            Iterator it = ((HashMap) c10703i.m20028c()).values().iterator();
            do {
                if (!it.hasNext()) {
                    c10719x = null;
                    break;
                }
                c10719x = (C10719x) it.next();
            } while (!c10719x.f42792d.equals(str4));
            if (c10719x != null) {
                Bitmap bitmap = (Bitmap) entry.getValue();
                int i12 = c10719x.f42789a;
                int i13 = c10719x.f42790b;
                if (bitmap.getWidth() != i12 || bitmap.getHeight() != i13) {
                    Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, i12, i13, true);
                    bitmap.recycle();
                    bitmap = bitmapCreateScaledBitmap;
                }
                c10719x.f42794f = bitmap;
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            boolean z9 = false;
            for (C0169d c0169d : c10703i.f42702f.values()) {
                if (c0169d.f487a.equals(entry2.getKey())) {
                    c0169d.f490d = (Typeface) entry2.getValue();
                    z9 = true;
                }
            }
            if (!z9) {
                AbstractC5359b.m12837b("Parsed font for " + ((String) entry2.getKey()) + " however it was not found in the animation.");
            }
        }
        if (map.isEmpty()) {
            Iterator it2 = ((HashMap) c10703i.m20028c()).entrySet().iterator();
            while (it2.hasNext()) {
                C10719x c10719x2 = (C10719x) ((Map.Entry) it2.next()).getValue();
                if (c10719x2 == null) {
                    return null;
                }
                String str5 = c10719x2.f42792d;
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inScaled = true;
                options.inDensity = MOCRLang.GURMUKHI;
                if (str5.startsWith("data:") && str5.indexOf("base64,") > 0) {
                    try {
                        byte[] bArrDecode = Base64.decode(str5.substring(str5.indexOf(44) + 1), 0);
                        c10719x2.f42794f = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options);
                    } catch (IllegalArgumentException e11) {
                        AbstractC5359b.m12838c("data URL did not have correct base64 format.", e11);
                        return null;
                    }
                }
            }
        }
        if (str != null) {
            C0173h.f499b.f500a.m17294l(str, c10703i);
        }
        return new C10688a0(c10703i);
    }

    /* JADX INFO: renamed from: h */
    public static Boolean m20037h(C5918s c5918s, byte[] bArr) {
        try {
            C5918s c5918s2 = new C5918s(new C5916q(c5918s));
            for (byte b9 : bArr) {
                if (c5918s2.readByte() != b9) {
                    return Boolean.FALSE;
                }
            }
            c5918s2.close();
            return Boolean.TRUE;
        } catch (Exception unused) {
            AbstractC5359b.f24815a.getClass();
            EnumC10687a enumC10687a = AbstractC10693d.f42680a;
            return Boolean.FALSE;
        } catch (NoSuchMethodError unused2) {
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m20038i() {
        ArrayList arrayList = new ArrayList(f42726b);
        if (arrayList.size() <= 0) {
            return;
        }
        arrayList.get(0).getClass();
        throw new ClassCastException();
    }

    /* JADX INFO: renamed from: j */
    public static String m20039j(Context context, int i11) {
        StringBuilder sb2 = new StringBuilder("rawRes");
        sb2.append((context.getResources().getConfiguration().uiMode & 48) == 32 ? "_night_" : "_day_");
        sb2.append(i11);
        return sb2.toString();
    }
}
