package main.domain;

/**
 * Einfache Runtime-Exception, die bei invaliden Domänenwerten geworfen wird.
 */
public class FalscherWertException extends RuntimeException {
    public FalscherWertException() {
        super();
    }

    public FalscherWertException(String message) {
        super(message);
    }

    public FalscherWertException(String message, Throwable cause) {
        super(message, cause);
    }

    public FalscherWertException(Throwable cause) {
        super(cause);
    }
}

