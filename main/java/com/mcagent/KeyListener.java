package com.mcagent;

import java.awt.AWTEvent;
import java.awt.Toolkit;
import java.awt.event.AWTEventListener;
import java.awt.event.KeyEvent;

public class KeyListener {

    private boolean held = false;

    public void start() {
        System.out.println("[McAgent] Listening for Right Shift...");

        Toolkit.getDefaultToolkit().addAWTEventListener(new AWTEventListener() {
            @Override
            public void eventDispatched(AWTEvent event) {
                if (!(event instanceof KeyEvent)) return;

                KeyEvent ke = (KeyEvent) event;

                boolean isRightShift =
                    ke.getKeyCode() == KeyEvent.VK_SHIFT &&
                    ke.getKeyLocation() == KeyEvent.KEY_LOCATION_RIGHT;

                if (!isRightShift) return;

                // KEY_PRESSED
                if (ke.getID() == KeyEvent.KEY_PRESSED && !held) {
                    held = true;
                    System.out.println("[McAgent] Work"); // shows in Minecraft log
                }

                // KEY_RELEASED
                if (ke.getID() == KeyEvent.KEY_RELEASED) {
                    held = false;
                }
            }
        }, AWTEvent.KEY_EVENT_MASK);

        // Keep thread alive
        while (true) {
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                break;
            }
        }
    }
}