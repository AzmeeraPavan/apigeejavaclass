package com.miguel.callouts;

import java.util.Base64;
import java.nio.charset.StandardCharsets;

import org.json.JSONObject;
import com.apigee.flow.execution.ExecutionContext;
import com.apigee.flow.execution.ExecutionResult;
import com.apigee.flow.execution.spi.Execution;
import com.apigee.flow.message.MessageContext;

public class ApigeeCallOut implements Execution {

    @Override
    public ExecutionResult execute(MessageContext messageContext, ExecutionContext executionContext) {

        try {
            // 1. Read request body
            // this class is writen by pavan azmeera
            // please dont copy
            String requestBody = (String) messageContext.getVariable("request.content");
            messageContext.setVariable("requestBody", requestBody);

            // 2. Parse JSON
            JSONObject requestJson = new JSONObject(requestBody);

            // 3. Extract Base64 payload
            String encodedPayload = requestJson.getString("payload").trim();
            messageContext.setVariable("encodedPayload", encodedPayload);

            // 4. Decode Base64 (MIME SAFE)
            byte[] decodedBytes = Base64.getMimeDecoder().decode(encodedPayload);
            String decodedPayload = new String(decodedBytes, StandardCharsets.UTF_8);

            // 5. Validate decoded JSON
            new JSONObject(decodedPayload);

            // 6. Store decoded payload
            messageContext.setVariable("decodedPayload", decodedPayload);

            return ExecutionResult.SUCCESS;

        } catch (Exception e) {
            messageContext.setVariable("java.error", e.getMessage());
            messageContext.setVariable("error.status.code", 400);
            return ExecutionResult.ABORT;
        }
    }
}
