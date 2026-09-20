package com.myportfolio.hospitalreservation.vaccine.admin.controller;

import com.myportfolio.hospitalreservation.vaccine.admin.service.VaccineAdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/vaccines")
@RequiredArgsConstructor
public class VaccineAdminController {

    private final VaccineAdminService vaccineAdminService;


    // 백신 접종 완료
    @PatchMapping("/{reservationId}/complete")
    public void complete(
            @PathVariable Long reservationId
    ) {
        vaccineAdminService.complete(reservationId);
    }

    // 관리자가 직접 노쇼 처리할 경우
    @PatchMapping("/{reservationId}/no-show")
    public void noShow(
            @PathVariable Long reservationId
    ) {
        vaccineAdminService.noShow(reservationId);
    }
}