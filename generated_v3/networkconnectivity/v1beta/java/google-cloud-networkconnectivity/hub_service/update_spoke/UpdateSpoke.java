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

package com.google.cloud.networkconnectivity.v1beta;

// [START networkconnectivity_v1beta_hubservice_spoke_update]
import com.google.cloud.networkconnectivity.v1beta.HubServiceClient;
import com.google.cloud.networkconnectivity.v1beta.Spoke;
import com.google.cloud.networkconnectivity.v1beta.SpokeName;
import com.google.protobuf.FieldMask;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class UpdateSpoke {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String spokeId = "example-spoke_id";
    updateSpoke(projectId, locationId, spokeId);
  }

  public static void updateSpoke(String projectId, String locationId, String spokeId)
      throws Exception {
    try (HubServiceClient client = HubServiceClient.create()) {
      FieldMask updateMask = FieldMask.newBuilder().addPaths("description").build();
      Spoke spoke =
          Spoke.newBuilder()
              .setName(SpokeName.of(projectId, locationId, spokeId).toString())
              .setDescription("Updated spoke description")
              .build();

      // Initiate the update operation and await completion
      Spoke response = client.updateSpokeAsync(spoke, updateMask).get(5, TimeUnit.MINUTES);
      System.out.println("Updated spoke: " + response.getName());
      System.out.println("Description: " + response.getDescription());
    }
  }
}
// [END networkconnectivity_v1beta_hubservice_spoke_update]