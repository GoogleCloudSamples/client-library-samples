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

package com.google.cloud.saasservicemgmt.v1beta1;

// [START saasservicemgmt_v1beta1_saasdeployments_unitoperation_update]
import com.google.cloud.saasplatform.saasservicemgmt.v1beta1.SaasDeploymentsClient;
import com.google.cloud.saasplatform.saasservicemgmt.v1beta1.SaasDeploymentsSettings;
import com.google.cloud.saasplatform.saasservicemgmt.v1beta1.UnitOperation;
import com.google.protobuf.FieldMask;
import java.io.IOException;

public class UpdateUnitOperation {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String unitOperationId = "example-unit-operation-id";
    updateUnitOperation(projectId, locationId, unitOperationId);
  }

  public static void updateUnitOperation(
      String projectId, String locationId, String unitOperationId) throws IOException {
    // Initialize client with Application Default Credentials and HTTP/JSON REST transport
    SaasDeploymentsSettings settings = SaasDeploymentsSettings.newHttpJsonBuilder().build();
    try (SaasDeploymentsClient client = SaasDeploymentsClient.create(settings)) {
      String name =
          String.format(
              "projects/%s/locations/%s/unitOperations/%s",
              projectId, locationId, unitOperationId);
      UnitOperation existing = client.getUnitOperation(name);
      UnitOperation unitOperation =
          UnitOperation.newBuilder()
              .setName(name)
              .setUnit(existing.getUnit())
              .putLabels("env", "staging")
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("labels").build();

      UnitOperation response = client.updateUnitOperation(unitOperation, updateMask);

      System.out.println("Updated unit operation: " + response.getName());
    }
  }
}
// [END saasservicemgmt_v1beta1_saasdeployments_unitoperation_update]