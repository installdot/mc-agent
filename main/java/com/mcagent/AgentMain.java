package com.mcagent;

import java.lang.instrument.Instrumentation;

public class AgentMain {

    public static void premain(String args, Instrumentation inst) {
        agentmain(args, inst);
    }

    public static void agentmain(String args, Instrumentation inst) {
        System.out.println("[McAgent] Attached successfully!");

        Thread t = new Thread(() -> {
            new KeyListener().start();
        });
        t.setDaemon(true);
        t.setName("McAgent-Thread");
        t.start();
    }
}