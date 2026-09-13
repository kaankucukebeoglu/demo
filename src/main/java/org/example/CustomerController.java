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

    @GetMapping("/musteriler/{id}")
    public Customer tekMusteriGetir(@PathVariable Long id) {
        return customerRepository.findById(id).orElse(null);
    }

    @PutMapping("/musteriler/{id}")
    public Customer musteriGuncelle(@PathVariable Long id, @RequestBody Customer yeniBilgi) {
        Customer musteri = customerRepository.findById(id).orElse(null);
        if (musteri != null) {
            musteri.setName(yeniBilgi.getName());
            musteri.setEmail(yeniBilgi.getEmail());
            return customerRepository.save(musteri);
        }
        return null;
    }

    @DeleteMapping("/musteriler/{id}")
    public String musteriSil(@PathVariable Long id) {
        customerRepository.deleteById(id);
        return "Müşteri silindi: " + id;
    }
}