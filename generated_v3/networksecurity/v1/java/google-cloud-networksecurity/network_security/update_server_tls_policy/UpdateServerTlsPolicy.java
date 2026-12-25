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

package com.google.cloud.networksecurity.v1;

// [START networksecurity_v1_networksecurity_servertlspolicy_update]
import com.google.cloud.networksecurity.v1.NetworkSecurityClient;
import com.google.cloud.networksecurity.v1.ServerTlsPolicy;
import com.google.protobuf.FieldMask;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class UpdateServerTlsPolicy {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String serverTlsPolicyId = "example-server_tls_policy_id";
    updateServerTlsPolicy(projectId, locationId, serverTlsPolicyId);
  }

  public static void updateServerTlsPolicy(
      String projectId, String locationId, String serverTlsPolicyId) throws Exception {
    try (NetworkSecurityClient client = NetworkSecurityClient.create()) {
      FieldMask updateMask = FieldMask.newBuilder().addPaths("description").build();
      ServerTlsPolicy serverTlsPolicy =
          ServerTlsPolicy.newBuilder()
              .setName(
                  String.format(
                      "projects/%s/locations/%s/serverTlsPolicies/%s",
                      projectId, locationId, serverTlsPolicyId))
              .setDescription("Updated description for server TLS policy")
              .build();

      // Initiate the update operation and await completion
      ServerTlsPolicy response =
          client.updateServerTlsPolicyAsync(serverTlsPolicy, updateMask).get(5, TimeUnit.MINUTES);

      System.out.println("Updated Server TLS policy: " + response.getName());
    }
  }
}
// [END networksecurity_v1_networksecurity_servertlspolicy_update]