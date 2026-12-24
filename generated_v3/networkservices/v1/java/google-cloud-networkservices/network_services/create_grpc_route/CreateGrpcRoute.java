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

// [START networkservices_v1_networkservices_grpcroute_create]
import com.google.api.gax.rpc.AlreadyExistsException;
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.networkservices.v1.CreateGrpcRouteRequest;
import com.google.cloud.networkservices.v1.GrpcRoute;
import com.google.cloud.networkservices.v1.NetworkServicesClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class CreateGrpcRoute {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String grpcRouteId = "example-grpc_route_id";
    String backendServiceId = "example-backend_service_id";
    createGrpcRoute(projectId, locationId, grpcRouteId, backendServiceId);
  }

  public static void createGrpcRoute(
      String projectId, String locationId, String grpcRouteId, String backendServiceId)
      throws Exception {
    try (NetworkServicesClient client = NetworkServicesClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);

      String backendService =
          String.format(
              "projects/%s/locations/%s/backendServices/%s",
              projectId, locationId, backendServiceId);

      // Define destination service for forwarding gRPC traffic
      GrpcRoute.Destination destination =
          GrpcRoute.Destination.newBuilder().setServiceName(backendService).build();

      GrpcRoute.RouteAction routeAction =
          GrpcRoute.RouteAction.newBuilder().addDestinations(destination).build();

      GrpcRoute.RouteRule routeRule =
          GrpcRoute.RouteRule.newBuilder().setAction(routeAction).build();

      GrpcRoute grpcRoute =
          GrpcRoute.newBuilder().addHostnames("example.com").addRules(routeRule).build();

      CreateGrpcRouteRequest request =
          CreateGrpcRouteRequest.newBuilder()
              .setParent(parent)
              .setGrpcRouteId(grpcRouteId)
              .setGrpcRoute(grpcRoute)
              .build();

      // Long-running operation; wait for route creation to complete
      GrpcRoute response = client.createGrpcRouteAsync(request).get(3, TimeUnit.MINUTES);
      System.out.println("Created GrpcRoute: " + response.getName());
    } catch (AlreadyExistsException e) {
      System.err.println("Error: Provide a unique GrpcRoute ID: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: CreateGrpcRoute request failed for route %s in project %s and location %s: %s",
              grpcRouteId, projectId, locationId, e.getMessage()));
    } catch (InterruptedException e) {
      System.err.println(
          String.format(
              "Error: Operation interrupted while creating route %s in project %s and location %s: %s",
              grpcRouteId, projectId, locationId, e.getMessage()));
      Thread.currentThread().interrupt();
    } catch (ExecutionException | TimeoutException | IOException e) {
      System.err.println(
          String.format(
              "Error: CreateGrpcRoute request failed for route %s in project %s and location %s: %s",
              grpcRouteId, projectId, locationId, e.getMessage()));
    }
  }
}
// [END networkservices_v1_networkservices_grpcroute_create]