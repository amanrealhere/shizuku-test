package p522w9;

import android.os.Parcel;
import android.os.Process;
import android.util.Log;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.reflect.Method;
import kotlin.jvm.internal.AbstractC6405j;
import p233j4.C6095z;

/* JADX INFO: renamed from: w9.rb */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11283rb {
    /* JADX INFO: renamed from: a */
    public static final Exception m20546a(String str, FileNotFoundException fileNotFoundException) {
        int i11;
        boolean zEquals = false;
        try {
            Method method = Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class);
            AbstractC6405j.m14277e(method, "getMethod(...)");
            try {
                Parcel parcelObtain = Parcel.obtain();
                AbstractC6405j.m14277e(parcelObtain, "obtain(...)");
                Process.myUserHandle().writeToParcel(parcelObtain, 0);
                parcelObtain.setDataPosition(0);
                i11 = parcelObtain.readInt();
            } catch (Throwable unused) {
                Log.d("DirectBootExceptionUtil", "Error when reading current user id. Selected default user id `0`.");
                i11 = 0;
            }
            Object objInvoke = method.invoke(null, "sys.user." + i11 + ".ce_available", "false");
            AbstractC6405j.m14276d(objInvoke, "null cannot be cast to non-null type kotlin.String");
            zEquals = ((String) objInvoke).equals("true");
        } catch (Throwable th2) {
            AbstractC11229oe.m20518a(fileNotFoundException, th2);
        }
        if (zEquals || str == null) {
            return fileNotFoundException;
        }
        File file = new File(str, "siblingTestFile.txt");
        if (file.exists()) {
            file.delete();
        }
        try {
            file.createNewFile();
            return fileNotFoundException;
        } catch (IOException unused2) {
            return new C6095z(fileNotFoundException);
        } finally {
            file.delete();
        }
    }
}
