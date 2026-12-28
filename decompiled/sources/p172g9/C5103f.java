package p172g9;

import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;
import p009a8.C0175j;

/* JADX INFO: renamed from: g9.f */
/* JADX INFO: loaded from: classes.dex */
public final class C5103f {

    /* JADX INFO: renamed from: b */
    public static final C0175j f23990b = new C0175j("LibraryVersion", "", 1);

    /* JADX INFO: renamed from: c */
    public static final C5103f f23991c = new C5103f();

    /* JADX INFO: renamed from: a */
    public final ConcurrentHashMap f23992a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public final String m12579a(String str) throws Throwable {
        IOException e2;
        String str2;
        InputStream resourceAsStream;
        C0175j c0175j = f23990b;
        AbstractC5116s.m12594d(str, "Please provide a valid libraryName");
        ConcurrentHashMap concurrentHashMap = this.f23992a;
        if (concurrentHashMap.containsKey(str)) {
            return (String) concurrentHashMap.get(str);
        }
        Properties properties = new Properties();
        InputStream inputStream = null;
        property = null;
        property = null;
        String property = null;
        InputStream inputStream2 = null;
        try {
            try {
                resourceAsStream = C5103f.class.getResourceAsStream("/" + str + ".properties");
                try {
                    if (resourceAsStream != null) {
                        properties.load(resourceAsStream);
                        property = properties.getProperty("version", null);
                        String str3 = str + " version is " + property;
                        if (Log.isLoggable(c0175j.f505b, 2)) {
                            Log.v("LibraryVersion", c0175j.m408a(str3));
                        }
                    } else {
                        String str4 = "Failed to get app version for libraryName: " + str;
                        if (Log.isLoggable(c0175j.f505b, 5)) {
                            Log.w("LibraryVersion", c0175j.m408a(str4));
                        }
                    }
                } catch (IOException e11) {
                    e2 = e11;
                    String str5 = property;
                    inputStream = resourceAsStream;
                    str2 = str5;
                    String str6 = "Failed to get app version for libraryName: " + str;
                    if (Log.isLoggable(c0175j.f505b, 6)) {
                        Log.e("LibraryVersion", c0175j.m408a(str6), e2);
                    }
                    InputStream inputStream3 = inputStream;
                    property = str2;
                    resourceAsStream = inputStream3;
                } catch (Throwable th2) {
                    th = th2;
                    inputStream2 = resourceAsStream;
                    if (inputStream2 != null) {
                        try {
                            inputStream2.close();
                        } catch (IOException unused) {
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (IOException e12) {
            e2 = e12;
            str2 = null;
        }
        if (resourceAsStream != null) {
            try {
                resourceAsStream.close();
            } catch (IOException unused2) {
            }
        }
        if (property == null) {
            if (Log.isLoggable(c0175j.f505b, 3)) {
                Log.d("LibraryVersion", c0175j.m408a(".properties file is dropped during release process. Failure to read app version is expected during Google internal testing where locally-built libraries are used"));
            }
            property = "UNKNOWN";
        }
        concurrentHashMap.put(str, property);
        return property;
    }
}
