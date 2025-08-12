package chatapp.chatapp;

import chatapp.chatapp.model.ChatMessage;

import chatapp.chatapp.model.user;
import chatapp.chatapp.service.user_service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class chatcontroller
{
    @Autowired
    private user_service userservice;

    @MessageMapping("/sendMessage")
    @SendTo("/topic/messages")
    public ChatMessage Sendmessage(ChatMessage message)
    {
        return message;
    }

    @GetMapping("/chatroom")
    public String Chat()
    {
        return "chat";
    }
    @GetMapping("/")
    public  String login()
    {
        return "login";
    }

    @GetMapping("/registration")
    public String registration()
    {
        return "registration";
    }

    @PostMapping("/submit_registration")
    public String Saveregistration(user user, Model model, RedirectAttributes redirectAttributes)
    {


            boolean status = userservice.saveuser(user);
            if(status)
            {
                model.addAttribute("successMsg","Registered sucessfully");
            }
            else {
                model.addAttribute("failMsg","use another email");
            }

            return "login";

    }

    @PostMapping ("/logined")
    public String logedIn(user user ,Model model)
    {
        user validuser= userservice.logininuser(user.getUserEmail(),user.getPassword());
        if(validuser !=null )
        {
            return "chat";
        }
        else
        {
            model.addAttribute("errorMsg","Email and password not match ");
            return "login";
        }
    }



}
