package kz.chesschicken.openrbl.main;

public class ReturnWithResult<T> {
    public final int result;
    public final T value;
    public Exception e;

    public ReturnWithResult(int n, T t) {
        this.result = n;
        this.value = t;
    }

    public ReturnWithResult(int n, T t, Exception exception) {
        this.result = n;
        this.value = t;
        this.e = exception;
    }

    public void setException(Exception exception) {
        this.e = exception;
    }

    public boolean hasException() {
        return this.e != null;
    }
}

