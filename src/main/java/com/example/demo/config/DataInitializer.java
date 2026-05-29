package com.example.demo.config;

import com.example.demo.entity.Customer;
import com.example.demo.entity.ServiceType;
import com.example.demo.entity.Transaction;
import com.example.demo.repository.CustomerRepository;
import com.example.demo.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.Arrays;

@Component
public class DataInitializer implements CommandLineRunner {

    private final CustomerRepository customerRepository;
    private final TransactionRepository transactionRepository;

    @Autowired
    public DataInitializer(CustomerRepository customerRepository, TransactionRepository transactionRepository) {
        this.customerRepository = customerRepository;
        this.transactionRepository = transactionRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (customerRepository.count() == 0) {
            Customer customerA = new Customer();
            customerA.setCustomerCode("KH-0001");
            customerA.setName("Nguyễn Văn A");
            customerA.setPhone("0901234567");
            customerA.setEmail("nguyenvana@gmail.com");

            Customer customerB = new Customer();
            customerB.setCustomerCode("KH-0002");
            customerB.setName("Nguyễn Văn B");
            customerB.setPhone("0907654321");
            customerB.setEmail("nguyenvanb@gmail.com");

            Customer customerC = new Customer();
            customerC.setCustomerCode("KH-0003");
            customerC.setName("Nguyễn Văn C");
            customerC.setPhone("0911223344");
            customerC.setEmail("nguyenvanc@gmail.com");

            customerRepository.saveAll(Arrays.asList(customerA, customerB, customerC));

            if (transactionRepository.count() == 0) {
                Transaction t1 = new Transaction();
                t1.setTransactionCode("MGD-0001");
                t1.setCustomer(customerA);
                t1.setServiceType(ServiceType.NHA_VA_DAT);
                t1.setTransactionDate(LocalDate.of(2026, 12, 12));
                t1.setPrice(2000000.0);
                t1.setArea(100.0);

                Transaction t2 = new Transaction();
                t2.setTransactionCode("MGD-0002");
                t2.setCustomer(customerB);
                t2.setServiceType(ServiceType.DAT);
                t2.setTransactionDate(LocalDate.of(2026, 12, 12));
                t2.setPrice(3000000.0);
                t2.setArea(200.0);

                Transaction t3 = new Transaction();
                t3.setTransactionCode("MGD-0003");
                t3.setCustomer(customerC);
                t3.setServiceType(ServiceType.NHA_VA_DAT);
                t3.setTransactionDate(LocalDate.of(2026, 12, 12));
                t3.setPrice(5000000.0);
                t3.setArea(100.0);

                transactionRepository.saveAll(Arrays.asList(t1, t2, t3));
            }
        }
    }
}
