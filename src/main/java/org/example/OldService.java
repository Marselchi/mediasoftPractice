package org.example;

@DeprecatedEx(message = "Используйте NewService вместо этого")
public class OldService {
    @DeprecatedEx(message = "Используйте processNew()")
    public void process() {
    }

    public void processNew() {
    }
}
