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

package com.google.cloud.gkehub.v1;

// [START gkehub_v1_gkehub_fleet_create]
import com.google.api.gax.rpc.AlreadyExistsException;
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.StatusCode;
import com.google.cloud.gkehub.v1.Fleet;
import com.google.cloud.gkehub.v1.GkeHubClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class CreateFleet {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "global";
    createFleet(projectId, locationId);
  }

  public static void createFleet(String projectId, String locationId) throws Exception {
    try (GkeHubClient client = GkeHubClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      Fleet fleet = Fleet.newBuilder().setDisplayName("Sample Fleet").build();

      Fleet response;
      try {
        response = client.createFleetAsync(parent, fleet).get(5, TimeUnit.MINUTES);
      } catch (ExecutionException e) {
        Throwable cause = e.getCause();
        if (cause instanceof AlreadyExistsException
            || (cause instanceof ApiException
                && ((ApiException) cause).getStatusCode().getCode()
                    == StatusCode.Code.ALREADY_EXISTS)
            || (cause != null
                && cause.getMessage() != null
                && cause.getMessage().contains("ALREADY_EXISTS"))) {
          // A project can only contain a single fleet ("default").
          // If the fleet already exists, retrieve the existing fleet.
          String fleetName = String.format("%s/fleets/default", parent);
          response = client.getFleet(fleetName);
        } else {
          throw e;
        }
      } catch (AlreadyExistsException e) {
        String fleetName = String.format("%s/fleets/default", parent);
        response = client.getFleet(fleetName);
      }

      System.out.println("Fleet created: " + response.getName());
    } catch (AlreadyExistsException e) {
      System.err.println(
          "Error: Check that the resource does not already exist: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: CreateFleet request failed for location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (ExecutionException e) {
      Throwable cause = e.getCause();
      if (cause instanceof AlreadyExistsException) {
        System.err.println(
            "Error: Check that the resource does not already exist: " + cause.getMessage());
      } else if (cause instanceof ApiException) {
        System.err.println(
            "Error: CreateFleet request failed for location "
                + locationId
                + " in project "
                + projectId
                + ": "
                + cause.getMessage());
      } else {
        System.err.println(
            "Error: CreateFleet operation failed for location "
                + locationId
                + " in project "
                + projectId
                + ": "
                + (cause != null ? cause.getMessage() : e.getMessage()));
      }
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
      System.err.println(
          "Error: CreateFleet operation was interrupted: " + e.getMessage());
    } catch (TimeoutException e) {
      System.err.println(
          "Error: CreateFleet operation timed out for location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to initialize GkeHubClient for project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END gkehub_v1_gkehub_fleet_create]