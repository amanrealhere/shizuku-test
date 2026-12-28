package p390q9;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import androidx.fragment.app.C0454i2;
import az.C0948c;
import com.google.android.gms.dynamite.DynamiteModule$DynamiteLoaderClassLoader;
import dalvik.system.DelegateLastClassLoader;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import md.C7247b;
import p088d9.C3975e;
import p142f8.C4652l;
import p172g9.AbstractC5116s;
import p321nd.C7539a;
import p371p9.BinderC8210b;
import p371p9.InterfaceC8209a;
import p444s9.AbstractC9428a;
import p457t9.C9781v;

/* JADX INFO: renamed from: q9.d */
/* JADX INFO: loaded from: classes.dex */
public final class C8553d {

    /* JADX INFO: renamed from: b */
    public static final C7539a f36153b;

    /* JADX INFO: renamed from: d */
    public static Boolean f36155d = null;

    /* JADX INFO: renamed from: e */
    public static String f36156e = null;

    /* JADX INFO: renamed from: f */
    public static boolean f36157f = false;

    /* JADX INFO: renamed from: g */
    public static int f36158g = -1;

    /* JADX INFO: renamed from: h */
    public static Boolean f36159h;

    /* JADX INFO: renamed from: k */
    public static final C7247b f36162k;

    /* JADX INFO: renamed from: l */
    public static C8556g f36163l;

    /* JADX INFO: renamed from: m */
    public static C8557h f36164m;

    /* JADX INFO: renamed from: a */
    public final Context f36165a;

    /* JADX INFO: renamed from: i */
    public static final ThreadLocal f36160i = new ThreadLocal();

    /* JADX INFO: renamed from: j */
    public static final C0948c f36161j = new C0948c(7);

    /* JADX INFO: renamed from: c */
    public static final C9781v f36154c = new C9781v();

    static {
        int i11 = 16;
        f36162k = new C7247b(i11);
        f36153b = new C7539a(i11);
    }

    public C8553d(Context context) {
        this.f36165a = context;
    }

    /* JADX INFO: renamed from: a */
    public static int m17641a(Context context, String str) {
        try {
            Class<?> clsLoadClass = context.getApplicationContext().getClassLoader().loadClass("com.google.android.gms.dynamite.descriptors." + str + ".ModuleDescriptor");
            Field declaredField = clsLoadClass.getDeclaredField("MODULE_ID");
            Field declaredField2 = clsLoadClass.getDeclaredField("MODULE_VERSION");
            if (AbstractC5116s.m12598h(declaredField.get(null), str)) {
                return declaredField2.getInt(null);
            }
            Log.e("DynamiteModule", "Module descriptor id '" + String.valueOf(declaredField.get(null)) + "' didn't match expected id '" + str + "'");
            return 0;
        } catch (ClassNotFoundException unused) {
            Log.w("DynamiteModule", "Local module descriptor class for " + str + " not found.");
            return 0;
        } catch (Exception e2) {
            Log.e("DynamiteModule", "Failed to load module descriptor class: ".concat(String.valueOf(e2.getMessage())));
            return 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:116:0x0268  */
    /* JADX WARN: Code duplicated, block: B:117:0x026e  */
    /* JADX WARN: Code duplicated, block: B:120:0x0277  */
    /* JADX WARN: Code duplicated, block: B:125:0x0288 A[Catch: all -> 0x0085, TryCatch #6 {all -> 0x0085, blocks: (B:7:0x004b, B:11:0x007f, B:18:0x008b, B:21:0x0091, B:24:0x00a9, B:102:0x0211, B:103:0x0218, B:106:0x021b, B:107:0x021c, B:108:0x0223, B:125:0x0288, B:126:0x0299, B:109:0x0224, B:111:0x0242, B:113:0x0250, B:123:0x0280, B:124:0x0287, B:127:0x029a, B:128:0x02c6), top: B:148:0x004b, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:144:0x00a9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:145:0x00dc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:147:0x00ae A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:21:0x0091 A[Catch: all -> 0x0085, TRY_LEAVE, TryCatch #6 {all -> 0x0085, blocks: (B:7:0x004b, B:11:0x007f, B:18:0x008b, B:21:0x0091, B:24:0x00a9, B:102:0x0211, B:103:0x0218, B:106:0x021b, B:107:0x021c, B:108:0x0223, B:125:0x0288, B:126:0x0299, B:109:0x0224, B:111:0x0242, B:113:0x0250, B:123:0x0280, B:124:0x0287, B:127:0x029a, B:128:0x02c6), top: B:148:0x004b, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x00a7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x00b4 A[Catch: all -> 0x0205, TryCatch #4 {, blocks: (B:27:0x00ae, B:29:0x00b4, B:30:0x00b6, B:98:0x0207, B:99:0x020e), top: B:147:0x00ae }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00b9 A[Catch: all -> 0x011c, a -> 0x011f, RemoteException -> 0x0122, TRY_ENTER, TryCatch #8 {RemoteException -> 0x0122, a -> 0x011f, all -> 0x011c, blocks: (B:26:0x00ad, B:32:0x00b9, B:34:0x00c0, B:35:0x00db, B:39:0x00e1, B:41:0x00e9, B:43:0x00ed, B:44:0x00fb, B:51:0x0106, B:59:0x013a, B:61:0x0142, B:63:0x014a, B:64:0x0151, B:58:0x0125, B:67:0x0154, B:68:0x0155, B:69:0x015c, B:70:0x015d, B:71:0x0164, B:74:0x0167, B:75:0x0168, B:77:0x0187, B:79:0x019a, B:81:0x01a2, B:87:0x01de, B:89:0x01e4, B:90:0x01ed, B:91:0x01f4, B:82:0x01b3, B:83:0x01ba, B:85:0x01bd, B:86:0x01ce, B:92:0x01f5, B:93:0x01fc, B:94:0x01fd, B:95:0x0204, B:101:0x0210), top: B:151:0x00ad }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00c0 A[Catch: all -> 0x011c, a -> 0x011f, RemoteException -> 0x0122, TryCatch #8 {RemoteException -> 0x0122, a -> 0x011f, all -> 0x011c, blocks: (B:26:0x00ad, B:32:0x00b9, B:34:0x00c0, B:35:0x00db, B:39:0x00e1, B:41:0x00e9, B:43:0x00ed, B:44:0x00fb, B:51:0x0106, B:59:0x013a, B:61:0x0142, B:63:0x014a, B:64:0x0151, B:58:0x0125, B:67:0x0154, B:68:0x0155, B:69:0x015c, B:70:0x015d, B:71:0x0164, B:74:0x0167, B:75:0x0168, B:77:0x0187, B:79:0x019a, B:81:0x01a2, B:87:0x01de, B:89:0x01e4, B:90:0x01ed, B:91:0x01f4, B:82:0x01b3, B:83:0x01ba, B:85:0x01bd, B:86:0x01ce, B:92:0x01f5, B:93:0x01fc, B:94:0x01fd, B:95:0x0204, B:101:0x0210), top: B:151:0x00ad }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00e1 A[Catch: all -> 0x011c, a -> 0x011f, RemoteException -> 0x0122, TRY_ENTER, TryCatch #8 {RemoteException -> 0x0122, a -> 0x011f, all -> 0x011c, blocks: (B:26:0x00ad, B:32:0x00b9, B:34:0x00c0, B:35:0x00db, B:39:0x00e1, B:41:0x00e9, B:43:0x00ed, B:44:0x00fb, B:51:0x0106, B:59:0x013a, B:61:0x0142, B:63:0x014a, B:64:0x0151, B:58:0x0125, B:67:0x0154, B:68:0x0155, B:69:0x015c, B:70:0x015d, B:71:0x0164, B:74:0x0167, B:75:0x0168, B:77:0x0187, B:79:0x019a, B:81:0x01a2, B:87:0x01de, B:89:0x01e4, B:90:0x01ed, B:91:0x01f4, B:82:0x01b3, B:83:0x01ba, B:85:0x01bd, B:86:0x01ce, B:92:0x01f5, B:93:0x01fc, B:94:0x01fd, B:95:0x0204, B:101:0x0210), top: B:151:0x00ad }] */
    /* JADX WARN: Code duplicated, block: B:70:0x015d A[Catch: all -> 0x011c, a -> 0x011f, RemoteException -> 0x0122, TryCatch #8 {RemoteException -> 0x0122, a -> 0x011f, all -> 0x011c, blocks: (B:26:0x00ad, B:32:0x00b9, B:34:0x00c0, B:35:0x00db, B:39:0x00e1, B:41:0x00e9, B:43:0x00ed, B:44:0x00fb, B:51:0x0106, B:59:0x013a, B:61:0x0142, B:63:0x014a, B:64:0x0151, B:58:0x0125, B:67:0x0154, B:68:0x0155, B:69:0x015c, B:70:0x015d, B:71:0x0164, B:74:0x0167, B:75:0x0168, B:77:0x0187, B:79:0x019a, B:81:0x01a2, B:87:0x01de, B:89:0x01e4, B:90:0x01ed, B:91:0x01f4, B:82:0x01b3, B:83:0x01ba, B:85:0x01bd, B:86:0x01ce, B:92:0x01f5, B:93:0x01fc, B:94:0x01fd, B:95:0x0204, B:101:0x0210), top: B:151:0x00ad }] */
    /* JADX WARN: Code duplicated, block: B:75:0x0168 A[Catch: all -> 0x011c, a -> 0x011f, RemoteException -> 0x0122, TryCatch #8 {RemoteException -> 0x0122, a -> 0x011f, all -> 0x011c, blocks: (B:26:0x00ad, B:32:0x00b9, B:34:0x00c0, B:35:0x00db, B:39:0x00e1, B:41:0x00e9, B:43:0x00ed, B:44:0x00fb, B:51:0x0106, B:59:0x013a, B:61:0x0142, B:63:0x014a, B:64:0x0151, B:58:0x0125, B:67:0x0154, B:68:0x0155, B:69:0x015c, B:70:0x015d, B:71:0x0164, B:74:0x0167, B:75:0x0168, B:77:0x0187, B:79:0x019a, B:81:0x01a2, B:87:0x01de, B:89:0x01e4, B:90:0x01ed, B:91:0x01f4, B:82:0x01b3, B:83:0x01ba, B:85:0x01bd, B:86:0x01ce, B:92:0x01f5, B:93:0x01fc, B:94:0x01fd, B:95:0x0204, B:101:0x0210), top: B:151:0x00ad }] */
    /* JADX WARN: Code duplicated, block: B:77:0x0187 A[Catch: all -> 0x011c, a -> 0x011f, RemoteException -> 0x0122, TryCatch #8 {RemoteException -> 0x0122, a -> 0x011f, all -> 0x011c, blocks: (B:26:0x00ad, B:32:0x00b9, B:34:0x00c0, B:35:0x00db, B:39:0x00e1, B:41:0x00e9, B:43:0x00ed, B:44:0x00fb, B:51:0x0106, B:59:0x013a, B:61:0x0142, B:63:0x014a, B:64:0x0151, B:58:0x0125, B:67:0x0154, B:68:0x0155, B:69:0x015c, B:70:0x015d, B:71:0x0164, B:74:0x0167, B:75:0x0168, B:77:0x0187, B:79:0x019a, B:81:0x01a2, B:87:0x01de, B:89:0x01e4, B:90:0x01ed, B:91:0x01f4, B:82:0x01b3, B:83:0x01ba, B:85:0x01bd, B:86:0x01ce, B:92:0x01f5, B:93:0x01fc, B:94:0x01fd, B:95:0x0204, B:101:0x0210), top: B:151:0x00ad }] */
    /* JADX WARN: Code duplicated, block: B:79:0x019a A[Catch: all -> 0x011c, a -> 0x011f, RemoteException -> 0x0122, TryCatch #8 {RemoteException -> 0x0122, a -> 0x011f, all -> 0x011c, blocks: (B:26:0x00ad, B:32:0x00b9, B:34:0x00c0, B:35:0x00db, B:39:0x00e1, B:41:0x00e9, B:43:0x00ed, B:44:0x00fb, B:51:0x0106, B:59:0x013a, B:61:0x0142, B:63:0x014a, B:64:0x0151, B:58:0x0125, B:67:0x0154, B:68:0x0155, B:69:0x015c, B:70:0x015d, B:71:0x0164, B:74:0x0167, B:75:0x0168, B:77:0x0187, B:79:0x019a, B:81:0x01a2, B:87:0x01de, B:89:0x01e4, B:90:0x01ed, B:91:0x01f4, B:82:0x01b3, B:83:0x01ba, B:85:0x01bd, B:86:0x01ce, B:92:0x01f5, B:93:0x01fc, B:94:0x01fd, B:95:0x0204, B:101:0x0210), top: B:151:0x00ad }] */
    /* JADX WARN: Code duplicated, block: B:81:0x01a2 A[Catch: all -> 0x011c, a -> 0x011f, RemoteException -> 0x0122, TryCatch #8 {RemoteException -> 0x0122, a -> 0x011f, all -> 0x011c, blocks: (B:26:0x00ad, B:32:0x00b9, B:34:0x00c0, B:35:0x00db, B:39:0x00e1, B:41:0x00e9, B:43:0x00ed, B:44:0x00fb, B:51:0x0106, B:59:0x013a, B:61:0x0142, B:63:0x014a, B:64:0x0151, B:58:0x0125, B:67:0x0154, B:68:0x0155, B:69:0x015c, B:70:0x015d, B:71:0x0164, B:74:0x0167, B:75:0x0168, B:77:0x0187, B:79:0x019a, B:81:0x01a2, B:87:0x01de, B:89:0x01e4, B:90:0x01ed, B:91:0x01f4, B:82:0x01b3, B:83:0x01ba, B:85:0x01bd, B:86:0x01ce, B:92:0x01f5, B:93:0x01fc, B:94:0x01fd, B:95:0x0204, B:101:0x0210), top: B:151:0x00ad }] */
    /* JADX WARN: Code duplicated, block: B:82:0x01b3 A[Catch: all -> 0x011c, a -> 0x011f, RemoteException -> 0x0122, TryCatch #8 {RemoteException -> 0x0122, a -> 0x011f, all -> 0x011c, blocks: (B:26:0x00ad, B:32:0x00b9, B:34:0x00c0, B:35:0x00db, B:39:0x00e1, B:41:0x00e9, B:43:0x00ed, B:44:0x00fb, B:51:0x0106, B:59:0x013a, B:61:0x0142, B:63:0x014a, B:64:0x0151, B:58:0x0125, B:67:0x0154, B:68:0x0155, B:69:0x015c, B:70:0x015d, B:71:0x0164, B:74:0x0167, B:75:0x0168, B:77:0x0187, B:79:0x019a, B:81:0x01a2, B:87:0x01de, B:89:0x01e4, B:90:0x01ed, B:91:0x01f4, B:82:0x01b3, B:83:0x01ba, B:85:0x01bd, B:86:0x01ce, B:92:0x01f5, B:93:0x01fc, B:94:0x01fd, B:95:0x0204, B:101:0x0210), top: B:151:0x00ad }] */
    /* JADX WARN: Code duplicated, block: B:84:0x01bb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x01bd A[Catch: all -> 0x011c, a -> 0x011f, RemoteException -> 0x0122, TryCatch #8 {RemoteException -> 0x0122, a -> 0x011f, all -> 0x011c, blocks: (B:26:0x00ad, B:32:0x00b9, B:34:0x00c0, B:35:0x00db, B:39:0x00e1, B:41:0x00e9, B:43:0x00ed, B:44:0x00fb, B:51:0x0106, B:59:0x013a, B:61:0x0142, B:63:0x014a, B:64:0x0151, B:58:0x0125, B:67:0x0154, B:68:0x0155, B:69:0x015c, B:70:0x015d, B:71:0x0164, B:74:0x0167, B:75:0x0168, B:77:0x0187, B:79:0x019a, B:81:0x01a2, B:87:0x01de, B:89:0x01e4, B:90:0x01ed, B:91:0x01f4, B:82:0x01b3, B:83:0x01ba, B:85:0x01bd, B:86:0x01ce, B:92:0x01f5, B:93:0x01fc, B:94:0x01fd, B:95:0x0204, B:101:0x0210), top: B:151:0x00ad }] */
    /* JADX WARN: Code duplicated, block: B:86:0x01ce A[Catch: all -> 0x011c, a -> 0x011f, RemoteException -> 0x0122, TryCatch #8 {RemoteException -> 0x0122, a -> 0x011f, all -> 0x011c, blocks: (B:26:0x00ad, B:32:0x00b9, B:34:0x00c0, B:35:0x00db, B:39:0x00e1, B:41:0x00e9, B:43:0x00ed, B:44:0x00fb, B:51:0x0106, B:59:0x013a, B:61:0x0142, B:63:0x014a, B:64:0x0151, B:58:0x0125, B:67:0x0154, B:68:0x0155, B:69:0x015c, B:70:0x015d, B:71:0x0164, B:74:0x0167, B:75:0x0168, B:77:0x0187, B:79:0x019a, B:81:0x01a2, B:87:0x01de, B:89:0x01e4, B:90:0x01ed, B:91:0x01f4, B:82:0x01b3, B:83:0x01ba, B:85:0x01bd, B:86:0x01ce, B:92:0x01f5, B:93:0x01fc, B:94:0x01fd, B:95:0x0204, B:101:0x0210), top: B:151:0x00ad }] */
    /* JADX WARN: Code duplicated, block: B:89:0x01e4 A[Catch: all -> 0x011c, a -> 0x011f, RemoteException -> 0x0122, TryCatch #8 {RemoteException -> 0x0122, a -> 0x011f, all -> 0x011c, blocks: (B:26:0x00ad, B:32:0x00b9, B:34:0x00c0, B:35:0x00db, B:39:0x00e1, B:41:0x00e9, B:43:0x00ed, B:44:0x00fb, B:51:0x0106, B:59:0x013a, B:61:0x0142, B:63:0x014a, B:64:0x0151, B:58:0x0125, B:67:0x0154, B:68:0x0155, B:69:0x015c, B:70:0x015d, B:71:0x0164, B:74:0x0167, B:75:0x0168, B:77:0x0187, B:79:0x019a, B:81:0x01a2, B:87:0x01de, B:89:0x01e4, B:90:0x01ed, B:91:0x01f4, B:82:0x01b3, B:83:0x01ba, B:85:0x01bd, B:86:0x01ce, B:92:0x01f5, B:93:0x01fc, B:94:0x01fd, B:95:0x0204, B:101:0x0210), top: B:151:0x00ad }] */
    /* JADX WARN: Code duplicated, block: B:90:0x01ed A[Catch: all -> 0x011c, a -> 0x011f, RemoteException -> 0x0122, TryCatch #8 {RemoteException -> 0x0122, a -> 0x011f, all -> 0x011c, blocks: (B:26:0x00ad, B:32:0x00b9, B:34:0x00c0, B:35:0x00db, B:39:0x00e1, B:41:0x00e9, B:43:0x00ed, B:44:0x00fb, B:51:0x0106, B:59:0x013a, B:61:0x0142, B:63:0x014a, B:64:0x0151, B:58:0x0125, B:67:0x0154, B:68:0x0155, B:69:0x015c, B:70:0x015d, B:71:0x0164, B:74:0x0167, B:75:0x0168, B:77:0x0187, B:79:0x019a, B:81:0x01a2, B:87:0x01de, B:89:0x01e4, B:90:0x01ed, B:91:0x01f4, B:82:0x01b3, B:83:0x01ba, B:85:0x01bd, B:86:0x01ce, B:92:0x01f5, B:93:0x01fc, B:94:0x01fd, B:95:0x0204, B:101:0x0210), top: B:151:0x00ad }] */
    /* JADX WARN: Code duplicated, block: B:92:0x01f5 A[Catch: all -> 0x011c, a -> 0x011f, RemoteException -> 0x0122, TryCatch #8 {RemoteException -> 0x0122, a -> 0x011f, all -> 0x011c, blocks: (B:26:0x00ad, B:32:0x00b9, B:34:0x00c0, B:35:0x00db, B:39:0x00e1, B:41:0x00e9, B:43:0x00ed, B:44:0x00fb, B:51:0x0106, B:59:0x013a, B:61:0x0142, B:63:0x014a, B:64:0x0151, B:58:0x0125, B:67:0x0154, B:68:0x0155, B:69:0x015c, B:70:0x015d, B:71:0x0164, B:74:0x0167, B:75:0x0168, B:77:0x0187, B:79:0x019a, B:81:0x01a2, B:87:0x01de, B:89:0x01e4, B:90:0x01ed, B:91:0x01f4, B:82:0x01b3, B:83:0x01ba, B:85:0x01bd, B:86:0x01ce, B:92:0x01f5, B:93:0x01fc, B:94:0x01fd, B:95:0x0204, B:101:0x0210), top: B:151:0x00ad }] */
    /* JADX WARN: Code duplicated, block: B:94:0x01fd A[Catch: all -> 0x011c, a -> 0x011f, RemoteException -> 0x0122, TryCatch #8 {RemoteException -> 0x0122, a -> 0x011f, all -> 0x011c, blocks: (B:26:0x00ad, B:32:0x00b9, B:34:0x00c0, B:35:0x00db, B:39:0x00e1, B:41:0x00e9, B:43:0x00ed, B:44:0x00fb, B:51:0x0106, B:59:0x013a, B:61:0x0142, B:63:0x014a, B:64:0x0151, B:58:0x0125, B:67:0x0154, B:68:0x0155, B:69:0x015c, B:70:0x015d, B:71:0x0164, B:74:0x0167, B:75:0x0168, B:77:0x0187, B:79:0x019a, B:81:0x01a2, B:87:0x01de, B:89:0x01e4, B:90:0x01ed, B:91:0x01f4, B:82:0x01b3, B:83:0x01ba, B:85:0x01bd, B:86:0x01ce, B:92:0x01f5, B:93:0x01fc, B:94:0x01fd, B:95:0x0204, B:101:0x0210), top: B:151:0x00ad }] */
    /* JADX WARN: Code duplicated, block: B:98:0x0207 A[Catch: all -> 0x0205, TRY_ENTER, TryCatch #4 {, blocks: (B:27:0x00ae, B:29:0x00b4, B:30:0x00b6, B:98:0x0207, B:99:0x020e), top: B:147:0x00ae }] */
    /* JADX WARN: Instruction removed from duplicated block: B:125:0x0288, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:34:0x00c0, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:75:0x0168, please report this as an issue */
    /* JADX INFO: renamed from: c */
    public static C8553d m17642c(Context context, InterfaceC8552c interfaceC8552c, String str) {
        long j11;
        C8553d c8553d;
        int i11;
        Boolean bool;
        C8556g c8556gM17647h;
        int i12;
        InterfaceC8209a interfaceC8209aM17650J;
        Object objM17309K;
        C8553d c8553d2;
        C8555f c8555f;
        C8557h c8557h;
        C8555f c8555f2;
        boolean z9;
        InterfaceC8209a interfaceC8209aM17654J;
        Cursor cursor;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            throw new C8550a("null application Context");
        }
        ThreadLocal threadLocal = f36160i;
        C8555f c8555f3 = (C8555f) threadLocal.get();
        C8555f c8555f4 = new C8555f();
        threadLocal.set(c8555f4);
        C0948c c0948c = f36161j;
        Long l11 = (Long) c0948c.get();
        long jLongValue = l11.longValue();
        try {
            c0948c.set(Long.valueOf(SystemClock.elapsedRealtime()));
            C0454i2 c0454i2Mo16072a = interfaceC8552c.mo16072a(context, str, f36162k);
            j11 = jLongValue;
            try {
                Log.i("DynamiteModule", "Considering local module " + str + ":" + c0454i2Mo16072a.f1920a + " and remote module " + str + ":" + c0454i2Mo16072a.f1921b);
                int i13 = c0454i2Mo16072a.f1922c;
                if (i13 != 0) {
                    if (i13 != -1) {
                        if (i13 == 1 || c0454i2Mo16072a.f1921b != 0) {
                            if (i13 == -1) {
                                Log.i("DynamiteModule", "Selected local version of ".concat(String.valueOf(str)));
                                c8553d = new C8553d(applicationContext);
                            } else {
                                if (i13 == 1) {
                                    throw new C8550a("VersionPolicy returned invalid code:" + i13);
                                }
                                try {
                                    i11 = c0454i2Mo16072a.f1921b;
                                    try {
                                        synchronized (C8553d.class) {
                                            if (m17646g(context)) {
                                                throw new C8550a("Remote loading disabled");
                                            }
                                            bool = f36155d;
                                        }
                                        if (bool != null) {
                                            throw new C8550a("Failed to determine which loading route to use.");
                                        }
                                        if (bool.booleanValue()) {
                                            Log.i("DynamiteModule", "Selected remote version of " + str + ", version >= " + i11);
                                            synchronized (C8553d.class) {
                                                c8557h = f36164m;
                                            }
                                            if (c8557h != null) {
                                                throw new C8550a("DynamiteLoaderV2 was not cached.");
                                            }
                                            c8555f2 = (C8555f) threadLocal.get();
                                            if (c8555f2 != null || c8555f2.f36168a == null) {
                                                throw new C8550a("No result cursor");
                                            }
                                            Context applicationContext2 = context.getApplicationContext();
                                            Cursor cursor2 = c8555f2.f36168a;
                                            new BinderC8210b(null);
                                            synchronized (C8553d.class) {
                                                z9 = f36158g >= 2;
                                            }
                                            if (z9) {
                                                Log.v("DynamiteModule", "Dynamite loader version >= 2, using loadModule2NoCrashUtils");
                                                interfaceC8209aM17654J = c8557h.m17655K(new BinderC8210b(applicationContext2), str, i11, new BinderC8210b(cursor2));
                                            } else {
                                                Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to loadModule2");
                                                interfaceC8209aM17654J = c8557h.m17654J(new BinderC8210b(applicationContext2), str, i11, new BinderC8210b(cursor2));
                                            }
                                            Context context2 = (Context) BinderC8210b.m17309K(interfaceC8209aM17654J);
                                            if (context2 == null) {
                                                throw new C8550a("Failed to get module context");
                                            }
                                            c8553d2 = new C8553d(context2);
                                        } else {
                                            Log.i("DynamiteModule", "Selected remote version of " + str + ", version >= " + i11);
                                            c8556gM17647h = m17647h(context);
                                            if (c8556gM17647h != null) {
                                                throw new C8550a("Failed to create IDynamiteLoader.");
                                            }
                                            Parcel parcelM18191w = c8556gM17647h.m18191w(c8556gM17647h.m18192x(), 6);
                                            i12 = parcelM18191w.readInt();
                                            parcelM18191w.recycle();
                                            if (i12 >= 3) {
                                                c8555f = (C8555f) threadLocal.get();
                                                if (c8555f != null) {
                                                    throw new C8550a("No cached result cursor holder");
                                                }
                                                interfaceC8209aM17650J = c8556gM17647h.m17651K(new BinderC8210b(context), str, i11, new BinderC8210b(c8555f.f36168a));
                                            } else if (i12 == 2) {
                                                Log.w("DynamiteModule", "IDynamite loader version = 2");
                                                interfaceC8209aM17650J = c8556gM17647h.m17652L(new BinderC8210b(context), str, i11);
                                            } else {
                                                Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                                                interfaceC8209aM17650J = c8556gM17647h.m17650J(new BinderC8210b(context), str, i11);
                                            }
                                            objM17309K = BinderC8210b.m17309K(interfaceC8209aM17650J);
                                            if (objM17309K != null) {
                                                throw new C8550a("Failed to load remote module.");
                                            }
                                            c8553d2 = new C8553d((Context) objM17309K);
                                        }
                                        c8553d = c8553d2;
                                    } catch (RemoteException e2) {
                                        throw new C8550a("Failed to load remote module.", e2);
                                    } catch (C8550a e11) {
                                        throw e11;
                                    } catch (Throwable th2) {
                                        throw new C8550a("Failed to load remote module.", th2);
                                    }
                                } catch (C8550a e12) {
                                    Log.w("DynamiteModule", "Failed to load remote module: " + e12.getMessage());
                                    int i14 = c0454i2Mo16072a.f1920a;
                                    if (i14 == 0 || interfaceC8552c.mo16072a(context, str, new C4652l(i14, 6)).f1922c != -1) {
                                        throw new C8550a("Remote load failed. No local fallback found.", e12);
                                    }
                                    Log.i("DynamiteModule", "Selected local version of ".concat(String.valueOf(str)));
                                    c8553d = new C8553d(applicationContext);
                                }
                            }
                            if (j11 == 0) {
                                f36161j.remove();
                            } else {
                                f36161j.set(l11);
                            }
                            cursor = c8555f4.f36168a;
                            if (cursor != null) {
                                cursor.close();
                            }
                            f36160i.set(c8555f3);
                            return c8553d;
                        }
                    } else if (c0454i2Mo16072a.f1920a != 0) {
                        i13 = -1;
                        if (i13 == 1) {
                        }
                        if (i13 == -1) {
                            Log.i("DynamiteModule", "Selected local version of ".concat(String.valueOf(str)));
                            c8553d = new C8553d(applicationContext);
                        } else {
                            if (i13 == 1) {
                                throw new C8550a("VersionPolicy returned invalid code:" + i13);
                            }
                            i11 = c0454i2Mo16072a.f1921b;
                            synchronized (C8553d.class) {
                                if (m17646g(context)) {
                                    throw new C8550a("Remote loading disabled");
                                }
                                bool = f36155d;
                                if (bool != null) {
                                    throw new C8550a("Failed to determine which loading route to use.");
                                }
                                if (bool.booleanValue()) {
                                    Log.i("DynamiteModule", "Selected remote version of " + str + ", version >= " + i11);
                                    synchronized (C8553d.class) {
                                        c8557h = f36164m;
                                        if (c8557h != null) {
                                            throw new C8550a("DynamiteLoaderV2 was not cached.");
                                        }
                                        c8555f2 = (C8555f) threadLocal.get();
                                        if (c8555f2 != null) {
                                        }
                                        throw new C8550a("No result cursor");
                                    }
                                }
                                Log.i("DynamiteModule", "Selected remote version of " + str + ", version >= " + i11);
                                c8556gM17647h = m17647h(context);
                                if (c8556gM17647h != null) {
                                    throw new C8550a("Failed to create IDynamiteLoader.");
                                }
                                Parcel parcelM18191w2 = c8556gM17647h.m18191w(c8556gM17647h.m18192x(), 6);
                                i12 = parcelM18191w2.readInt();
                                parcelM18191w2.recycle();
                                if (i12 >= 3) {
                                    c8555f = (C8555f) threadLocal.get();
                                    if (c8555f != null) {
                                        throw new C8550a("No cached result cursor holder");
                                    }
                                    interfaceC8209aM17650J = c8556gM17647h.m17651K(new BinderC8210b(context), str, i11, new BinderC8210b(c8555f.f36168a));
                                } else if (i12 == 2) {
                                    Log.w("DynamiteModule", "IDynamite loader version = 2");
                                    interfaceC8209aM17650J = c8556gM17647h.m17652L(new BinderC8210b(context), str, i11);
                                } else {
                                    Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                                    interfaceC8209aM17650J = c8556gM17647h.m17650J(new BinderC8210b(context), str, i11);
                                }
                                objM17309K = BinderC8210b.m17309K(interfaceC8209aM17650J);
                                if (objM17309K != null) {
                                    throw new C8550a("Failed to load remote module.");
                                }
                                c8553d2 = new C8553d((Context) objM17309K);
                                c8553d = c8553d2;
                            }
                        }
                        if (j11 == 0) {
                            f36161j.remove();
                        } else {
                            f36161j.set(l11);
                        }
                        cursor = c8555f4.f36168a;
                        if (cursor != null) {
                            cursor.close();
                        }
                        f36160i.set(c8555f3);
                        return c8553d;
                    }
                }
                throw new C8550a("No acceptable module " + str + " found. Local version is " + c0454i2Mo16072a.f1920a + " and remote version is " + c0454i2Mo16072a.f1921b + ".");
            } catch (Throwable th3) {
                th = th3;
                if (j11 == 0) {
                    f36161j.remove();
                } else {
                    f36161j.set(l11);
                }
                Cursor cursor3 = c8555f4.f36168a;
                if (cursor3 != null) {
                    cursor3.close();
                }
                f36160i.set(c8555f3);
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            j11 = jLongValue;
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0098 A[Catch: all -> 0x0037, TryCatch #5 {all -> 0x0037, blocks: (B:9:0x0027, B:11:0x0033, B:48:0x00a1, B:16:0x003c, B:18:0x0042, B:20:0x0048, B:25:0x004f, B:27:0x0053, B:30:0x005c, B:32:0x0064, B:35:0x006b, B:39:0x0080, B:40:0x0088, B:38:0x0072, B:43:0x008b, B:46:0x008e, B:47:0x0098, B:17:0x003f), top: B:138:0x0027, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x0163  */
    /* JADX INFO: renamed from: d */
    public static int m17643d(Context context, String str, boolean z9) {
        Throwable th2;
        RemoteException remoteException;
        int i11;
        Cursor cursor;
        try {
            synchronized (C8553d.class) {
                Boolean bool = f36155d;
                boolean z11 = true;
                Cursor cursor2 = null;
                if (bool == null) {
                    try {
                        Field declaredField = context.getApplicationContext().getClassLoader().loadClass(DynamiteModule$DynamiteLoaderClassLoader.class.getName()).getDeclaredField("sClassLoader");
                        synchronized (declaredField.getDeclaringClass()) {
                            try {
                                ClassLoader classLoader = (ClassLoader) declaredField.get(null);
                                if (classLoader == ClassLoader.getSystemClassLoader()) {
                                    bool = Boolean.FALSE;
                                } else if (classLoader != null) {
                                    try {
                                        m17645f(classLoader);
                                    } catch (C8550a unused) {
                                    }
                                    bool = Boolean.TRUE;
                                } else {
                                    if (!m17646g(context)) {
                                        return 0;
                                    }
                                    if (f36157f) {
                                        declaredField.set(null, ClassLoader.getSystemClassLoader());
                                        bool = Boolean.FALSE;
                                    } else {
                                        Boolean bool2 = Boolean.TRUE;
                                        if (bool2.equals(null)) {
                                            declaredField.set(null, ClassLoader.getSystemClassLoader());
                                            bool = Boolean.FALSE;
                                        } else {
                                            try {
                                                int iM17644e = m17644e(context, str, z9, true);
                                                String str2 = f36156e;
                                                if (str2 != null && !str2.isEmpty()) {
                                                    ClassLoader classLoaderM17649a = AbstractC8554e.m17649a();
                                                    if (classLoaderM17649a == null) {
                                                        String str3 = f36156e;
                                                        AbstractC5116s.m12595e(str3);
                                                        classLoaderM17649a = new DelegateLastClassLoader(str3, ClassLoader.getSystemClassLoader());
                                                    }
                                                    m17645f(classLoaderM17649a);
                                                    declaredField.set(null, classLoaderM17649a);
                                                    f36155d = bool2;
                                                    return iM17644e;
                                                }
                                                return iM17644e;
                                            } catch (C8550a unused2) {
                                                declaredField.set(null, ClassLoader.getSystemClassLoader());
                                                bool = Boolean.FALSE;
                                            }
                                        }
                                    }
                                }
                                f36155d = bool;
                            } catch (Throwable th3) {
                                throw th3;
                            }
                        }
                    } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e2) {
                        Log.w("DynamiteModule", "Failed to load module via V2: " + e2.toString());
                        bool = Boolean.FALSE;
                    }
                }
                if (bool.booleanValue()) {
                    try {
                        return m17644e(context, str, z9, false);
                    } catch (C8550a e11) {
                        Log.w("DynamiteModule", "Failed to retrieve remote module version: " + e11.getMessage());
                        return 0;
                    }
                }
                C8556g c8556gM17647h = m17647h(context);
                try {
                    if (c8556gM17647h == null) {
                        return 0;
                    }
                    try {
                        Parcel parcelM18191w = c8556gM17647h.m18191w(c8556gM17647h.m18192x(), 6);
                        int i12 = parcelM18191w.readInt();
                        parcelM18191w.recycle();
                        if (i12 >= 3) {
                            ThreadLocal threadLocal = f36160i;
                            C8555f c8555f = (C8555f) threadLocal.get();
                            if (c8555f != null && (cursor = c8555f.f36168a) != null) {
                                return cursor.getInt(0);
                            }
                            Cursor cursor3 = (Cursor) BinderC8210b.m17309K(c8556gM17647h.m17653M(new BinderC8210b(context), str, z9, ((Long) f36161j.get()).longValue()));
                            if (cursor3 != null) {
                                try {
                                    if (cursor3.moveToFirst()) {
                                        i11 = cursor3.getInt(0);
                                        if (i11 > 0) {
                                            C8555f c8555f2 = (C8555f) threadLocal.get();
                                            if (c8555f2 == null || c8555f2.f36168a != null) {
                                                z11 = false;
                                            } else {
                                                c8555f2.f36168a = cursor3;
                                            }
                                            cursor2 = z11 ? null : cursor3;
                                        }
                                        if (cursor2 != null) {
                                            cursor2.close();
                                        }
                                    }
                                } catch (RemoteException e12) {
                                    remoteException = e12;
                                    cursor2 = cursor3;
                                    Log.w("DynamiteModule", "Failed to retrieve remote module version: " + remoteException.getMessage());
                                    if (cursor2 == null) {
                                        return 0;
                                    }
                                    cursor2.close();
                                    return 0;
                                } catch (Throwable th4) {
                                    th2 = th4;
                                    cursor2 = cursor3;
                                    if (cursor2 == null) {
                                        throw th2;
                                    }
                                    cursor2.close();
                                    throw th2;
                                }
                            }
                            Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                            if (cursor3 == null) {
                                return 0;
                            }
                            cursor3.close();
                            return 0;
                        }
                        if (i12 == 2) {
                            Log.w("DynamiteModule", "IDynamite loader version = 2, no high precision latency measurement.");
                            BinderC8210b binderC8210b = new BinderC8210b(context);
                            Parcel parcelM18192x = c8556gM17647h.m18192x();
                            AbstractC9428a.m18591c(parcelM18192x, binderC8210b);
                            parcelM18192x.writeString(str);
                            parcelM18192x.writeInt(z9 ? 1 : 0);
                            Parcel parcelM18191w2 = c8556gM17647h.m18191w(parcelM18192x, 5);
                            i11 = parcelM18191w2.readInt();
                            parcelM18191w2.recycle();
                        } else {
                            Log.w("DynamiteModule", "IDynamite loader version < 2, falling back to getModuleVersion2");
                            BinderC8210b binderC8210b2 = new BinderC8210b(context);
                            Parcel parcelM18192x2 = c8556gM17647h.m18192x();
                            AbstractC9428a.m18591c(parcelM18192x2, binderC8210b2);
                            parcelM18192x2.writeString(str);
                            parcelM18192x2.writeInt(z9 ? 1 : 0);
                            Parcel parcelM18191w3 = c8556gM17647h.m18191w(parcelM18192x2, 3);
                            i11 = parcelM18191w3.readInt();
                            parcelM18191w3.recycle();
                        }
                        return i11;
                    } catch (RemoteException e13) {
                        remoteException = e13;
                    }
                } catch (Throwable th5) {
                    th2 = th5;
                }
            }
        } catch (Throwable th6) {
            try {
                AbstractC5116s.m12595e(context);
                throw th6;
            } catch (Exception e14) {
                Log.e("CrashUtils", "Error adding exception to DropBox!", e14);
                throw th6;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static int m17644e(Context context, String str, boolean z9, boolean z11) throws Throwable {
        Throwable th2;
        Exception exc;
        boolean z12;
        Cursor cursor = null;
        try {
            try {
                boolean z13 = true;
                Cursor cursorQuery = context.getContentResolver().query(new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").path(true != z9 ? "api" : "api_force_staging").appendPath(str).appendQueryParameter("requestStartTime", String.valueOf(((Long) f36161j.get()).longValue())).build(), null, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            boolean z14 = false;
                            int i11 = cursorQuery.getInt(0);
                            if (i11 > 0) {
                                synchronized (C8553d.class) {
                                    try {
                                        f36156e = cursorQuery.getString(2);
                                        int columnIndex = cursorQuery.getColumnIndex("loaderVersion");
                                        if (columnIndex >= 0) {
                                            f36158g = cursorQuery.getInt(columnIndex);
                                        }
                                        int columnIndex2 = cursorQuery.getColumnIndex("disableStandaloneDynamiteLoader2");
                                        if (columnIndex2 >= 0) {
                                            z12 = cursorQuery.getInt(columnIndex2) != 0;
                                            f36157f = z12;
                                        } else {
                                            z12 = false;
                                        }
                                    } catch (Throwable th3) {
                                        throw th3;
                                    }
                                }
                                C8555f c8555f = (C8555f) f36160i.get();
                                if (c8555f == null || c8555f.f36168a != null) {
                                    z13 = false;
                                } else {
                                    c8555f.f36168a = cursorQuery;
                                }
                                cursor = z13 ? null : cursorQuery;
                                z14 = z12;
                            } else {
                                cursor = cursorQuery;
                            }
                            if (z11 && z14) {
                                throw new C8550a("forcing fallback to container DynamiteLoader impl");
                            }
                            if (cursor != null) {
                                cursor.close();
                            }
                            return i11;
                            if (exc instanceof C8550a) {
                                throw exc;
                            }
                            throw new C8550a("V2 version check failed: " + exc.getMessage(), exc);
                        }
                    } catch (Exception e2) {
                        exc = e2;
                    } catch (Throwable th4) {
                        cursor = cursorQuery;
                        th2 = th4;
                        if (cursor == null) {
                            throw th2;
                        }
                        cursor.close();
                        throw th2;
                    }
                }
                Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                throw new C8550a("Failed to connect to dynamite module ContentResolver.");
            } catch (Exception e11) {
                exc = e11;
            }
        } catch (Throwable th5) {
            th2 = th5;
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m17645f(ClassLoader classLoader) throws C8550a {
        try {
            C8557h c8557h = null;
            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor(null).newInstance(null);
            if (iBinder != null) {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");
                c8557h = iInterfaceQueryLocalInterface instanceof C8557h ? (C8557h) iInterfaceQueryLocalInterface : new C8557h(iBinder, "com.google.android.gms.dynamite.IDynamiteLoaderV2", 1);
            }
            f36164m = c8557h;
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e2) {
            throw new C8550a("Failed to instantiate dynamite loader", e2);
        }
    }

    /* JADX INFO: renamed from: g */
    public static boolean m17646g(Context context) {
        ApplicationInfo applicationInfo;
        Boolean bool = Boolean.TRUE;
        if (bool.equals(null) || bool.equals(f36159h)) {
            return true;
        }
        boolean z9 = false;
        if (f36159h == null) {
            ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.chimera", 0);
            if (C3975e.f20693b.m11413c(context, 10000000) == 0 && providerInfoResolveContentProvider != null && "com.google.android.gms".equals(providerInfoResolveContentProvider.packageName)) {
                z9 = true;
            }
            f36159h = Boolean.valueOf(z9);
            if (z9 && (applicationInfo = providerInfoResolveContentProvider.applicationInfo) != null && (applicationInfo.flags & 129) == 0) {
                Log.i("DynamiteModule", "Non-system-image GmsCore APK, forcing V1");
                f36157f = true;
            }
        }
        if (!z9) {
            Log.e("DynamiteModule", "Invalid GmsCore APK, remote loading disabled.");
        }
        return z9;
    }

    /* JADX INFO: renamed from: h */
    public static C8556g m17647h(Context context) {
        C8556g c8556g;
        synchronized (C8553d.class) {
            C8556g c8556g2 = f36163l;
            if (c8556g2 != null) {
                return c8556g2;
            }
            try {
                IBinder iBinder = (IBinder) context.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance();
                if (iBinder == null) {
                    c8556g = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoader");
                    c8556g = iInterfaceQueryLocalInterface instanceof C8556g ? (C8556g) iInterfaceQueryLocalInterface : new C8556g(iBinder, "com.google.android.gms.dynamite.IDynamiteLoader", 1);
                }
                if (c8556g != null) {
                    f36163l = c8556g;
                    return c8556g;
                }
            } catch (Exception e2) {
                Log.e("DynamiteModule", "Failed to load IDynamiteLoader from GmsCore: " + e2.getMessage());
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final IBinder m17648b(String str) {
        try {
            return (IBinder) this.f36165a.getClassLoader().loadClass(str).newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e2) {
            throw new C8550a("Failed to instantiate module class: ".concat(str), e2);
        }
    }
}
