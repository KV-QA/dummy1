package testng;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

import org.testng.IAnnotationTransformer;
import org.testng.ITestClass;
import org.testng.annotations.ITestAnnotation;

public class IanotationTransform implements IAnnotationTransformer{
	
	public void transform(ITestAnnotation annotation,Class testcls,Constructor cons,Method trans) {
		annotation.setRetryAnalyzer(Iretryanalyzermain.class);
	}
	}
	


