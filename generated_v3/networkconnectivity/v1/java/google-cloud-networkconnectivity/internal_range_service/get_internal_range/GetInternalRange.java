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

package com.google.cloud.networkconnectivity.v1;

// [START networkconnectivity_v1_internalrangeservice_internalrange_get]
import com.google.cloud.networkconnectivity.v1.InternalRange;
import com.google.cloud.networkconnectivity.v1.InternalRangeName;
import com.google.cloud.networkconnectivity.v1.InternalRangeServiceClient;

public class GetInternalRange {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String internalRangeId = "example-internal_range_id";
    getInternalRange(projectId, locationId, internalRangeId);
  }

  public static void getInternalRange(String projectId, String locationId, String internalRangeId)
      throws Exception {
    try (InternalRangeServiceClient client = InternalRangeServiceClient.create()) {
      String name = InternalRangeName.of(projectId, locationId, internalRangeId).toString();
      InternalRange response = client.getInternalRange(name);

      System.out.println("Retrieved internal range: " + response.getName());
      System.out.println("IP CIDR range: " + response.getIpCidrRange());
      System.out.println("Network: " + response.getNetwork());
      System.out.println("Usage: " + response.getUsage());
      System.out.println("Peering: " + response.getPeering());
    }
  }
}
// [END networkconnectivity_v1_internalrangeservice_internalrange_get]