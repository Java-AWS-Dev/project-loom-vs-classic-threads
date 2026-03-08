package project_loom_vs_classic_threads;

import java.util.concurrent.Executors;
import java.util.stream.IntStream;

public class ScalabilityShowdown {

	public static void main(String[] args) {

		System.out.println("--- Starting THE OLD WAY (Platform Threads) ---");

		// Fixed pool of 200. Anything beyond 200 must wait in a queue.
		var classicalPool = Executors.newFixedThreadPool(200);

		for (int i = 0; i < 201; i++) {
			int taskId = i;
			classicalPool.submit(() -> {
				System.out.println("[Old Way] Task " + taskId + " running on: " + Thread.currentThread());
				performExpensiveIO(taskId);
			});
		}
		classicalPool.shutdown();

		// Wait a bit for logs to settle
		sleep(2000);

		System.out.println("\n--- Starting THE NEW WAY (Project Loom) ---");

		// Spawns a unique Virtual Thread for every single task.
		try (var virtualThreadExecutor = Executors.newVirtualThreadPerTaskExecutor()) {
			IntStream.range(0, 1000).forEach(i -> {
				virtualThreadExecutor.submit(() -> {
					// This will print "VirtualThread" and show it's mounted on a carrier thread
					System.out.println("[New Way] Task " + i + " running on: " + Thread.currentThread());
					performExpensiveIO(i);
				});
			});
		}

		System.out.println("\n--- Comparison Complete ---");
	}

	private static void performExpensiveIO(int id) {
		try {
			Thread.sleep(100);
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}
	}

	private static void sleep(long ms) {
		try {
			Thread.sleep(ms);
		} catch (InterruptedException e) {
		}
	}
}
