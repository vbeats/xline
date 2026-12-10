package com.csf.xline.app.http;

import com.csf.xline.http.HttpNode;
import com.csf.xline.http.handler.HttpDataHandler;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class TestHttpHandler implements HttpDataHandler {
    @Override
    public void init(HttpNode node) throws Exception {

    }

    @Override
    public void rec(HttpNode node, Object data) throws Exception {
        log.info("api rec: {}", data);
    }

    @Override
    public void destroy(HttpNode node) throws Exception {

    }
}
