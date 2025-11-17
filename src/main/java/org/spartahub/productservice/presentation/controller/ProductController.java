package org.spartahub.productservice.presentation.controller;

import lombok.extern.slf4j.Slf4j;
import org.spartahub.productservice.infrastructure.security.UserDetailsImpl;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
public class ProductController {

    @GetMapping("test")
    public void test(@AuthenticationPrincipal UserDetailsImpl userDetails) {
      log.info("userDetails: {}", userDetails);
    }
}
