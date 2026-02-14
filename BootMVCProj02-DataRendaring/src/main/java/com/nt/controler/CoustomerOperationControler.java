package com.nt.controler;

import java.io.PrintWriter;
import java.util.Date;
import java.util.Map;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import com.nt.BootMvcProj02DataRendaring;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletContext;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@Controller
public class CoustomerOperationControler {

    private final BootMvcProj02DataRendaring bootMvcProj02DataRendaring;

    CoustomerOperationControler(BootMvcProj02DataRendaring bootMvcProj02DataRendaring) {
        this.bootMvcProj02DataRendaring = bootMvcProj02DataRendaring;
    }
	
	/*@RequestMapping("/home")
	public String showHomePage(BindingAwareModelMap map) {
		System.out.println("CoustomerOperationControler.showHomePage()");
		//add data to shared memory as model attribute 
		map.addAttribute("sysDate",new Date());
		map.addAttribute("age",new Random().nextInt(40));
		// return LVN(logical view name)
		return "test1";*/
	
	
	
	
	/*@RequestMapping("/home")
	public String showHomePage(Map<String,Object>map) {
		System.out.println("CoustomerOperationControler.showHomePage()::(shated memory class name)"+map.getClass());
		//add data to shared memory as model attribute 
		map.put("sysDate",new Date());
		map.put("age",new Random().nextInt(40));
		// return LVN(logical view name)
				return "test1";*/
	
	
	
	
	/*@RequestMapping("/home")
	public String showHomePage(Modal modal) {
		System.out.println("CoustomerOperationControler.showHomePage()::(shated memory class name)"+modal.getClass());
		//add data to shared memory as model attribute 
		modal.addAtribute("sysDate",new Date());
		modal.addAttribute("age",new Random().nextInt(40));
		// return LVN(logical view name)
				return "test1";*/
	
	
	
	
	/*@RequestMapping("/home")
	public String showHomePage(ModelMap map) {
		System.out.println("CoustomerOperationControler.showHomePage()::(shated memory class name)"+map.getClass());
		//add data to shared memory as model attribute 
		map.put("sysDate",new Date());
		map.put("age",new Random().nextInt(40));
		// return LVN(logical view name)
				return "test1";*/
				
				

				/*@RequestMapping("/home")
				public Void showHomePage(ModalMap map) {
					System.out.println("CoustomerOperationControler.showHomePage()::(shated memory class name)"+map.getClass());
					//add data to shared memory as model attribute 
					map.put("sysDate",new Date());
					map.put("age",new Random().nextInt(40));
					// return LVN(logical view name)
							return "test1";*/
	
	
	/*@RequestMapping("/home")
	public String showHomePage(ModelMap map) {
		System.out.println("CoustomerOperationControler.showHomePage()::(shated memory class name)"+map.getClass());
		//add data to shared memory as model attribute 
		map.put("sysDate",new Date());
		map.put("age",new Random().nextInt(40));
		// return LVN(logical view name)
				return null;*/
	
	
	
	/*@RequestMapping("/home")
	public Map<String,Object> showHomePage() {
		System.out.println("CoustomerOperationControler.showHomePage()::(shated memory class name)");
		//create the shared memory manually
		Map<String,Object> map=new HashMap<String,Object>();
		//add data to shared memory as model attribute 
		map.put("sysDate",new Date());
		map.put("age",new Random().nextInt(40));
		// return LVN(logical view name)
				return map;*/
	
	
	/*@RequestMapping("/home")
	public Model showHomePage() {
		System.out.println("CoustomerOperationControler.showHomePage()::(shated memory class name)");
		//create the shared memory manually
		Model modal=new BindingAwareModelMap();
		//add data to shared memory as model attribute 
		modal.addAttribute("sysDate",new Date());
		modal.addAttribute("age",new Random().nextInt(40));
		// return LVN(logical view name)
				return modal;*/
				
				
				/*@RequestMapping("/home")
				public ModelAndView showHomePage() {
					System.out.println("CoustomerOperationControler.showHomePage()::(shated memory class name)");
					//create the shared memory manually
					ModelAndView mav=new ModelAndView();
					//add data to shared memory as model attribute 
					mav.addObject("sysDate",new Date());
					mav.addObject("age",new Random().nextInt(40));
					// return LVN(logical view name)to mav
					mav.setViewName("test1");
							return mav;	*/
    //this is the best signature
  @RequestMapping("/home")
	public String showHomePage(Map<String,Object>map) {
		System.out.println("CoustomerOperationControler.showHomePage()::(shated memory class name)"+map.getClass());
		//add data to shared memory as model attribute 
		map.put("sysDate",new Date());
		map.put("age",new Random().nextInt(40));
		// return LVN(logical view name)
				//return "forward:report?sno=101&sname=rani";
		          return "redirect:report?sno=101&sname=rani";
	
	}
    @RequestMapping("/report")
    public String showReport() {
    	System.out.println("CoustomerOperationControler.showReport()");
    	//return LVN
    	return"show_report";
    	
    	/*@Autowired
    	private ServletContext sc;
    	@Autowired
    	private ServletConfig cg;
    	@RequestMapping("/home")
    	public String showHomePage(Map<String,Object>map,HttpServletRequest req,HttpServletResponse res,HttpSession sec) {
    		
    		System.out.println("CoustomerOperationControler.showHomePage()::(shated memory class name)"+map.getClass());
    		System.out.println("req obj class name::"+req.getClass()+"..."+"res obj class name::"+res.getClass());
    		System.out.println("sessions obj id::"+sec.getClass());
    		System.out.println("web application name::"+sc.getContextPath()+"....servlet logical name"+cg.getServletName());
    		
    		//add data to shared memory as model attribute 
    		map.put("sysDate",new Date());
    		map.put("age",new Random().nextInt(40));
    		// return LVN(logical view name)
    				
    		          return "test1";*/
   
   /* @Autowired
	private ServletContext sc;
	@Autowired
	private ServletConfig cg;
	@RequestMapping("/home")
	public void showHomePage(HttpServletResponse res) throws Exception{
		//get print writer object
		res.addHeader("contemt-deposition", "atachement;filename=abc.html");
		PrintWriter pw=res.getWriter();
		res.setContentType("text/html");
		pw.println("<b>hellow,how are you </b>");*/
		         

    }

}

