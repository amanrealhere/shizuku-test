package p115e8;

import java.io.BufferedReader;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import p188h8.AbstractC5359b;
import p227iz.C5906g;

/* JADX INFO: renamed from: e8.a */
/* JADX INFO: loaded from: classes.dex */
public final class C4204a implements Closeable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f21317a = 1;

    /* JADX INFO: renamed from: b */
    public Object f21318b;

    public C4204a(HttpURLConnection httpURLConnection) {
        this.f21318b = httpURLConnection;
    }

    /* JADX INFO: renamed from: a */
    public String m11593a() {
        HttpURLConnection httpURLConnection = (HttpURLConnection) this.f21318b;
        boolean z9 = false;
        try {
            if (httpURLConnection.getResponseCode() / 100 == 2) {
                z9 = true;
            }
        } catch (IOException unused) {
        }
        if (z9) {
            return null;
        }
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Unable to fetch ");
            sb2.append(httpURLConnection.getURL());
            sb2.append(". Failed with ");
            sb2.append(httpURLConnection.getResponseCode());
            sb2.append("\n");
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getErrorStream()));
            StringBuilder sb3 = new StringBuilder();
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line != null) {
                        sb3.append(line);
                        sb3.append('\n');
                    } else {
                        try {
                            break;
                        } catch (Exception unused2) {
                        }
                    }
                } catch (Throwable th2) {
                    try {
                        bufferedReader.close();
                    } catch (Exception unused3) {
                    }
                    throw th2;
                }
            }
            bufferedReader.close();
            sb2.append(sb3.toString());
            return sb2.toString();
        } catch (IOException e2) {
            AbstractC5359b.m12838c("get error failed ", e2);
            return e2.getMessage();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        switch (this.f21317a) {
            case 0:
                ((HttpURLConnection) this.f21318b).disconnect();
                return;
            default:
                if (((C5906g) this.f21318b) == null) {
                    throw new IllegalStateException("not attached to a buffer");
                }
                this.f21318b = null;
                return;
        }
    }

    public C4204a() {
    }
}
