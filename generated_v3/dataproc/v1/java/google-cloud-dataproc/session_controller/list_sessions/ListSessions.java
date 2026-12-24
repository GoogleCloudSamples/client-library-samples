// Copyright 2026 Google LLC
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//     http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package com.google.cloud.dataproc.v1;

// [START dataproc_v1_sessioncontroller_sessions_list]
import com.google.cloud.dataproc.v1.Session;
import com.google.cloud.dataproc.v1.SessionControllerClient;
import com.google.cloud.dataproc.v1.SessionControllerSettings;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class ListSessions {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    listSessions(projectId, locationId);
  }

  public static void listSessions(String projectId, String locationId) throws Exception {
    String endpoint = String.format("%s-dataproc.googleapis.com:443", locationId);
    SessionControllerSettings settings =
        SessionControllerSettings.newBuilder().setEndpoint(endpoint).build();
    try (SessionControllerClient client = SessionControllerClient.create(settings)) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      for (Session session : client.listSessions(parent).iterateAll()) {
        System.out.println("Session: " + session.getName());
      }
    }
  }
}
// [END dataproc_v1_sessioncontroller_sessions_list]