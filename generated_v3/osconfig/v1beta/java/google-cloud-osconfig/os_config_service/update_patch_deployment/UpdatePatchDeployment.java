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

package com.google.cloud.osconfig.v1beta;

// [START osconfig_v1beta_osconfigservice_patchdeployment_update]
import com.google.cloud.osconfig.v1beta.OsConfigServiceClient;
import com.google.cloud.osconfig.v1beta.PatchDeploymentName;
import com.google.cloud.osconfig.v1beta.PatchDeployments.OneTimeSchedule;
import com.google.cloud.osconfig.v1beta.PatchDeployments.PatchDeployment;
import com.google.cloud.osconfig.v1beta.PatchJobs.PatchInstanceFilter;
import com.google.protobuf.FieldMask;
import com.google.protobuf.Timestamp;
import java.io.IOException;

public class UpdatePatchDeployment {

  public static void main(String[] args) throws IOException {
    if (args.length < 1 || args[0].isEmpty()) {
      throw new IllegalArgumentException("Missing required project ID argument.");
    }
    updatePatchDeployment(args[0]);
  }

  /** Updates an existing OS Config patch deployment description. */
  public static void updatePatchDeployment(String projectId) throws IOException {
    // Initialize client that sends requests. Create the client once and reuse it for multiple requests.
    try (OsConfigServiceClient client = OsConfigServiceClient.create()) {
      String patchDeploymentId = "example-patch-deployment-id";
      String patchDeploymentName =
          PatchDeploymentName.of(projectId, patchDeploymentId).toString();

      PatchDeployment patchDeployment =
          PatchDeployment.newBuilder()
              .setName(patchDeploymentName)
              .setDescription("Updated patch deployment description")
              .setInstanceFilter(PatchInstanceFilter.newBuilder().setAll(true).build())
              .setOneTimeSchedule(
                  OneTimeSchedule.newBuilder()
                      .setExecuteTime(Timestamp.newBuilder().setSeconds(1893456000L).build())
                      .build())
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("description").build();

      PatchDeployment response = client.updatePatchDeployment(patchDeployment, updateMask);
      System.out.println("Updated patch deployment: " + response.getName());
    }
  }
}
// [END osconfig_v1beta_osconfigservice_patchdeployment_update]