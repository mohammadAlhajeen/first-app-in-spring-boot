/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.erorr1;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.method.annotation.HandlerMethodValidationException;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

/**
 *
 * @author Mohammad
 */
@ControllerAdvice
public class ApiExptionHandeller extends ResponseEntityExceptionHandler {

    //من اول ما يصير خطأله علاقة بلكلاس الموجود بين قوسين  بنادي الميثود
    @ExceptionHandler(ApiBaseException.class)
    //الميثود هاي عبارة عن ResponseEntity بترجع الاستجابة من  الكلاس ErorrD مع الحالة تاعت الhttp
    public ResponseEntity<ErorrD> handel(ApiBaseException ex,/*بترجع الطلب*/ WebRequest r) {
//        System.out.println("i am her1");
//كلاس اعملناها عشان اترجع الرابط الي صار عنده الخطا مع المسيج مع الوقت تاع الخطا
        ErorrD d = new ErorrD(ex.getMessage(), r.getDescription(false));
        //
        return new ResponseEntity<>(d, ex.httpStatus());
    }

  /*  @Override
    protected ResponseEntity<Object> handleHandlerMethodValidationException(
            HandlerMethodValidationException ex, HttpHeaders headers, HttpStatusCode status, WebRequest request) {

        // كائن لحمل الأخطاء الخاصة بالـ Validation
        NotValid notValid = new NotValid();
        notValid.setUri(request.getDescription(true));

        // استخراج الأخطاء وتفاصيلها
        List<String> errors = ex.getAllErrors().stream()
                .map(error -> {
                    // جلب الرسالة الأساسية
                    String errorMessage = error.getDefaultMessage();

                    // استخراج المعاملات إن وجدت
                    Object[] arguments = error.getArguments();
                    if (arguments != null && arguments.length > 0) {
                        errorMessage += " - Arguments: " + Arrays.toString(arguments);
                    }

                    return errorMessage;
                })
                .collect(Collectors.toList());

        // إضافة الأخطاء إلى الكائن NotValid
        errors.forEach(notValid::addErorrs);

        return new ResponseEntity<>(notValid, HttpStatus.BAD_REQUEST);
    }*/
}
