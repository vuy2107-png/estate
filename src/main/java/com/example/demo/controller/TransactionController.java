package com.example.demo.controller;

import com.example.demo.entity.ServiceType;
import com.example.demo.entity.Transaction;
import com.example.demo.service.CustomerService;
import com.example.demo.service.TransactionService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping({"/", "/transactions"})
public class TransactionController {

    private final TransactionService transactionService;
    private final CustomerService customerService;

    @Autowired
    public TransactionController(TransactionService transactionService, CustomerService customerService) {
        this.transactionService = transactionService;
        this.customerService = customerService;
    }

    @GetMapping
    public String listTransactions(
            @RequestParam(value = "customerName", required = false, defaultValue = "") String customerName,
            @RequestParam(value = "serviceType", required = false) ServiceType serviceType,
            Model model) {
        
        List<Transaction> transactions;
        if ((customerName != null && !customerName.trim().isEmpty()) || serviceType != null) {
            transactions = transactionService.search(customerName.trim(), serviceType);
        } else {
            transactions = transactionService.findAll();
        }

        model.addAttribute("transactions", transactions);
        model.addAttribute("customerName", customerName);
        model.addAttribute("selectedServiceType", serviceType);
        model.addAttribute("serviceTypes", ServiceType.values());
        return "transactions/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("transaction", new Transaction());
        model.addAttribute("customers", customerService.findAll());
        model.addAttribute("serviceTypes", ServiceType.values());
        return "transactions/create";
    }

    @PostMapping("/new")
    public String createTransaction(
            @Valid @ModelAttribute("transaction") Transaction transaction,
            BindingResult bindingResult,
            Model model,
            RedirectAttributes redirectAttributes) {

        // Check for unique transaction code
        if (transaction.getTransactionCode() != null && !transaction.getTransactionCode().trim().isEmpty()) {
            if (transactionService.existsByTransactionCode(transaction.getTransactionCode().trim())) {
                bindingResult.rejectValue("transactionCode", "error.transaction", "Mã giao dịch đã tồn tại");
            }
        }

        if (bindingResult.hasErrors()) {
            model.addAttribute("customers", customerService.findAll());
            model.addAttribute("serviceTypes", ServiceType.values());
            return "transactions/create";
        }

        transactionService.save(transaction);
        redirectAttributes.addFlashAttribute("message", "Thêm mới giao dịch thành công!");
        return "redirect:/transactions";
    }

    @GetMapping("/api/{id}")
    @ResponseBody
    public ResponseEntity<TransactionDto> getTransactionDetail(@PathVariable("id") Long id) {
        Transaction transaction = transactionService.findById(id);
        if (transaction == null) {
            return ResponseEntity.notFound().build();
        }
        
        TransactionDto dto = new TransactionDto(
                transaction.getId(),
                transaction.getTransactionCode(),
                transaction.getCustomer().getName(),
                transaction.getCustomer().getPhone(),
                transaction.getCustomer().getEmail(),
                transaction.getServiceType() == ServiceType.DAT ? "Đất" : "Nhà đất",
                transaction.getTransactionDate().toString(),
                transaction.getPrice(),
                transaction.getArea()
        );
        return ResponseEntity.ok(dto);
    }

    @GetMapping("/detail/{id}")
    public String showDetail(@PathVariable("id") Long id, Model model) {
        Transaction transaction = transactionService.findById(id);
        if (transaction == null) {
            return "redirect:/transactions";
        }
        model.addAttribute("transaction", transaction);
        return "transactions/detail";
    }

    @PostMapping("/delete/{id}")
    public String deleteTransaction(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        transactionService.deleteById(id);
        redirectAttributes.addFlashAttribute("message", "Xóa giao dịch thành công!");
        return "redirect:/transactions";
    }

    @Getter
    @Setter
    @AllArgsConstructor
    public static class TransactionDto {
        private Long id;
        private String transactionCode;
        private String customerName;
        private String customerPhone;
        private String customerEmail;
        private String serviceType;
        private String transactionDate;
        private Double price;
        private Double area;
    }
}
