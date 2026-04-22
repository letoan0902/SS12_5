package org.example.ss12_5.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.ss12_5.components.MedicalApplicationConfig;
import org.example.ss12_5.dtos.DoctorForm;
import org.example.ss12_5.services.DoctorService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.StringUtils;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping
@RequiredArgsConstructor
public class DoctorController {
    private final DoctorService doctorService;
    private final MedicalApplicationConfig applicationConfig;

    @GetMapping({"", "/", "/doctors"})
    public String showDoctorList(
            @RequestParam(name = "phone", required = false) String phone,
            Model model
    ) {
        model.addAttribute("doctors", doctorService.findDoctors(phone));
        model.addAttribute("phone", phone == null ? "" : phone);
        model.addAttribute("hasFilter", StringUtils.hasText(phone));
        model.addAttribute("configInfo", applicationConfig);
        return "doctor-list";
    }

    @GetMapping("/doctors/new")
    public String showCreateForm(Model model) {
        populateFormModel(model, new DoctorForm(), false, null);
        return "doctor-form";
    }

    @PostMapping("/doctors")
    public String createDoctor(
            @Valid @ModelAttribute("doctorForm") DoctorForm doctorForm,
            BindingResult bindingResult,
            Model model,
            RedirectAttributes redirectAttributes
    ) {
        validateBusinessRules(doctorForm, bindingResult, null);
        if (bindingResult.hasErrors()) {
            populateFormModel(model, doctorForm, false, null);
            return "doctor-form";
        }

        doctorService.addDoctor(doctorForm);
        redirectAttributes.addFlashAttribute("successMessage", "Da them moi bac si thanh cong.");
        return "redirect:/";
    }

    @GetMapping("/doctors/edit/{doctorCode}")
    public String showEditForm(
            @PathVariable String doctorCode,
            Model model,
            RedirectAttributes redirectAttributes
    ) {
        try {
            populateFormModel(model, doctorService.getDoctorFormByCode(doctorCode), true, doctorCode);
            return "doctor-form";
        } catch (IllegalArgumentException exception) {
            redirectAttributes.addFlashAttribute("errorMessage", exception.getMessage());
            return "redirect:/";
        }
    }

    @PostMapping("/doctors/edit/{doctorCode}")
    public String updateDoctor(
            @PathVariable String doctorCode,
            @Valid @ModelAttribute("doctorForm") DoctorForm doctorForm,
            BindingResult bindingResult,
            Model model,
            RedirectAttributes redirectAttributes
    ) {
        validateBusinessRules(doctorForm, bindingResult, doctorCode);
        if (bindingResult.hasErrors()) {
            populateFormModel(model, doctorForm, true, doctorCode);
            return "doctor-form";
        }

        try {
            doctorService.updateDoctor(doctorCode, doctorForm);
            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "Da cap nhat thong tin bac si " + doctorForm.getDoctorCode() + "."
            );
        } catch (IllegalArgumentException exception) {
            redirectAttributes.addFlashAttribute("errorMessage", exception.getMessage());
        }
        return "redirect:/";
    }

    private void validateBusinessRules(
            DoctorForm doctorForm,
            BindingResult bindingResult,
            String currentDoctorCode
    ) {
        if (!bindingResult.hasFieldErrors("doctorCode")
                && doctorService.isDoctorCodeDuplicated(doctorForm.getDoctorCode(), currentDoctorCode)) {
            bindingResult.rejectValue("doctorCode", "doctorCode.duplicate", "Ma bac si da ton tai");
        }

        if (!bindingResult.hasFieldErrors("phoneNumber")
                && doctorService.isPhoneNumberDuplicated(doctorForm.getPhoneNumber(), currentDoctorCode)) {
            bindingResult.rejectValue("phoneNumber", "phoneNumber.duplicate", "So dien thoai da ton tai");
        }
    }

    private void populateFormModel(
            Model model,
            DoctorForm doctorForm,
            boolean editMode,
            String currentDoctorCode
    ) {
        if (!StringUtils.hasText(doctorForm.getAvatarPath())) {
            doctorForm.setAvatarPath(doctorService.getAvailableAvatarPaths().get(0));
        }
        model.addAttribute("doctorForm", doctorForm);
        model.addAttribute("availableAvatars", doctorService.getAvailableAvatarPaths());
        model.addAttribute("editMode", editMode);
        model.addAttribute("currentDoctorCode", currentDoctorCode);
        model.addAttribute("configInfo", applicationConfig);
    }
}
