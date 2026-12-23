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

// [START networksecurity_v1_networksecurity_servertlspolicy_delete]
import com.google.api.gax.longrunning.OperationFuture;
import com.google.cloud.networksecurity.v1.NetworkSecurityClient;
import com.google.cloud.networksecurity.v1.OperationMetadata;
import com.google.cloud.networksecurity.v1.ServerTlsPolicyName;
import com.google.protobuf.Empty;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class DeleteServerTlsPolicy {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String serverTlsPolicyId = "example-server_tls_policy_id";
    deleteServerTlsPolicy(projectId, locationId, serverTlsPolicyId);
  }

  public static void deleteServerTlsPolicy(
      String projectId, String locationId, String serverTlsPolicyId) throws Exception {
    try (NetworkSecurityClient client = NetworkSecurityClient.create()) {
      String name = ServerTlsPolicyName.of(projectId, locationId, serverTlsPolicyId).toString();

      OperationFuture<Empty, OperationMetadata> future =
          client.deleteServerTlsPolicyAsync(name);
      future.get(5, TimeUnit.MINUTES);

      System.out.printf("Deleted Server TLS policy: %s%n", name);
    }
  }
}
// [END networksecurity_v1_networksecurity_servertlspolicy_delete]