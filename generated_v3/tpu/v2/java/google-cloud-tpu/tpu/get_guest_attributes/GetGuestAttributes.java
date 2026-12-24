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

package com.google.cloud.tpu.v2;

// [START tpu_v2_tpu_guestattributes_get]
import com.google.cloud.tpu.v2.GetGuestAttributesRequest;
import com.google.cloud.tpu.v2.GetGuestAttributesResponse;
import com.google.cloud.tpu.v2.GuestAttributes;
import com.google.cloud.tpu.v2.GuestAttributesEntry;
import com.google.cloud.tpu.v2.NodeName;
import com.google.cloud.tpu.v2.TpuClient;
import java.io.IOException;

public class GetGuestAttributes {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "us-central1-a";
    String nodeId = "example-node-id";
    getGuestAttributes(projectId, locationId, nodeId);
  }

  public static void getGuestAttributes(String projectId, String locationId, String nodeId)
      throws IOException {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (TpuClient client = TpuClient.create()) {
      String name = NodeName.of(projectId, locationId, nodeId).toString();

      GetGuestAttributesRequest request =
          GetGuestAttributesRequest.newBuilder()
              .setName(name)
              .build();

      GetGuestAttributesResponse response = client.getGuestAttributes(request);
      System.out.printf("Retrieved guest attributes for node: %s%n", name);
      for (GuestAttributes guestAttributes : response.getGuestAttributesList()) {
        System.out.printf("Query path: %s%n", guestAttributes.getQueryPath());
        if (guestAttributes.hasQueryValue()) {
          for (GuestAttributesEntry entry : guestAttributes.getQueryValue().getItemsList()) {
            System.out.printf(
                "Namespace: %s, Key: %s, Value: %s%n",
                entry.getNamespace(), entry.getKey(), entry.getValue());
          }
        }
      }
    }
  }
}
// [END tpu_v2_tpu_guestattributes_get]