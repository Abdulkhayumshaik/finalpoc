package com.cg.example.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;

import com.cg.example.dto.BusinessDTO;
import com.cg.example.model.AppUser;
import com.cg.example.model.Business;
import com.cg.example.model.Product;
import com.cg.example.repository.BusinessRepository;
import com.cg.example.repository.UserRepository;

@ExtendWith(MockitoExtension.class)
class BusinessServiceTest {


@Mock
    private BusinessRepository businessRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private BusinessService businessService;

    private AppUser uploader;
    private Business business;

    @BeforeEach
    public void setup() {
        MockitoAnnotations.openMocks(this);

        uploader = new AppUser();
        uploader.setId(1L);
        uploader.setUserName("john");
       // uploader.setRole("ADMIN");
        uploader.setPassword("pass");

        Product product = new Product();
        product.setId(101L);
        product.setProductName("Laptop");
        product.setPrice(50000);
        product.setDescription("Gaming laptop");

        business = new Business();
        business.setId(100L);
        business.setName("TechBiz");
        business.setDetails("Electronics");
        business.setAddress("Bangalore");
        business.setUploader(uploader);
        business.setProducts(Arrays.asList(product));

        product.setBusiness(business);
    }

    @Test
    public void testCreateBusiness() {
        when(userRepository.findById(1L)).thenReturn(Optional.of(uploader));
        when(businessRepository.save(any(Business.class))).thenReturn(business);

        BusinessDTO result = businessService.createbusiness(1L, business);

        assertNotNull(result);
        assertEquals("TechBiz", result.getName());
        assertEquals("john", result.getUploader().getUserName());
        verify(businessRepository, times(1)).save(business);
    }

    @Test
    public void testGetBusinessById() {
        when(businessRepository.findById(100L)).thenReturn(Optional.of(business));

        BusinessDTO result = businessService.getBusinessById(100L);

        assertNotNull(result);
        assertEquals("TechBiz", result.getName());
        verify(businessRepository, times(1)).findById(100L);
    }

    @Test
    public void testDeleteBusiness() {
        when(businessRepository.existsById(100L)).thenReturn(true);

        businessService.deleteBusiness(100L);

        verify(businessRepository, times(1)).deleteById(100L);
    }

    @Test
    public void testUpdateBusiness() {
        Business updated = new Business();
        updated.setName("NewName");
        updated.setDetails("Updated Details");
        updated.setAddress("Updated Address");

        when(businessRepository.findById(100L)).thenReturn(Optional.of(business));
        when(businessRepository.save(any(Business.class))).thenReturn(business);

        BusinessDTO result = businessService.updateBusiness(100L, updated);

        assertNotNull(result);
        assertEquals("NewName", result.getName());
        verify(businessRepository, times(1)).save(business);
    }

}
