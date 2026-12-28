package io.reactivex.exceptions;

import androidx.fragment.app.C0436e0;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import yt.C12890a;

/* JADX INFO: loaded from: classes2.dex */
public final class CompositeException extends RuntimeException {

    /* JADX INFO: renamed from: a */
    public final List f26328a;

    /* JADX INFO: renamed from: b */
    public final String f26329b;

    /* JADX INFO: renamed from: c */
    public C0436e0 f26330c;

    public CompositeException(Throwable... thArr) {
        this(Arrays.asList(thArr));
    }

    /* JADX INFO: renamed from: a */
    public static void m13392a(StringBuilder sb2, Throwable th2, String str) {
        sb2.append(str);
        sb2.append(th2);
        sb2.append('\n');
        for (StackTraceElement stackTraceElement : th2.getStackTrace()) {
            sb2.append("\t\tat ");
            sb2.append(stackTraceElement);
            sb2.append('\n');
        }
        if (th2.getCause() != null) {
            sb2.append("\tCaused by: ");
            m13392a(sb2, th2.getCause(), "");
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m13393b(C12890a c12890a) {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append(this);
        sb2.append('\n');
        for (StackTraceElement stackTraceElement : getStackTrace()) {
            sb2.append("\tat ");
            sb2.append(stackTraceElement);
            sb2.append('\n');
        }
        int i11 = 1;
        for (Throwable th2 : this.f26328a) {
            sb2.append("  ComposedException ");
            sb2.append(i11);
            sb2.append(" :\n");
            m13392a(sb2, th2, "\t");
            i11++;
        }
        String string = sb2.toString();
        switch (c12890a.f47652a) {
            case 0:
                ((PrintStream) c12890a.f47653b).println((Object) string);
                break;
            default:
                ((PrintWriter) c12890a.f47653b).println((Object) string);
                break;
        }
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable getCause() {
        try {
            if (this.f26330c == null) {
                C0436e0 c0436e0 = new C0436e0(15);
                HashSet hashSet = new HashSet();
                C0436e0 c0436e1 = c0436e0;
                for (Throwable runtimeException : this.f26328a) {
                    if (!hashSet.contains(runtimeException)) {
                        hashSet.add(runtimeException);
                        ArrayList<Throwable> arrayList = new ArrayList();
                        Throwable cause = runtimeException.getCause();
                        if (cause != null && cause != runtimeException) {
                            while (true) {
                                arrayList.add(cause);
                                Throwable cause2 = cause.getCause();
                                if (cause2 == null || cause2 == cause) {
                                    break;
                                    break;
                                }
                                cause = cause2;
                            }
                        }
                        for (Throwable th2 : arrayList) {
                            if (hashSet.contains(th2)) {
                                runtimeException = new RuntimeException("Duplicate found in causal chain so cropping to prevent loop ...");
                            } else {
                                hashSet.add(th2);
                            }
                        }
                        try {
                            c0436e1.initCause(runtimeException);
                        } catch (Throwable unused) {
                        }
                        Throwable cause3 = c0436e1.getCause();
                        if (cause3 != null && c0436e1 != cause3) {
                            while (true) {
                                Throwable cause4 = cause3.getCause();
                                if (cause4 == null || cause4 == cause3) {
                                    break;
                                    break;
                                }
                                cause3 = cause4;
                            }
                            c0436e1 = cause3;
                        }
                    }
                }
                this.f26330c = c0436e0;
            }
        } catch (Throwable th3) {
            throw th3;
        }
        return this.f26330c;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.f26329b;
    }

    @Override // java.lang.Throwable
    public final void printStackTrace() {
        printStackTrace(System.err);
    }

    @Override // java.lang.Throwable
    public final void printStackTrace(PrintStream printStream) {
        m13393b(new C12890a(0, printStream));
    }

    public CompositeException(List list) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Throwable th2 = (Throwable) it.next();
                if (th2 instanceof CompositeException) {
                    linkedHashSet.addAll(((CompositeException) th2).f26328a);
                } else if (th2 != null) {
                    linkedHashSet.add(th2);
                } else {
                    linkedHashSet.add(new NullPointerException("Throwable was null!"));
                }
            }
        } else {
            linkedHashSet.add(new NullPointerException("errors was null"));
        }
        if (!linkedHashSet.isEmpty()) {
            arrayList.addAll(linkedHashSet);
            List listUnmodifiableList = Collections.unmodifiableList(arrayList);
            this.f26328a = listUnmodifiableList;
            this.f26329b = listUnmodifiableList.size() + " exceptions occurred. ";
            return;
        }
        throw new IllegalArgumentException("errors is empty");
    }

    @Override // java.lang.Throwable
    public final void printStackTrace(PrintWriter printWriter) {
        m13393b(new C12890a(1, printWriter));
    }
}
