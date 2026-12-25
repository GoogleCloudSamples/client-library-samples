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

package com.google.cloud.tpu.v2alpha1;

// [START tpu_v2alpha1_tpu_guestattributes_get]
import com.google.cloud.tpu.v2alpha1.GetGuestAttributesRequest;
import com.google.cloud.tpu.v2alpha1.GetGuestAttributesResponse;
import com.google.cloud.tpu.v2alpha1.GuestAttributes;
import com.google.cloud.tpu.v2alpha1.NodeName;
import com.google.cloud.tpu.v2alpha1.TpuClient;

public class GetGuestAttributes {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String nodeId = "example-node_id";
    getGuestAttributes(projectId, locationId, nodeId);
  }

  public static void getGuestAttributes(String projectId, String locationId, String nodeId)
      throws Exception {
    try (TpuClient client = TpuClient.create()) {
      String name = NodeName.of(projectId, locationId, nodeId).toString();
      GetGuestAttributesRequest request =
          GetGuestAttributesRequest.newBuilder()
              .setName(name)
              .build();

      GetGuestAttributesResponse response = client.getGuestAttributes(request);
      for (GuestAttributes guestAttributes : response.getGuestAttributesList()) {
        System.out.println("Query path: " + guestAttributes.getQueryPath());
      }
    }
  }
}
// [END tpu_v2alpha1_tpu_guestattributes_get]