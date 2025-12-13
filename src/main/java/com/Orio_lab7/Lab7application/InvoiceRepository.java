package com.Orio_lab7.Lab7application;

import com.Orio_lab7.Lab7application.Invoice;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface InvoiceRepository extends JpaRepository<Invoice, Long> {
}
