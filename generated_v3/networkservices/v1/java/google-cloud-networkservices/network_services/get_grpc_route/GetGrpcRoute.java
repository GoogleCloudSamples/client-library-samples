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

// [START networkservices_v1_networkservices_grpcroute_get]
import com.google.cloud.networkservices.v1.GrpcRoute;
import com.google.cloud.networkservices.v1.GrpcRouteName;
import com.google.cloud.networkservices.v1.NetworkServicesClient;
import java.io.IOException;

public class GetGrpcRoute {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String grpcRouteId = "example-grpc_route_id";
    getGrpcRoute(projectId, locationId, grpcRouteId);
  }

  public static void getGrpcRoute(String projectId, String locationId, String grpcRouteId)
      throws Exception {
    // Initialize client using Application Default Credentials
    try (NetworkServicesClient client = NetworkServicesClient.create()) {
      String name = GrpcRouteName.of(projectId, locationId, grpcRouteId).toString();
      GrpcRoute response = client.getGrpcRoute(name);
      System.out.println("Retrieved GrpcRoute: " + response.getName());
    }
  }
}
// [END networkservices_v1_networkservices_grpcroute_get]