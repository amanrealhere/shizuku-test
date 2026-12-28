package p498v7;

import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: v7.k */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CallableC10706k implements Callable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f42716a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f42717b;

    public /* synthetic */ CallableC10706k(int i11, Object obj) {
        this.f42716a = i11;
        this.f42717b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() throws IOException {
        int i11 = this.f42716a;
        Object obj = this.f42717b;
        switch (i11) {
            case 0:
                return AbstractC10709n.m20032c((ByteArrayInputStream) obj, null);
            default:
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(((Process) obj).getInputStream(), StandardCharsets.UTF_8));
                StringBuilder sb2 = new StringBuilder();
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        return sb2.toString().trim();
                    }
                    sb2.append(line);
                    sb2.append(System.lineSeparator());
                }
                break;
        }
    }
}
