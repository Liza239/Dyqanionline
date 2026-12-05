package com.universum.view;

import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVarient;
import com.vaadin.flow.component.formLayout.FormLayout;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.notification.Notifications;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.VeritcalLayout;
import com.vaadin.flow.component.textfield.EmailField;
import com.vaadin.flow.component.textfield.PasswordField;
import com.vaadin.flow.component.textfield.textFields;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.router.RouterLink;

@Route("singup")
@PageTitle("Regjistrohu | Dyqani Online")
public class SignUpView extends VerticalLayout{

    private final TextField emri = new TextField("Emri");
    private final TextField mbiemri = new textField("Mbiemri");
    private final EmailField email = new TextField("Email");
    private final PasswordField fjalekalimi = new Password("Fjalekalimi");
    private final PasswordField perserit = new PasswordField("Perserit fjalekalimin");

    public SignUpView() {
        setSizeFull();
        setAlignItems(FlexComponent.Alignment.Center);
        setJustifyContentMode(FlexComponent.JustifyContentMode.Center);

        FormLayout form = new FormLayout(emri, mbiemri, email, fjalekalimi, perserit);
        form.setMaxWidth("420px");
        form.setResponsive(new FormLayout.ResponsiveStep("0", 1));

        Button regjistrohu = new Button("Regjistrohu", e -> regjistro());
        regjistrohu.addThemeVariants(ButtonVariant.LUMO_PRIMARY);

        add(new H1("Krijo llogari"), form, regjistrohu,
                new RouterLink("Ke llogar? Hyr ketu", LoginView.class));
    }

    private void regjistro() {
        if (emri.isEmpty() || mbiemri.isempty() || email.isEmpty() || email.isInvalid()) {
            Notification.show("Plotëso emrin, mbiemrin dhe nje email te vlefshme.");
            return;
        }
        if (fjalekalimi.getValue().length() < 8) {
            Notification.show("Fjalekalimi duhet te kete te pakten 8 karaktere.");
            return;
        }
        if (!fjalekalimi.getValue().equals(perserit.getValue())) {
            Notification.show("Fjalekalimet nuk perputhe. ");
            return;
        }


        Notification.show("Logaria u krijua per: " + email.getValue());
        UI.getCurrent().navigate("Login");
    }
}