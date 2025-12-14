package com.lwh.springboot.controller;

import com.lwh.springboot.pojo.entity.Insure;
import com.lwh.springboot.pojo.entity.InsureType;
import com.lwh.springboot.service.IInsureService;
import com.lwh.springboot.service.IInsureTypeService;
import com.lwh.springboot.util.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

@Controller
@RequestMapping("/insure")
public class InsureController {
    @Autowired
    private IInsureService insureService;
    @Autowired
    private IInsureTypeService insureTypeService;

    @RequestMapping("/toUpdate")
    public String toUpdate(Integer id, Model model) {
        Insure insure = insureService.selectById(id);
        List<InsureType> list = insureTypeService.selectAll();
        model.addAttribute("insure", insure);
        model.addAttribute("list", list);
        return "/insure/update";
    }

    @RequestMapping("/update")
    public String update(Insure insure) {
        insureService.update(insure);
        return "redirect:/insure/selectByPage";
    }

    @RequestMapping("/toAdd")
    public String toAdd(Model model) {
        List<InsureType> list = insureTypeService.selectAll();
        model.addAttribute("list", list);
        return "/insure/add";
    }

    @RequestMapping("/add")
    public String add(Insure insure) {
        insureService.add(insure);
        return "redirect:/insure/selectByPage";
    }


    // /insure/deleteById?id=23
    @RequestMapping("/deleteById")
    public String deleteById(Integer id) {
        insureService.deleteById(id);
        //redirect:重定向，告诉浏览器发送请求 /insure/selectAll
        //删除完之后，应该查找展示最新的数据
        return "redirect:/insure/selectByPage";
        //return "/insure/selectAll";
    }

    @RequestMapping("/deleteAll")
    public String deleteAll(Integer[] ids) {
        insureService.deleteAll(ids);
        return "redirect:/insure/selectByPage";
    }

    @RequestMapping("/selectByPage")
    public String selectByPage(@RequestParam(defaultValue = "1") Integer pageNo,
                               @RequestParam(defaultValue = "10") Integer pageSize, Model model) {
        System.out.println("InsureController.selectByPage");
        PageInfo pageInfo = insureService.selectByPage(pageNo, pageSize);
        System.out.println("pageInfo:" + pageInfo);
        //把pageInfo数据放到内存里面
        model.addAttribute("pageInfo", pageInfo);
        //转发到blog_list界面展示
        return "/insure/list";
    }

    @RequestMapping("/selectAll")
    public String selectAll(Model model) {
        // soutm
        System.out.println("InsureController.selectAll");
        List<Insure> list = insureService.selectAll();

        //把list数据放到内存里面
        model.addAttribute("list", list);
        //转发到blog_list界面展示
        return "/insure/list";
    }

    // @ResponseBody 返回json格式数据
    // json集合表示: [{'id':1,'name':'zhansgan'},{}]
    // json对象: {'id':1,'name':'zhansgan'}
    // http://localhost:8080/insure/selectAll
    @RequestMapping("/selectAll1")
    @ResponseBody
    public List<Insure> selectAll1() {
        // soutm
        System.out.println("InsureController.selectAll");
        List<Insure> list = insureService.selectAll();

        return list;
    }
}