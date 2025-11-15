/*
 * Dumbster - a dummy SMTP server
 * Copyright 2004 Jason Paul Kitchen
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.dumbster.smtp;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * @author JeremyH
 */
public class BindProblemTest {

  private SimpleSmtpServer server;

  @BeforeEach
  protected void setUp() throws Exception {
    server = SimpleSmtpServer.start();
  }

  @AfterEach
  protected void tearDown() throws Exception {
    server.stop();
  }

  @Test
  public void test1() {
    assertTrue(true);
  }

  @Test
  public void test2() {
    assertTrue(true);
  }

  @Test
  public void test3() {
    assertTrue(true);
  }

  @Test
  public void test4() {
    assertTrue(true);
  }

  @Test
  public void test5() {
    assertTrue(true);
  }
}

