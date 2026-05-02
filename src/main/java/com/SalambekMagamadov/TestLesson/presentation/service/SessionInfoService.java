package com.SalambekMagamadov.TestLesson.presentation.service;

import com.SalambekMagamadov.TestLesson.domain.model.IMenuItem;
import com.SalambekMagamadov.TestLesson.domain.model.IUser;
import com.SalambekMagamadov.TestLesson.domain.model.User;
import com.SalambekMagamadov.TestLesson.presentation.service.dto.OrderDto;
import com.SalambekMagamadov.TestLesson.presentation.service.dto.UserDto;
import lombok.Data;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import jakarta.validation.Valid;
import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.stereotype.Service;
import org.springframework.web.context.WebApplicationContext;
import org.springframework.web.context.annotation.SessionScope;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
@SessionScope
@Data
public class SessionInfoService {
    private String username;
    private String phone;
    private String password;
    private String address;
    private String email;
    private String telegram;
    //    @Size(min=1, message = "Please, select at least 1 item to place an order.")
    private List<IMenuItem> cart = new ArrayList<>();

    public BigDecimal getTotalPrice(){
        return cart.stream().map(IMenuItem::getPrice).reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public IUser getUser() {
        User user=new User();
        user.setName(username);
        user.setTelegram(telegram);
        user.setAddress(address);
        user.setPhone(phone);
        user.setEmail(email);
        return (IUser) user;
    }

    public void setUserFields(UserDto userDto) {
        this.username=userDto.getName();
        this.password=userDto.getPassword();
        this.address=userDto.getAddress();
        this.phone=userDto.getPhone();
        this.email=userDto.getEmail();
        this.telegram=userDto.getTelegram();
    }

    public void setInfoFromOrderDto(OrderDto orderDto) {
        username=orderDto.getUsername();
        phone=orderDto.getPhone();
        address=orderDto.getAddress();
    }
}