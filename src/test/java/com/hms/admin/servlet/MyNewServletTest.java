package com.hms.admin.servlet;

.hms.admin.servlet;

import com.hms.admin.model.Log;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.never;

@ExtendWith(MockitoExtension.class)
public class MyNewServletTest {

    @Mock
    private HttpServletRequest request;

    @Mock
    private HttpServletResponse response;

    @InjectMocks
    private MyNewServlet servlet;

    @BeforeEach
    public void setup() {
        when(request.getContextPath()).thenReturn("/context/path");
    }

    @Test
    public void testDoGet() throws ServletException, IOException {
        servlet.doGet(request, response);
        verify(response.getWriter()).append("Served at: /context/path");
    }

    @Test
    public void testDoGetNullRequest() throws ServletException {
        assertThrows(NullPointerException.class, () -> servlet.doGet(null, response));
    }

    @Test
    public void testDoPost() throws ServletException, IOException {
        servlet.doPost(request, response);
        verify(response.getWriter()).append("Served at: /context/path");
    }

    @Test
    public void testDoPostNullRequest() throws ServletException {
        assertThrows(NullPointerException.class, () -> servlet.doPost(null, response));
    }

    @Test
    public void testDoPostNullResponse() throws ServletException {
        assertThrows(NullPointerException.class, () -> servlet.doPost(request, null));
    }
}