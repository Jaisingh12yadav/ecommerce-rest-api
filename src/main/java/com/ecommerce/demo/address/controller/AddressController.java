
package com.ecommerce.demo.address.controller;

import com.ecommerce.demo.address.entity.Address;
import com.ecommerce.demo.address.service.AddressService;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/addresses")
public class AddressController {

    private final AddressService addressService;

    public AddressController(AddressService addressService) {
        this.addressService = addressService;
    }

    // Add Address
    @PostMapping
    public ResponseEntity<Address> addAddress(
            @RequestBody Address address,
            Authentication authentication) {

        String email = authentication.getName();

        return ResponseEntity.ok(
                addressService.addAddress(email, address)
        );
    }

    // Get My Addresses
    @GetMapping
    public ResponseEntity<List<Address>> getMyAddresses(
            Authentication authentication) {

        String email = authentication.getName();

        return ResponseEntity.ok(
                addressService.getMyAddresses(email)
        );
    }

    // Update Address
    @PutMapping("/{addressId}")
    public ResponseEntity<Address> updateAddress(
            @PathVariable Long addressId,
            @RequestBody Address address,
            Authentication authentication) {

        String email = authentication.getName();

        return ResponseEntity.ok(
                addressService.updateAddress(addressId, email, address)
        );
    }

    // Delete Address
    @DeleteMapping("/{addressId}")
    public ResponseEntity<String> deleteAddress(
            @PathVariable Long addressId,
            Authentication authentication) {

        String email = authentication.getName();

        addressService.deleteAddress(addressId, email);

        return ResponseEntity.ok("Address deleted successfully");
    }
}
