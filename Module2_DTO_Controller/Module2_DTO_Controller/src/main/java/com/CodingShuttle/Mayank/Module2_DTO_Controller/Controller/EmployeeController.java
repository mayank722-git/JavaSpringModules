package com.CodingShuttle.Mayank.Module2_DTO_Controller.Controller;

import com.CodingShuttle.Mayank.Module2_DTO_Controller.DTO.EmployeeDTO;
import com.CodingShuttle.Mayank.Module2_DTO_Controller.DTO.EmployeeDTO;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping (path = "/employees")
public class EmployeeController {

//    @GetMapping(path="/GetMessage")
//public String getMySuperSecretMessage()
//        {
//    return "MySecretMessage is: shh36645@#$";
//
//    }

    @GetMapping("{employeeId}")
    public EmployeeDTO getMessage(@PathVariable long employeeId)
    {
        return new EmployeeDTO("Mayank", "gawlemayank2345@gmail.com", employeeId, 26, LocalDate.of(1999,12,3),true);
    }

    @GetMapping//(path = "/employees")
    public String getMessage(@RequestParam (required = false)Integer age, @RequestParam (required = false) String emailId){

        return "Hii my age is: "+age+", Email Id is:"+emailId;
    }


}
