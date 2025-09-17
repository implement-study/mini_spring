package tech.insight.spring.sub;

import tech.insight.spring.Autowired;
import tech.insight.spring.BeanPostProcessor;
import tech.insight.spring.Component;
import tech.insight.spring.PostConstruct;

import java.util.List;

/**
 * @author gongxuanzhangmelt@gmail.com
 **/
@Component(name = "mydog")
public class Dog {


    @Autowired
    Cat cat;

    @Autowired
    List<BeanPostProcessor> processors;

    @PostConstruct
    public void init() {
        System.out.println("Dog 创建完成了 里面有一只猫" + cat);
        System.out.println("Dog 创建完成了 里面有" + processors.size() + "个BeanPostProcessor");
    }
}
