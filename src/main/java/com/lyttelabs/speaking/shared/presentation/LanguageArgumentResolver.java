package com.lyttelabs.speaking.shared.presentation;

import com.lyttelabs.speaking.shared.domain.Language;
import org.springframework.core.MethodParameter;
import org.springframework.web.bind.support.WebDataBinderFactory;
import org.springframework.web.context.request.NativeWebRequest;
import org.springframework.web.method.support.HandlerMethodArgumentResolver;
import org.springframework.web.method.support.ModelAndViewContainer;

/** Lets controllers declare a {@link Language} parameter, resolved from the {@code Accept-Language} header. */
public class LanguageArgumentResolver implements HandlerMethodArgumentResolver {

    public static final String HEADER = "Accept-Language";

    @Override
    public boolean supportsParameter(MethodParameter parameter) {
        return Language.class.equals(parameter.getParameterType());
    }

    @Override
    public Object resolveArgument(MethodParameter parameter, ModelAndViewContainer mavContainer,
                                  NativeWebRequest webRequest, WebDataBinderFactory binderFactory) {
        return Language.fromAcceptLanguage(webRequest.getHeader(HEADER));
    }
}
