package io.grpc.stub;

/* JADX INFO: loaded from: classes2.dex */
public interface StreamObserver {
    void onCompleted();

    void onError(Throwable th2);

    void onNext(Object obj);
}
