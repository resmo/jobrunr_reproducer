package ch.resmo.myapp.app;

import lombok.extern.slf4j.Slf4j;

import java.util.concurrent.TimeUnit;

@Slf4j
public class Helper {
    public static Long stringToLong(String paramId) {
        Long id;
        try {
            id = Long.valueOf(paramId);
        } catch (NumberFormatException ex) {
            id = null;
        }
        return id;
    }

    public static void pause(int s) {
        try {
            log.info("Sleeping for s: " + s);
            TimeUnit.SECONDS.sleep(s);
        } catch (InterruptedException e) {
            System.err.format("IOException: %s%n", e);
        }
    }

}
