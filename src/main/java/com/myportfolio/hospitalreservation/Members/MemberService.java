package com.myportfolio.hospitalreservation.Members;

import com.myportfolio.hospitalreservation.JwtUtil;
import com.myportfolio.hospitalreservation.Members.DTO.LoginRequestDTO;
import com.myportfolio.hospitalreservation.Members.DTO.LoginResponseDTO;
import com.myportfolio.hospitalreservation.Members.DTO.MyPageViewDTO;
import com.myportfolio.hospitalreservation.Members.DTO.RegisterRequestDTO;
import com.myportfolio.hospitalreservation.Members.exceptions.DuplicateUsernameException;
import com.myportfolio.hospitalreservation.Members.exceptions.PasswordMismatchException;
import com.myportfolio.hospitalreservation.Reservations.DTO.MyPageReservationDTO;
import com.myportfolio.hospitalreservation.Reservations.ReservationService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class MemberService {

    private final MemberRepository memberRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;



    @Transactional
    public void createMember(RegisterRequestDTO registerRequestDTO){

        if (memberRepository.existsByUsername(registerRequestDTO.getUsername())) {
            throw new DuplicateUsernameException(); //unique걸꺼라서 어차피 인덱스존재
        }

        if (!registerRequestDTO.getPassword().equals(registerRequestDTO.getPasswordConfirm())) {
            throw new PasswordMismatchException();
        }


        var createdMember= new Members();
        createdMember.setUsername(registerRequestDTO.getUsername());
        createdMember.setPassword(passwordEncoder.encode(registerRequestDTO.getPassword()));
        createdMember.setName(registerRequestDTO.getName());
        createdMember.setPhone(registerRequestDTO.getPhone());
        createdMember.setRole(Roles.USER);
        try {
            memberRepository.saveAndFlush(createdMember);
        } catch (DataIntegrityViolationException e) {
            throw new DuplicateUsernameException();
        }
    }

    public ResponseEntity<LoginResponseDTO> login(
            LoginRequestDTO loginRequestDTO,
            HttpServletResponse response
    ) {
        try {
            var authToken = new UsernamePasswordAuthenticationToken(
                    loginRequestDTO.getUsername(),
                    loginRequestDTO.getPassword()
            );

            var auth = authenticationManager.authenticate(authToken);

            SecurityContextHolder.getContext().setAuthentication(auth);

            var jwt = JwtUtil.createToken(auth);

            var cookie = new Cookie("jwt", jwt);
            cookie.setMaxAge(10000);
            cookie.setHttpOnly(true);
            cookie.setPath("/");
            response.addCookie(cookie);

            return ResponseEntity.ok(
                    new LoginResponseDTO("로그인 성공", jwt)
            );

        } catch (BadCredentialsException e) {
            return ResponseEntity.status(401).body(
                    new LoginResponseDTO("아이디 또는 비밀번호가 틀렸습니다.", null)
            );
        }
    }



}
