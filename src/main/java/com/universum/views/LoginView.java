package com.universum.views;

import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.login.LoginForm;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.router.RouterLink;

@Route("Login")
@PageTitle("Hyrje | Dyqani Online")
public class LoginView extends VerticalLayout {

    public LoginView() {
        setSizeFull();

        setAlignItems(FlexComponent.Alignment.CENTER);
        setJustifyContentMode(FlexComponent.JustifyContentMode.CENTER);

        LoginForm loginForm = new LoginForm();

        // Kur shtypet "Log in"
        loginForm.addLoginListener(e -> {
            String username = e.getUsername();
            String password = e.getPassword();

            Notification.show("Po provohet hyrja për: " + username);
        });

        add(
                new H1("Dyqani Online"),
                loginForm,
                new RouterLink("Nuk ke llogari? Regjistrohu", SignUpView.class)
        );
    }
}
