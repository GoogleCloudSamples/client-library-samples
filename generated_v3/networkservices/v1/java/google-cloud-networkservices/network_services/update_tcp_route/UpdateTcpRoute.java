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

// [START networkservices_v1_networkservices_tcproute_update]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.networkservices.v1.NetworkServicesClient;
import com.google.cloud.networkservices.v1.TcpRoute;
import com.google.cloud.networkservices.v1.TcpRouteName;
import com.google.protobuf.FieldMask;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class UpdateTcpRoute {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String tcpRouteId = "example-tcp_route_id";
    updateTcpRoute(projectId, locationId, tcpRouteId);
  }

  public static void updateTcpRoute(String projectId, String locationId, String tcpRouteId)
      throws Exception {
    // Initialize the client once; reuse it for multiple requests.
    try (NetworkServicesClient client = NetworkServicesClient.create()) {
      // Retrieve the existing route to preserve mandatory configuration fields such as rules.
      TcpRoute existingRoute =
          client.getTcpRoute(TcpRouteName.of(projectId, locationId, tcpRouteId));

      TcpRoute tcpRoute =
          existingRoute.toBuilder()
              .setDescription("Updated TCP route description")
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("description").build();

      // Long-running operations return an OperationFuture to wait for completion.
      TcpRoute response = client.updateTcpRouteAsync(tcpRoute, updateMask).get();
      System.out.println("Updated TCP route: " + response.getName());
    } catch (ApiException e) {
      System.err.println(
          "Error: UpdateTcpRoute request failed for route "
              + tcpRouteId
              + " in location "
              + locationId
              + " and project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (ExecutionException e) {
      System.err.println(
          "Error: UpdateTcpRoute operation failed for route "
              + tcpRouteId
              + " in location "
              + locationId
              + " and project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (InterruptedException e) {
      System.err.println(
          "Error: UpdateTcpRoute operation was interrupted for route "
              + tcpRouteId
              + " in location "
              + locationId
              + " and project "
              + projectId
              + ": "
              + e.getMessage());
      Thread.currentThread().interrupt();
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to create NetworkServicesClient: " + e.getMessage());
    }
  }
}
// [END networkservices_v1_networkservices_tcproute_update]