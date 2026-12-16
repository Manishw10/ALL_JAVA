	package Java8;

	public class Threading {
		int cnt=0;

		public static void main(String[] args) throws InterruptedException {
			Threading th=new Threading();
			Runnable rn= ()->{
				for(int i=0;i<10000;i++) {
	//				System.out.println(Thread.currentThread().getName()+"    "+ i);
					th.cnt++;

				}
			};

			Thread t1=new Thread(rn);

			Thread t2=new Thread(rn);

			t1.start();
			t2.start();
			t1.join();
			t2.join();
			System.out.println(th.cnt);






		}
	}
