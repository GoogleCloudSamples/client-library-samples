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

package com.google.cloud.networkservices.v1;

// [START networkservices_v1_networkservices_tlsroutes_list]
import com.google.cloud.networkservices.v1.ListTlsRoutesRequest;
import com.google.cloud.networkservices.v1.NetworkServicesClient;
import com.google.cloud.networkservices.v1.TlsRoute;
import java.io.IOException;

public class ListTlsRoutes {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    // Supported locations include "global" or specific regions such as "us-central1"
    String locationId = "global";
    listTlsRoutes(projectId, locationId);
  }

  public static void listTlsRoutes(String projectId, String locationId) throws Exception {
    try (NetworkServicesClient client = NetworkServicesClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);

      ListTlsRoutesRequest request =
          ListTlsRoutesRequest.newBuilder().setParent(parent).build();

      for (TlsRoute tlsRoute : client.listTlsRoutes(request).iterateAll()) {
        System.out.println("TLS Route name: " + tlsRoute.getName());
      }
    }
  }
}
// [END networkservices_v1_networkservices_tlsroutes_list]