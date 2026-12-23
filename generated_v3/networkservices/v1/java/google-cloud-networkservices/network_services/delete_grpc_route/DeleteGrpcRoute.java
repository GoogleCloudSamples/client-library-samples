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

// [START networkservices_v1_networkservices_grpcroute_delete]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.networkservices.v1.NetworkServicesClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class DeleteGrpcRoute {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String grpcRouteId = "example-grpc_route_id";
    deleteGrpcRoute(projectId, locationId, grpcRouteId);
  }

  public static void deleteGrpcRoute(String projectId, String locationId, String grpcRouteId)
      throws Exception {
    try (NetworkServicesClient client = NetworkServicesClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/grpcRoutes/%s", projectId, locationId, grpcRouteId);
      // Wait for the long-running deletion operation to finish.
      client.deleteGrpcRouteAsync(name).get(3, TimeUnit.MINUTES);
      System.out.println("Deleted gRPC route: " + name);
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: DeleteGrpcRoute request failed for gRPC route %s in project %s, location %s: %s",
              grpcRouteId, projectId, locationId, e.getMessage()));
    } catch (ExecutionException e) {
      if (e.getCause() instanceof NotFoundException) {
        System.err.println(
            "Error: Check that the resource exists and the ID is correct: "
                + e.getCause().getMessage());
      } else if (e.getCause() instanceof ApiException) {
        System.err.println(
            String.format(
                "Error: DeleteGrpcRoute request failed for gRPC route %s in project %s, location %s: %s",
                grpcRouteId, projectId, locationId, e.getCause().getMessage()));
      } else {
        System.err.println(
            String.format(
                "Error: DeleteGrpcRoute operation failed for gRPC route %s in project %s, location %s: %s",
                grpcRouteId, projectId, locationId, e.getMessage()));
      }
    } catch (InterruptedException | TimeoutException e) {
      System.err.println(
          String.format(
              "Error: DeleteGrpcRoute operation timed out or was interrupted for gRPC route %s in project %s, location %s: %s",
              grpcRouteId, projectId, locationId, e.getMessage()));
    } catch (IOException e) {
      System.err.println(
          String.format(
              "Error: NetworkServicesClient creation failed for project %s, location %s: %s",
              projectId, locationId, e.getMessage()));
    }
  }
}
// [END networkservices_v1_networkservices_grpcroute_delete]