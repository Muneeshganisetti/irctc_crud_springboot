package com.muneesh.lamda;


import com.amazonaws.serverless.proxy.model.AwsProxyRequest;
import com.amazonaws.serverless.proxy.model.AwsProxyResponse;
import com.amazonaws.serverless.proxy.spring.SpringBootLambdaContainerHandler;
import com.amazonaws.services.lambda.runtime.Context;
import com.amazonaws.services.lambda.runtime.RequestStreamHandler;
import com.muneesh.IrctcDemoApplication;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class StreamLamdaHandler implements RequestStreamHandler {
    private static SpringBootLambdaContainerHandler<AwsProxyRequest, AwsProxyResponse> handler;

    //basically lamda works like when the request comes to the lamda it trigger and execute the code and return the response to client
    //so here we are using the springboot lambda container handler to handle the request and response and we are passing the IrctcDemoApplication class to the handler to initialize the springboot application
    //when the continous request comes to the lamda it will start once because static is there.
    static {
        try {
            handler = SpringBootLambdaContainerHandler.getAwsProxyHandler(IrctcDemoApplication.class);
        } catch (Exception e) {
            throw new RuntimeException("Could not initialize Spring Boot application", e);
        }
    }

    @Override
    public void handleRequest(InputStream inputStream, OutputStream outputStream, Context context) throws IOException {
        handler.proxyStream(inputStream, outputStream, context);
    }
}
