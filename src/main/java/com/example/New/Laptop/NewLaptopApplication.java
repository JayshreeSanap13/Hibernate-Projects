package com.example.New.Laptop;

import com.example.New.Laptop.DAO.laptopImpl;
import com.example.New.Laptop.Entity.laptop;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Scanner;

@SpringBootApplication
public class NewLaptopApplication {

	public static void main(String[] args) {
		SpringApplication.run(NewLaptopApplication.class, args);
	}

	@Bean
	public CommandLineRunner commandLineRunner(laptopImpl mgr) {
		return runner -> {
			Scanner sc = new Scanner(System.in);

			while (true) {
				System.out.println();
				System.out.println("********************WELCOME*******************");
				System.out.println("***************LAPTOP MALL********************");
				System.out.println();
				System.out.println("               SERVICES");
				System.out.println();
				System.out.println("1. Add LAPTOP");
				System.out.println("2. Search a LAPTOP BY ID");
				System.out.println("3. Search a LAPTOP BY IMEI_NUM");
				System.out.println("4. UPDATE A LAPTOP");
				System.out.println("5. DELETE A LAPTOP");
				System.out.println("6. Exit");
				System.out.print("Enter choice : ");

				int choice = sc.nextInt();
				sc.nextLine(); // consume newline

				switch (choice) {
					case 1:
						System.out.print("Enter IMEI Number: ");
						int imei = sc.nextInt();
						sc.nextLine();
						System.out.print("Enter Model: ");
						String model = sc.nextLine();
						System.out.print("Enter Brand: ");
						String brand = sc.nextLine();
						System.out.print("Enter Processor: ");
						String processor = sc.nextLine();

						laptop lap = new laptop(imei, model, brand, processor);
						mgr.addLaptop(lap);
						break;

					case 2:
						System.out.print("Enter Laptop ID: ");
						int id = sc.nextInt();
						laptop foundById = mgr.findById(id);
						System.out.println(foundById != null ? foundById : "Laptop not found");
						break;

					case 3:
						System.out.print("Enter IMEI Number: ");
						int imeiSearch = sc.nextInt();
						laptop foundByImei = mgr.findByImeiNum(imeiSearch);
						System.out.println(foundByImei != null ? foundByImei : "Laptop not found");
						break;

					case 4:
						System.out.print("Enter Laptop ID: ");
						int updateId = sc.nextInt();
						sc.nextLine();
						System.out.print("Enter new Processor: ");
						String newProcessor = sc.nextLine();
						mgr.update(updateId, newProcessor);
						break;

					case 5:
						System.out.print("Enter Laptop ID to delete: ");
						int deleteId = sc.nextInt();
						mgr.removeById(deleteId);
						break;

					case 6:
						return;

					default:
						System.out.println("Invalid Input..!!");
				}
			}
		};
	}
}
