
package com.ecommerce.demo.address.service;

import com.ecommerce.demo.address.entity.Address;
import com.ecommerce.demo.address.repository.AddressRepository;
import com.ecommerce.demo.user.entity.User;
import com.ecommerce.demo.user.repository.UserRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AddressService {

    private final AddressRepository addressRepository;
    private final UserRepository userRepository;

    public AddressService(
            AddressRepository addressRepository,
            UserRepository userRepository) {

        this.addressRepository = addressRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public Address addAddress(String email, Address address) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        address.setUser(user);

        return addressRepository.save(address);
    }

    @Transactional(readOnly = true)
    public List<Address> getMyAddresses(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return addressRepository.findByUser_Id(user.getId());
    }

    @Transactional
    public Address updateAddress(Long addressId, String email, Address updatedAddress) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Address address = addressRepository
                .findByIdAndUser_Id(addressId, user.getId())
                .orElseThrow(() -> new RuntimeException("Address not found"));

        address.setFullName(updatedAddress.getFullName());
        address.setPhone(updatedAddress.getPhone());
        address.setHouseNumber(updatedAddress.getHouseNumber());
        address.setStreet(updatedAddress.getStreet());
        address.setCity(updatedAddress.getCity());
        address.setState(updatedAddress.getState());
        address.setPostalCode(updatedAddress.getPostalCode());
        address.setAddressType(updatedAddress.getAddressType());

        return addressRepository.save(address);
    }

    @Transactional
    public void deleteAddress(Long addressId, String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Address address = addressRepository
                .findByIdAndUser_Id(addressId, user.getId())
                .orElseThrow(() -> new RuntimeException("Address not found"));

        addressRepository.delete(address);
    }
}
