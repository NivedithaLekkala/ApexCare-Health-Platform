package com.apexcare.billing;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/bills")
public class BillController {
 private final BillRepository repo;
 public BillController(BillRepository r){repo=r;}
 @GetMapping public List<Bill> all(){return repo.findAll();}
 @GetMapping("/{id}") public Bill get(@PathVariable Long id){return repo.findById(id).orElseThrow();}
 @PostMapping public Bill create(@RequestBody Bill b){b.setTotal(b.getConsultationFee()+b.getMedicineFee()); if(b.getStatus()==null)b.setStatus("PENDING");return repo.save(b);}
 @PutMapping("/{id}/pay") public Bill pay(@PathVariable Long id){Bill b=repo.findById(id).orElseThrow();b.setStatus("PAID");return repo.save(b);}
}
