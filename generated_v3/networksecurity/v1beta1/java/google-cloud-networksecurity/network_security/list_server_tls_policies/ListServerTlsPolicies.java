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

package com.google.cloud.networksecurity.v1beta1;

// [START networksecurity_v1beta1_networksecurity_servertlspolicies_list]
import com.google.cloud.networksecurity.v1beta1.NetworkSecurityClient;
import com.google.cloud.networksecurity.v1beta1.ServerTlsPolicy;
import java.io.IOException;

public class ListServerTlsPolicies {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    listServerTlsPolicies(projectId, locationId);
  }

  public static void listServerTlsPolicies(String projectId, String locationId)
      throws IOException {
    try (NetworkSecurityClient client = NetworkSecurityClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      for (ServerTlsPolicy policy : client.listServerTlsPolicies(parent).iterateAll()) {
        System.out.println("Server TLS Policy name: " + policy.getName());
        System.out.println("Description: " + policy.getDescription());
      }
    }
  }
}
// [END networksecurity_v1beta1_networksecurity_servertlspolicies_list]