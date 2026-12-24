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

package com.google.cloud.monitoring.v3;

// [START monitoring_v3_servicemonitoringservice_servicelevelobjective_update]
import com.google.cloud.monitoring.v3.ServiceMonitoringServiceClient;
import com.google.monitoring.v3.ServiceLevelObjective;
import com.google.monitoring.v3.ServiceLevelObjectiveName;
import com.google.monitoring.v3.UpdateServiceLevelObjectiveRequest;
import com.google.protobuf.FieldMask;
import java.io.IOException;

public class UpdateServiceLevelObjective {

  public static void main(String[] args) throws Exception {
    // Replace these variables before running the sample.
    String projectId = "example-project_id";
    String serviceId = "example-service_id";
    String serviceLevelObjectiveId = "example-service_level_objective_id";
    updateServiceLevelObjective(projectId, serviceId, serviceLevelObjectiveId);
  }

  public static void updateServiceLevelObjective(
      String projectId, String serviceId, String serviceLevelObjectiveId) throws Exception {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (ServiceMonitoringServiceClient client = ServiceMonitoringServiceClient.create()) {
      ServiceLevelObjective serviceLevelObjective =
          ServiceLevelObjective.newBuilder()
              .setName(
                  ServiceLevelObjectiveName.of(projectId, serviceId, serviceLevelObjectiveId)
                      .toString())
              .setDisplayName("Updated SLO Display Name")
              .build();

      FieldMask updateMask = FieldMask.newBuilder().addPaths("display_name").build();

      UpdateServiceLevelObjectiveRequest request =
          UpdateServiceLevelObjectiveRequest.newBuilder()
              .setServiceLevelObjective(serviceLevelObjective)
              .setUpdateMask(updateMask)
              .build();

      ServiceLevelObjective response = client.updateServiceLevelObjective(request);
      System.out.println("Updated Service Level Objective: " + response.getName());
      System.out.println("Display Name: " + response.getDisplayName());
    }
  }
}
// [END monitoring_v3_servicemonitoringservice_servicelevelobjective_update]