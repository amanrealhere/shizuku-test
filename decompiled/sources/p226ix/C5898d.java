package p226ix;

import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: ix.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C5898d {
    /* JADX INFO: renamed from: a */
    public static InputStream m13483a(String path) throws IOException {
        AbstractC6405j.m14278f(path, "path");
        ClassLoader classLoader = C5898d.class.getClassLoader();
        if (classLoader == null) {
            return ClassLoader.getSystemResourceAsStream(path);
        }
        URL resource = classLoader.getResource(path);
        if (resource == null) {
            return null;
        }
        URLConnection uRLConnectionOpenConnection = resource.openConnection();
        uRLConnectionOpenConnection.setUseCaches(false);
        return uRLConnectionOpenConnection.getInputStream();
    }
}
