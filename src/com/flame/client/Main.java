package com.flame.client;

/*
	Exit codes meanings here:
		- 0 Everything's fine, no errors.
		- 1 There is an error, it could be anything, time to worry.
		- 2 Depency not installed, auto installing failed (for some reason).
*/

public class Main {
	final static String DEVMODE_KEY = "noBug@dev";
	static int exitCode;

	public static void main (String[] args) {
		if (args.length > 0) {
			if (args[0].equals(DEVMODE_KEY)) {
				System.out.println("DevMode is on.");
				System.out.println("(pls no bugs)");

				exitCode = test();
			} else {
				exitCode = execute();
			}
		} else {
			exitCode = execute();
		}

		System.out.printf("Exited with the code %d.", exitCode);
		System.exit(0);
	}

	public static int test () {
		try {
			Message msg1 = new Message ("Ciao");
			Message msg2 = new Message ("Come stai.");
			Message msg3 = new Message ("Questi sono messaggi di prova.");
			Message msg4 = new Message ("Se l'orario riportato è corretto, funziona tutto.");

			System.out.println(msg1);
			System.out.println(msg2);
			System.out.println(msg3);
			System.out.println(msg4);
		} catch (Exception e) {
			System.out.println(e);
			return 1;
		}

		return 0;
	}

	public static int execute () {
		return 0; // TODO
	}
}
