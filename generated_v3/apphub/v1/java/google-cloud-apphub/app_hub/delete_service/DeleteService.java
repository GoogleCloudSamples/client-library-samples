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

package com.google.cloud.apphub.v1;

// [START apphub_v1_apphub_service_delete]
import com.google.cloud.apphub.v1.AppHubClient;
import com.google.cloud.apphub.v1.ServiceName;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class DeleteService {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String applicationId = "example-application_id";
    String serviceId = "example-service_id";
    deleteService(projectId, locationId, applicationId, serviceId);
  }

  public static void deleteService(
      String projectId, String locationId, String applicationId, String serviceId)
      throws Exception {
    try (AppHubClient client = AppHubClient.create()) {
      String name = ServiceName.of(projectId, locationId, applicationId, serviceId).toString();

      // DeleteService is a long-running operation; wait for completion.
      client.deleteServiceAsync(name).get(5, TimeUnit.MINUTES);
      System.out.println("Deleted service: " + name);
    }
  }
}
// [END apphub_v1_apphub_service_delete]