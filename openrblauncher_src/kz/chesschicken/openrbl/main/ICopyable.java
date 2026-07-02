package kz.chesschicken.openrbl.main;

import org.jetbrains.annotations.NotNull;

public interface ICopyable<T> {
    @NotNull
    public T getCopy();
}

