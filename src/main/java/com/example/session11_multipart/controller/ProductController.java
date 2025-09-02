package com.example.session11_multipart.controller;

import com.example.session11_multipart.model.dto.ProductDTO;
import com.example.session11_multipart.model.dto.UserLoginDTO;
import com.example.session11_multipart.model.dto.UserRegisterDTO;
import com.example.session11_multipart.model.entity.Product;
import com.example.session11_multipart.model.entity.User;
import com.example.session11_multipart.model.entity.UserLogin;
import com.example.session11_multipart.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.servlet.http.HttpSession;
import javax.validation.Valid;

@Controller
@RequestMapping("/products")
public class ProductController {
    @Autowired
    private ProductService productService;
    @GetMapping
    public String listProducts(Model model, @RequestParam(name = "searchNameProduct",required = false)
    String searchNameProduct,HttpSession session) {
        String isLogin = checkLogin(session);
        if (isLogin != null)
            return isLogin;

            model.addAttribute("products", productService.findAll(searchNameProduct));
            model.addAttribute("search", searchNameProduct);
            return "/product/listProducts";

    }
    private static String checkLogin(HttpSession session) {
        User userLogin = (User) session.getAttribute("userLogin");
        if(userLogin == null){
            return "redirect: /auth/login";
        }
        return null;
    }
    @GetMapping("/add")
    public String showAddProduct(Model model,HttpSession session){
       String isLogin = checkLogin(session);
       if (isLogin != null)
            return isLogin;
       model.addAttribute("product", new ProductDTO());
       return "/product/addProduct";
    }

    @PostMapping("/add")
    public String addProduct(@Valid @ModelAttribute("product") ProductDTO productDTO,
                                 BindingResult bindingResult,
                             RedirectAttributes redirectAttributes, Model model, HttpSession session){
        String isLogin = checkLogin(session);
        if (isLogin != null)
            return isLogin;
        if (productDTO.getImage() == null || productDTO.getImage().isEmpty()){
            bindingResult.rejectValue("image","error.image.empty","image is empty");
        }
        if (bindingResult.hasErrors()){
            model.addAttribute("product", productDTO);
            return "/product/addProduct";
        }
        Product product = productService.save(productDTO);
        if (product != null){
            redirectAttributes.addFlashAttribute("message","Product added successfully");
            return "redirect:/products";
        }else {
            model.addAttribute("message", "Product added failed");
            model.addAttribute("product", productDTO);
            return "/product/addProduct";
        }
    }
    @GetMapping("/edit/{id}")
    public String showEditProduct(@PathVariable Long id, Model model,HttpSession session){
        String isLogin = checkLogin(session);
        if (isLogin != null)
            return isLogin;
        Product product = productService.findById(id);
        ProductDTO productDTO = productService.convertProductToProductDTO(product);
        model.addAttribute("product", productDTO);
        model.addAttribute("image", productDTO.getImage());
        model.addAttribute("id",id);
        return "/product/editProduct";
    }
    @PostMapping("/edit/{id}")
    public String updateProduct (@PathVariable Long id, @Valid @ModelAttribute("product") ProductDTO productDTO,BindingResult bindingResult,
                                 RedirectAttributes redirectAttributes, Model model){
       Product product = productService.findById(id);
       if (bindingResult.hasErrors()){
           model.addAttribute("product", productDTO);
           model.addAttribute("image", productDTO.getImage());
           model.addAttribute("id",id);
           return "/product/editProduct";
       }
       Product updatedProduct = productService.update(productDTO,id);
       if (updatedProduct != null){
           redirectAttributes.addFlashAttribute("message","Product updated successfully");
           return "redirect:/products";
       }else {
           redirectAttributes.addFlashAttribute("message", "Product updated failed");
           model.addAttribute("product", productDTO);
           return "/product/editProduct";
       }
    }
    @GetMapping("/delete/{id}")
    public String deleteProduct(@PathVariable Long id, HttpSession session, RedirectAttributes redirectAttributes){
        String isLogin = checkLogin(session);
        if (isLogin != null)
            return isLogin;
        boolean rs = productService.deleteById(id);
        if (rs){
            redirectAttributes.addFlashAttribute("message","Product deleted successfully");
        }else {
            redirectAttributes.addFlashAttribute("message", "Product deleted failed");
        }
        return "redirect:/products";

    }
}
