package test;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

class EvenOdd {

	int n;
	int counter;

	EvenOdd(int n) {
		this.n = n;
		this.counter = 1;
	}

	public synchronized void printEven() throws InterruptedException {
		while (counter <= n) {
			while (counter % 2 != 0) {
				wait();
			}
			if (counter <= n) {
				System.out.println("Thread Even " + Thread.currentThread().getName() + " : " + counter);
				counter++;
				notify();
			}
		}
	}

	public synchronized void printOdd() throws InterruptedException {
		while (counter <= n) {
			while (counter % 2 == 0) {
				wait();
			}
			if (counter <= n) {
				System.out.println("Thread odd " + Thread.currentThread().getName() + " : " + counter);
				counter++;
				notify();
			}
		}
	}

}

public class MultipleThreadTest {
	public static void main(String[] args) {
		System.out.println(">>>>>>>>>>>>>>>>Testing>>>>>>>>>>>>");
		int n = 10;
		EvenOdd eo = new EvenOdd(n);
		ExecutorService executorService = Executors.newFixedThreadPool(2);
		executorService.execute(() -> {
			try {
				eo.printEven();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		});

		executorService.execute(() -> {
			try {
				eo.printOdd();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		});

		executorService.shutdown();

	}

}
