package com.OOPSprograms;

abstract class AbstaractVehicle {

	abstract void start();

	abstract class AbstrractVehicle {
		abstract void start();

		void stop() {
			System.out.println("vehicle can stop");
		}

		class car extends AbstaractVehicle {

			@Override
			void start() {
				System.out.println("car will start");
			}

			class bike extends AbstaractVehicle {

				@Override
				void start() {
					System.out.println("bike will start");
				}

				class truck extends AbstaractVehicle {

					@Override
					void start() {
						System.out.println("truck will start");
					}

				}
			}

			public static void main(String[] args) {
           
			}
			
		}

	}

}
