package com.universum.views;

import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.login.LoginForm;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

add(new H1("Dyqani Online"), loginForm, new RouterLink("Nuk ke llogari? Regjistrohu", SignUpView.class));

@Route("Login")
@PageTitle("Hyrje | Dyqani Online")
public class LoginView extens VerticalLayout{

    public LoginView(){
        setsSizeFull();
        setAlignItems(FlexComponent.Aligment.Center);
        setJustifyContent.Mode(FlexComponent.JustifyContentMode.Center);

        LoginForm loginForm = new LoginForm();

        //Kur shtypet "log in" (prove; me vone e lidhim me user/service/spring security)
        loginForm.addLoginListener( e -> {
            String username = e.getUsername();
            String password = e.getPassword();
            Notification.show("Po provohet hyerja për: " + username);
        });

        add(new H1("Dyqani Online"), loginForm)
    }
}