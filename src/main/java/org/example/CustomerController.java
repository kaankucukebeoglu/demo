package org.example;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
public class CustomerController {
    @Autowired
    private CustomerRepository customerRepository;

    @PostMapping("/musteriler")
    public Customer musteriEkle(@RequestBody Customer customer) {
        return customerRepository.save(customer);
    }

    @GetMapping("/musteriler")
    public List<Customer> tumMusterileriGetir() {
        return customerRepository.findAll();
    }

}
