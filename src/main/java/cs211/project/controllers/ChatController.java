package cs211.project.controllers;

import cs211.project.component.FXController;
import cs211.project.models.User;
public class ChatController extends FXController {
    @Override
    public void initialize() {
        super.initialize();
        
        User user = new User();
        user.setUsername("gibb");
        user.setFirstName("Thanachote");
        System.out.println(user.getFirstName());
        
        
    }
}
